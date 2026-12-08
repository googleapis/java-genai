/*
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.genai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.genai.gaos.utils.SpeakeasyMetadata;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

/**
 * Verifies that shipped GraalVM native-image metadata matches compiled SDK classes, contains no
 * stale SDK class references, and leaks no test scaffolding.
 */
public final class NativeImageMetadataTest {

  private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
  private static final Path NATIVE_IMAGE_ROOT_REL =
      Paths.get("META-INF", "native-image", "com.google.genai");
  private static final String GAOS_MODELS_PREFIX = "com.google.genai.gaos.models.";
  private static final String GAOS_UTILS_PREFIX = "com.google.genai.gaos.utils.";

  private static final Pattern ANONYMOUS_CLASS_PATTERN = Pattern.compile("\\$\\d+$");
  private static final Pattern MODULE_PREFIX_PATTERN = Pattern.compile("^[A-Za-z0-9_.]+:(?=\\\\Q)");
  private static final Pattern TEST_DOUBLE_PATTERN =
      Pattern.compile("\\$(?:MockitoMock|ByteBuddy)\\$");

  private static final List<String> TEST_PACKAGE_PREFIXES =
      Collections.unmodifiableList(
          Arrays.asList(
              "org.mockito.",
              "net.bytebuddy.",
              "org.junit.",
              "org.apache.maven.surefire.",
              "org.apache.maven.plugin.surefire."));

  private static final List<String> TEST_RESOURCE_PREFIXES =
      Collections.unmodifiableList(Collections.singletonList("mockito-extensions/"));

  private static final Set<String> TEST_RESOURCE_FILES =
      Collections.unmodifiableSet(
          new HashSet<>(Collections.singletonList("junit-platform.properties")));

  private static final Set<String> REFLECTED_GAOS_UTILS =
      Collections.unmodifiableSet(
          new HashSet<>(
              Arrays.asList(
                  GAOS_UTILS_PREFIX + "BigDecimalString",
                  GAOS_UTILS_PREFIX + "BigDecimalString$Deserializer",
                  GAOS_UTILS_PREFIX + "BigDecimalString$Serializer",
                  GAOS_UTILS_PREFIX + "BigIntegerString",
                  GAOS_UTILS_PREFIX + "BigIntegerString$Deserializer",
                  GAOS_UTILS_PREFIX + "BigIntegerString$Serializer",
                  GAOS_UTILS_PREFIX + "FormMetadata",
                  GAOS_UTILS_PREFIX + "HeaderMetadata",
                  GAOS_UTILS_PREFIX + "MultipartFormMetadata",
                  GAOS_UTILS_PREFIX + "PathParamsMetadata",
                  GAOS_UTILS_PREFIX + "QueryParamsMetadata",
                  GAOS_UTILS_PREFIX + "RequestMetadata",
                  GAOS_UTILS_PREFIX + "SecurityMetadata",
                  GAOS_UTILS_PREFIX + "TypedObject",
                  GAOS_UTILS_PREFIX + "TypedObject$Serializer",
                  GAOS_UTILS_PREFIX + "UnknownType")));

  @Test
  void sdkTypesReflectConfigMatchesCompiledTypes() throws Exception {
    Assumptions.assumeFalse(
        Boolean.getBoolean("genai.nativeImage.skipSdkTypesExactCheck"),
        "sdk-types reflect-config covers public types only");
    Path classesDir = classesDirectory();
    Path configPath =
        classesDir
            .resolve(NATIVE_IMAGE_ROOT_REL)
            .resolve("sdk-types")
            .resolve("reflect-config.json");
    assertTrue(Files.isRegularFile(configPath), "Missing " + configPath);

    Set<String> expected = collectCompiledTypes(classesDir);
    Map<String, JsonNode> actual = readNamedEntries(configPath);

    assertExactReflectConfig("sdk-types/reflect-config.json", expected, actual);
  }

  @Test
  void gaosModelsReflectConfigMatchesCompiledModels() throws Exception {
    Path classesDir = classesDirectory();
    Path configPath =
        classesDir
            .resolve(NATIVE_IMAGE_ROOT_REL)
            .resolve("gaos-models")
            .resolve("reflect-config.json");
    assertTrue(Files.isRegularFile(configPath), "Missing " + configPath);

    Set<String> expected = collectCompiledGaosModelsAndUtils(classesDir);
    Map<String, JsonNode> actual = readNamedEntries(configPath);

    assertExactReflectConfig("gaos-models/reflect-config.json", expected, actual);
  }

  @Test
  void allSdkEntriesResolveAndHaveSingleOwner() throws Exception {
    Path classesDir = classesDirectory();
    Path nativeImageRoot = classesDir.resolve(NATIVE_IMAGE_ROOT_REL);
    assertTrue(Files.isDirectory(nativeImageRoot), "Missing " + nativeImageRoot);
    assertFalse(
        Files.exists(nativeImageRoot.resolve("auto-value")),
        "Obsolete auto-value native-image config directory must be removed.");

    Set<String> deterministicOwned = new HashSet<>();
    deterministicOwned.addAll(
        readNamedEntries(nativeImageRoot.resolve("sdk-types").resolve("reflect-config.json"))
            .keySet());
    deterministicOwned.addAll(
        readNamedEntries(nativeImageRoot.resolve("gaos-models").resolve("reflect-config.json"))
            .keySet());

    ClassLoader classLoader = NativeImageMetadataTest.class.getClassLoader();
    List<String> unresolved = new ArrayList<>();
    List<String> duplicatedInAgentConfig = new ArrayList<>();

    for (Path jsonFile : listJsonFiles(nativeImageRoot)) {
      String fileName = jsonFile.getFileName().toString();
      if (!fileName.equals("reflect-config.json") && !fileName.equals("jni-config.json")) {
        continue;
      }
      boolean isAgentReflectConfig =
          jsonFile.getParent().getFileName().toString().equals("google-genai")
              && fileName.equals("reflect-config.json");
      JsonNode root = OBJECT_MAPPER.readTree(jsonFile.toFile());
      if (!root.isArray()) {
        continue;
      }
      for (JsonNode entry : root) {
        String name = entry.path("name").asText("");
        if (name.isEmpty()) {
          continue;
        }
        String plain = plainClassName(name);
        if (plain.startsWith("com.google.genai.")) {
          try {
            Class.forName(name, false, classLoader);
          } catch (ClassNotFoundException e) {
            unresolved.add(nativeImageRoot.relativize(jsonFile) + ": " + name);
          }
        }
        if (isAgentReflectConfig && deterministicOwned.contains(name)) {
          duplicatedInAgentConfig.add(name);
        }
      }
    }

    assertEquals(
        Collections.emptyList(),
        unresolved,
        "Stale or unresolvable com.google.genai.* native-image entries found");
    assertEquals(
        Collections.emptyList(),
        duplicatedInAgentConfig,
        "google-genai/reflect-config.json must not duplicate entries owned by sdk-types or"
            + " gaos-models");
  }

  @Test
  void noTestScaffoldingLeaksIntoNativeImageConfigs() throws Exception {
    Path classesDir = classesDirectory();
    Path nativeImageRoot = classesDir.resolve(NATIVE_IMAGE_ROOT_REL);
    Path projectRoot = Paths.get(System.getProperty("user.dir"));

    Set<String> testClasses = collectTestSourceClasses(projectRoot);
    Set<String> testResources = collectTestResourcePaths(projectRoot);
    List<String> leaked = new ArrayList<>();

    for (Path jsonFile : listJsonFiles(nativeImageRoot)) {
      String relFile = nativeImageRoot.relativize(jsonFile).toString();
      String fileName = jsonFile.getFileName().toString();
      JsonNode root = OBJECT_MAPPER.readTree(jsonFile.toFile());
      if (root.isArray()) {
        for (JsonNode entry : root) {
          String name = entry.path("name").asText("");
          if (!name.isEmpty() && isTestClass(name, testClasses)) {
            leaked.add(relFile + ": " + name);
          }
          JsonNode interfaces = entry.path("interfaces");
          if (interfaces.isArray()
              && !interfaces.isEmpty()
              && allTestInterfaces(interfaces, testClasses)) {
            leaked.add(relFile + ": proxy " + interfaces);
          }
        }
      } else if (root.isObject() && fileName.equals("resource-config.json")) {
        JsonNode includes = root.path("resources").path("includes");
        if (includes.isArray()) {
          for (JsonNode item : includes) {
            String pattern = item.path("pattern").asText("");
            if (isTestResourcePattern(pattern, testResources)) {
              leaked.add(relFile + ": " + pattern);
            }
          }
        }
      } else if (root.isObject() && fileName.equals("serialization-config.json")) {
        for (String key : Arrays.asList("types", "lambdaCapturingTypes")) {
          JsonNode members = root.path(key);
          if (members.isArray()) {
            for (JsonNode member : members) {
              String name = member.path("name").asText("");
              if (!name.isEmpty() && isTestClass(name, testClasses)) {
                leaked.add(relFile + ": " + name);
              }
            }
          }
        }
        JsonNode proxies = root.path("proxies");
        if (proxies.isArray()) {
          for (JsonNode proxy : proxies) {
            JsonNode interfaces = proxy.isArray() ? proxy : proxy.path("interfaces");
            if (interfaces.isArray()
                && !interfaces.isEmpty()
                && allTestInterfaces(interfaces, testClasses)) {
              leaked.add(relFile + ": proxy " + interfaces);
            }
          }
        }
      }
    }

    assertEquals(
        Collections.emptyList(),
        leaked,
        "Test scaffolding leaked into shipped META-INF/native-image configs");
  }

  private static Path classesDirectory() throws URISyntaxException {
    URL location = Client.class.getProtectionDomain().getCodeSource().getLocation();
    Path path = Paths.get(location.toURI());
    assertTrue(
        Files.isDirectory(path),
        "Expected compiled classes directory for Client.class, got: " + path);
    return path;
  }

  private static Set<String> collectCompiledTypes(Path classesDir)
      throws IOException, ClassNotFoundException {
    Path typesDir = classesDir.resolve("com/google/genai/types");
    assertTrue(Files.isDirectory(typesDir), "Missing compiled types dir: " + typesDir);
    ClassLoader classLoader = NativeImageMetadataTest.class.getClassLoader();
    Set<String> expected = new TreeSet<>();

    try (Stream<Path> stream = Files.list(typesDir)) {
      List<Path> classFiles = new ArrayList<>();
      stream.filter(p -> p.getFileName().toString().endsWith(".class")).forEach(classFiles::add);
      for (Path classFile : classFiles) {
        String className = toClassName(classesDir, classFile);
        if (skipCompiledClassName(className)) {
          continue;
        }
        Class<?> clazz = Class.forName(className, false, classLoader);
        if (clazz.isAnnotation()
            || clazz.isAnonymousClass()
            || clazz.isLocalClass()
            || clazz.isSynthetic()) {
          continue;
        }
        expected.add(className);
      }
    }
    return expected;
  }

  private static Set<String> collectCompiledGaosModelsAndUtils(Path classesDir)
      throws IOException, ClassNotFoundException {
    Path modelsDir = classesDir.resolve("com/google/genai/gaos/models");
    assertTrue(Files.isDirectory(modelsDir), "Missing compiled GAOS models dir: " + modelsDir);
    ClassLoader classLoader = NativeImageMetadataTest.class.getClassLoader();
    Set<String> expected = new TreeSet<>();

    try (Stream<Path> stream = Files.walk(modelsDir)) {
      List<Path> classFiles = new ArrayList<>();
      stream
          .filter(Files::isRegularFile)
          .filter(p -> p.getFileName().toString().endsWith(".class"))
          .forEach(classFiles::add);
      for (Path classFile : classFiles) {
        String className = toClassName(classesDir, classFile);
        if (skipCompiledClassName(className)) {
          continue;
        }
        Class<?> clazz = Class.forName(className, false, classLoader);
        if (clazz.isAnnotation()
            || clazz.isAnonymousClass()
            || clazz.isLocalClass()
            || clazz.isSynthetic()) {
          continue;
        }
        if (shouldIncludeGaosModelClass(className, clazz)) {
          expected.add(className);
        }
      }
    }

    for (String utilClass : REFLECTED_GAOS_UTILS) {
      Path classFile = classesDir.resolve(utilClass.replace('.', '/') + ".class");
      if (Files.isRegularFile(classFile)) {
        expected.add(utilClass);
      }
    }
    return expected;
  }

  private static boolean shouldIncludeGaosModelClass(String className, Class<?> clazz) {
    String remainder = className.substring(GAOS_MODELS_PREFIX.length());
    int dotIndex = remainder.indexOf('.');
    String topSubpackage = dotIndex >= 0 ? remainder.substring(0, dotIndex) : "";
    String simpleName = clazz.getSimpleName();
    boolean isNested = clazz.getEnclosingClass() != null;

    if (isNested && simpleName.equals("Builder")) {
      return false;
    }
    if (isNested && clazz.isEnum()) {
      return false;
    }

    if (topSubpackage.equals("errors")) {
      return isNested && simpleName.equals("Data");
    }

    if (topSubpackage.equals("operations")) {
      if (isNested) {
        return simpleName.equals("_Deserializer");
      }
      if (simpleName.endsWith("RequestBuilder")) {
        return false;
      }
      if (simpleName.endsWith("Response")) {
        return hasReflectedResponseMetadata(clazz);
      }
      return true;
    }

    if (isNested) {
      return simpleName.equals("_Deserializer")
          || simpleName.equals("Serializer")
          || simpleName.equals("Deserializer");
    }
    return true;
  }

  private static boolean hasReflectedResponseMetadata(Class<?> clazz) {
    if (clazz.isAnnotationPresent(JsonDeserialize.class)) {
      return true;
    }
    for (Field field : clazz.getDeclaredFields()) {
      if (field.getName().equals("_eventSentinel")
          || field.isAnnotationPresent(JsonProperty.class)
          || field.isAnnotationPresent(SpeakeasyMetadata.class)) {
        return true;
      }
    }
    return false;
  }

  private static void assertExactReflectConfig(
      String label, Set<String> expected, Map<String, JsonNode> actual) {
    Set<String> missing = new TreeSet<>(expected);
    missing.removeAll(actual.keySet());

    Set<String> extra = new TreeSet<>(actual.keySet());
    extra.removeAll(expected);

    List<String> incompleteFlags = new ArrayList<>();
    for (String className : expected) {
      JsonNode node = actual.get(className);
      if (node == null) {
        continue;
      }
      if (!node.path("allDeclaredConstructors").asBoolean(false)
          || !node.path("allDeclaredMethods").asBoolean(false)
          || !node.path("allDeclaredFields").asBoolean(false)) {
        incompleteFlags.add(className);
      }
    }

    assertTrue(
        missing.isEmpty() && extra.isEmpty() && incompleteFlags.isEmpty(),
        label
            + " is out of sync with compiled classes.\n"
            + "Missing ("
            + missing.size()
            + "): "
            + preview(missing)
            + "\nExtra ("
            + extra.size()
            + "): "
            + preview(extra)
            + "\nIncomplete flags ("
            + incompleteFlags.size()
            + "): "
            + preview(incompleteFlags)
            + "\nRegenerate "
            + label
            + " from the SDK model sources.");
  }

  private static Map<String, JsonNode> readNamedEntries(Path jsonFile) throws IOException {
    JsonNode root = OBJECT_MAPPER.readTree(jsonFile.toFile());
    assertTrue(root.isArray(), "Expected JSON array in " + jsonFile);
    Map<String, JsonNode> byName = new TreeMap<>();
    for (JsonNode entry : root) {
      String name = entry.path("name").asText("");
      assertFalse(name.isEmpty(), "Blank class name in " + jsonFile);
      byName.put(name, entry);
    }
    return byName;
  }

  private static List<Path> listJsonFiles(Path root) throws IOException {
    List<Path> files = new ArrayList<>();
    try (Stream<Path> stream = Files.walk(root)) {
      stream
          .filter(Files::isRegularFile)
          .filter(p -> p.getFileName().toString().endsWith(".json"))
          .sorted()
          .forEach(files::add);
    }
    return files;
  }

  private static boolean skipCompiledClassName(String className) {
    return className.endsWith(".package-info") || ANONYMOUS_CLASS_PATTERN.matcher(className).find();
  }

  private static String toClassName(Path classesDir, Path classFile) {
    String rel = classesDir.relativize(classFile).toString().replace('\\', '/');
    return rel.substring(0, rel.length() - ".class".length()).replace('/', '.');
  }

  private static String plainClassName(String name) {
    int i = 0;
    while (i < name.length() && name.charAt(i) == '[') {
      i++;
    }
    String stripped = name.substring(i);
    if (stripped.startsWith("L") && stripped.endsWith(";")) {
      return stripped.substring(1, stripped.length() - 1);
    }
    return stripped;
  }

  private static String outerClassName(String name) {
    int dollar = name.indexOf('$');
    return dollar >= 0 ? name.substring(0, dollar) : name;
  }

  private static boolean allTestInterfaces(JsonNode interfaces, Set<String> testClasses) {
    for (JsonNode iface : interfaces) {
      String name = iface.asText("");
      if (name.isEmpty() || !isTestClass(name, testClasses)) {
        return false;
      }
    }
    return true;
  }

  private static boolean isTestClass(String name, Set<String> testClasses) {
    String plain = plainClassName(name);
    if (TEST_DOUBLE_PATTERN.matcher(plain).find()) {
      return true;
    }
    for (String prefix : TEST_PACKAGE_PREFIXES) {
      if (plain.startsWith(prefix)) {
        return true;
      }
    }
    return testClasses.contains(outerClassName(plain));
  }

  private static boolean isTestResourcePattern(String pattern, Set<String> testResources) {
    String body = MODULE_PREFIX_PATTERN.matcher(pattern).replaceFirst("");
    if (!body.startsWith("\\Q") || !body.endsWith("\\E")) {
      return false;
    }
    String inner = body.substring(2, body.length() - 2);
    if (inner.contains("\\Q") || inner.contains("\\E")) {
      return false;
    }
    if (testResources.contains(inner) || TEST_RESOURCE_FILES.contains(inner)) {
      return true;
    }
    for (String prefix : TEST_RESOURCE_PREFIXES) {
      if (inner.startsWith(prefix)) {
        return true;
      }
    }
    String dotted =
        inner.startsWith("META-INF/services/")
            ? inner.substring("META-INF/services/".length())
            : inner.replace('/', '.');
    for (String prefix : TEST_PACKAGE_PREFIXES) {
      if (dotted.startsWith(prefix)) {
        return true;
      }
    }
    return false;
  }

  private static Set<String> collectTestSourceClasses(Path projectRoot) throws IOException {
    Set<String> classes = new HashSet<>();
    List<Path> testRoots = new ArrayList<>();
    testRoots.add(projectRoot.resolve("src/test/java"));
    for (Path testRoot : testRoots) {
      if (!Files.isDirectory(testRoot)) {
        continue;
      }
      try (Stream<Path> stream = Files.walk(testRoot)) {
        stream
            .filter(Files::isRegularFile)
            .filter(p -> p.getFileName().toString().endsWith(".java"))
            .forEach(p -> {
              String rel = testRoot.relativize(p).toString().replace('\\', '/');
              classes.add(rel.substring(0, rel.length() - ".java".length()).replace('/', '.'));
            });
      }
    }
    return classes;
  }

  private static Set<String> collectTestResourcePaths(Path projectRoot) throws IOException {
    Set<String> resources = new HashSet<>();
    List<Path> resourceRoots = new ArrayList<>();
    resourceRoots.add(projectRoot.resolve("src/test/resources"));
    for (Path resRoot : resourceRoots) {
      if (!Files.isDirectory(resRoot)) {
        continue;
      }
      try (Stream<Path> stream = Files.walk(resRoot)) {
        stream
            .filter(Files::isRegularFile)
            .forEach(p -> resources.add(resRoot.relativize(p).toString().replace('\\', '/')));
      }
    }
    return resources;
  }

  private static String preview(Iterable<String> items) {
    List<String> first = new ArrayList<>();
    int total = 0;
    for (String item : items) {
      if (total < 15) {
        first.add(item);
      }
      total++;
    }
    if (total > 15) {
      first.add("... (" + (total - 15) + " more)");
    }
    return first.toString();
  }
}
