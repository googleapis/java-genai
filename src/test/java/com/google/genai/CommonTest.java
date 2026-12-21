/*
 * Copyright 2025 Google LLC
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
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.MissingNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.genai.types.GenerateVideosOperation;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class CommonTest {

  @Test
  public void testSetValueByPath_simpleObject() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    Common.setValueByPath(data, new String[] {"a", "b"}, "v");

    // expected output: {a: {b: "v"}}
    assertEquals("v", data.get("a").get("b").asText());
  }

  @Test
  public void testSetValueByPath_arrayObject() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    Common.setValueByPath(data, new String[] {"a", "b[]", "c"}, Arrays.asList("v1", "v2"));

    // expected output: {a: {b: [{c: "v1"}, {c: "v2"}]}}
    assertEquals("v1", data.get("a").get("b").get(0).get("c").asText());
    assertEquals("v2", data.get("a").get("b").get(1).get("c").asText());
  }

  @Test
  public void testSetValueByPath_arrayNodeParallel() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    ArrayNode contents = JsonSerializable.objectMapper.createArrayNode();
    contents.addObject().put("text", "first");
    contents.addObject().put("text", "second");
    Common.setValueByPath(data, new String[] {"requests[]", "content"}, contents);
    Common.setValueByPath(
        data, new String[] {"requests[]", "embedContentConfig", "outputDimensionality"}, 10);

    assertEquals(2, data.get("requests").size());
    assertEquals("first", data.get("requests").get(0).get("content").get("text").asText());
    assertEquals("second", data.get("requests").get(1).get("content").get("text").asText());
    assertEquals(
        10,
        data.get("requests").get(0).get("embedContentConfig").get("outputDimensionality").asInt());
    assertEquals(
        10,
        data.get("requests").get(1).get("embedContentConfig").get("outputDimensionality").asInt());
  }

  @Test
  public void testSetValueByPath_arrayObject_existing() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    List<String> values = Arrays.asList("v1", "v2");
    Common.setValueByPath(data, new String[] {"a", "b[]", "c"}, values);
    Common.setValueByPath(data, new String[] {"a", "b[]", "d"}, "v3");

    // expected output: {a: {b: [{c: "v1", d: "v3"}, {c: "v2", d: "v3"}]}}
    assertEquals("v1", data.get("a").get("b").get(0).get("c").asText());
    assertEquals("v2", data.get("a").get("b").get(1).get("c").asText());
    assertEquals("v3", data.get("a").get("b").get(0).get("d").asText());
    assertEquals("v3", data.get("a").get("b").get(1).get("d").asText());
  }

  @Test
  public void testSetValueByPath_firstArrayElement() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    Common.setValueByPath(data, new String[] {"a", "b[0]", "c"}, "v4");

    // expected output: {a: {b: [{c: "v4"}]}}
    assertEquals("v4", data.get("a").get("b").get(0).get("c").asText());
  }

  @Test
  public void testSetValueByPath_selfKey() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    data.putObject("a").putObject("b");
    ObjectNode value = JsonSerializable.objectMapper.createObjectNode();
    value.put("c", "v");
    Common.setValueByPath(data, new String[] {"_self"}, value);

    // expected output: {a: {b: {}}, c: "v"}
    assertEquals("", data.get("a").get("b").asText());
    assertEquals("v", data.get("c").asText());
  }

  @Test
  public void testGetValueByPath_simpleObject() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    data.putObject("a").put("b", "v");
    assertEquals("v", ((JsonNode) Common.getValueByPath(data, new String[] {"a", "b"})).asText());
  }

  @Test
  public void testGetValueByPath_arrayObject() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    ArrayNode array = data.putObject("a").putArray("b");
    array.addObject().put("c", "v1");
    array.addObject().put("c", "v2");
    ArrayNode result = (ArrayNode) Common.getValueByPath(data, new String[] {"a", "b[]", "c"});
    assertEquals("v1", result.get(0).asText());
    assertEquals("v2", result.get(1).asText());
  }

  @Test
  public void testGetValueByPath_firstArrayElement() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    ArrayNode array = data.putObject("a").putArray("b");
    array.addObject().put("c", "v4");
    assertEquals(
        "v4", ((JsonNode) Common.getValueByPath(data, new String[] {"a", "b[0]", "c"})).asText());
  }

  @Test
  public void testGetValueByPath_notFound() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    assertNull(Common.getValueByPath(data, new String[] {"a", "b"}));
  }

  @Test
  public void testGetValueByPath_nullObject() {
    assertNull(Common.getValueByPath(null, new String[] {"a", "b"}));
  }

  @Test
  public void testGetValueByPath_nullKeys() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    assertNull(Common.getValueByPath(data, null));
  }

  @Test
  public void testGetValueByPath_self() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    data.put("test", "value");
    assertEquals(data, Common.getValueByPath(data, new String[] {"_self"}));
  }

  @Test
  public void testFormatMap_simple() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    data.put("name", "Alice");
    data.put("age", "30");
    String template = "My name is {name} and I am {age} years old.";
    String expected = "My name is Alice and I am 30 years old.";
    assertEquals(expected, Common.formatMap(template, data));
  }

  @Test
  public void testFormatMap_missingKey() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    data.put("name", "Bob");
    String template = "My name is {name} and I live in {city}.";
    String expected = "My name is Bob and I live in {city}.";
    assertEquals(expected, Common.formatMap(template, data));
  }

  @Test
  public void testFormatMap_emptyData() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    String template = "This is a test.";
    String expected = "This is a test.";
    assertEquals(expected, Common.formatMap(template, data));
  }

  @Test
  public void testFormatMap_validResourcePaths() {
    String[] validValues =
        new String[] {
          "models/gemini-2.5-flash",
          "projects/p/locations/l/cachedContents/123",
          "publishers/google/models/textembedding-gecko@003",
          "fileSearchStores/store-1/media/genai-api/blobref/global::0000:0001::abcd",
          "team..gemini-3.1-pro",
          "a$1"
        };
    for (String value : validValues) {
      ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
      data.put("name", value);
      assertEquals(value + ":generateContent", Common.formatMap("{name}:generateContent", data));
    }
  }

  @Test
  public void testFormatMap_preservesUnmatchedApiVersionPlaceholder() {
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    data.put("file_search_store_name", "fileSearchStores/store-1");
    assertEquals(
        "upload/{api_version}/fileSearchStores/store-1:uploadToFileSearchStore",
        Common.formatMap(
            "upload/{api_version}/{file_search_store_name}:uploadToFileSearchStore", data));
  }

  @Test
  public void testFormatMap_rejectsPathTraversalAndInjection() {
    String[] invalidValues =
        new String[] {
          "../models",
          "a/../b",
          "a/..",
          "..",
          ".",
          "./a",
          "a/.",
          "..\\models",
          ".\\",
          ".. ",
          "x/.. ",
          " ",
          ".\t.",
          "a\r\nb",
          "a\0b",
          "%2e%2e/models",
          "%2E%2E/models",
          ".%2e/models",
          "%2e./models",
          "%2e",
          "..%2fmodels",
          "..%2Fmodels",
          "..%5cmodels",
          "abc?foo=bar",
          "abc#frag",
          "abc&foo=bar",
          "abc%3fbar",
          "abc%23bar",
          "abc%00",
          "{api_version}",
          "upload/{api_version}/files",
          "a{b}c"
        };
    for (String invalid : invalidValues) {
      ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
      data.put("file", invalid);
      assertThrows(
          IllegalArgumentException.class,
          () -> Common.formatMap("files/{file}", data),
          "Expected rejection for input: " + invalid);
    }
  }

  @Test
  public void testIsZero_null() {
    assertTrue(Common.isZero(null));
  }

  @Test
  public void testIsZero_number_zero() {
    assertTrue(Common.isZero(0));
    assertTrue(Common.isZero(0.0));
    assertTrue(Common.isZero(0L));
  }

  @Test
  public void testIsZero_number_nonzero() {
    assertFalse(Common.isZero(1));
    assertFalse(Common.isZero(0.1));
    assertFalse(Common.isZero(-1));
  }

  @Test
  public void testIsZero_character_zero() {
    assertTrue(Common.isZero('\0'));
  }

  @Test
  public void testIsZero_character_nonzero() {
    assertFalse(Common.isZero('a'));
  }

  @Test
  public void testIsZero_boolean_true() {
    assertFalse(Common.isZero(true));
  }

  @Test
  public void testIsZero_boolean_false() {
    assertTrue(Common.isZero(false));
  }

  @Test
  public void testIsZero_otherObject() {
    assertFalse(Common.isZero("test"));
    assertFalse(Common.isZero(new Object()));
  }

  @Test
  public void testMoveValueByPath_docstringExample() {
    // Test the exact example from the moveValueByPath docstring
    // Input: {'requests': [{'content': v1}, {'content': v2}]}
    // Path: {'requests[].*': 'requests[].request.*'}
    // Output: {'requests': [{'request': {'content': v1}}, {'request': {'content': v2}}]}

    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    ArrayNode requests = data.putArray("requests");

    // Add first request with content
    ObjectNode request1 = requests.addObject();
    request1.put("content", "v1");

    // Add second request with content
    ObjectNode request2 = requests.addObject();
    request2.put("content", "v2");

    // Define the paths to move
    Map<String, String> paths = new HashMap<>();
    paths.put("requests[].*", "requests[].request.*");

    // Execute the move operation
    Common.moveValueByPath(data, paths);

    // Verify the result
    ArrayNode resultRequests = (ArrayNode) data.get("requests");

    // Check first request
    ObjectNode resultRequest1 = (ObjectNode) resultRequests.get(0);
    ObjectNode resultRequest1Inner = (ObjectNode) resultRequest1.get("request");
    assertEquals("v1", resultRequest1Inner.get("content").asText());
    assertNull(resultRequest1.get("content")); // Should be moved to request.content

    // Check second request
    ObjectNode resultRequest2 = (ObjectNode) resultRequests.get(1);
    ObjectNode resultRequest2Inner = (ObjectNode) resultRequest2.get("request");
    assertEquals("v2", resultRequest2Inner.get("content").asText());
    assertNull(resultRequest2.get("content")); // Should be moved to request.content
  }

  @Test
  public void testMoveValueByPath() {
    // Create test data structure
    ObjectNode data = JsonSerializable.objectMapper.createObjectNode();
    ArrayNode requests = data.putArray("requests");

    // First request
    ObjectNode request1 = requests.addObject();
    ObjectNode request1Inner = request1.putObject("request");
    ObjectNode content1 = request1Inner.putObject("content");
    ArrayNode parts1 = content1.putArray("parts");
    parts1.addObject().put("text", "1");
    request1.put("outputDimensionality", 64);

    // Second request
    ObjectNode request2 = requests.addObject();
    ObjectNode request2Inner = request2.putObject("request");
    ObjectNode content2 = request2Inner.putObject("content");
    ArrayNode parts2 = content2.putArray("parts");
    parts2.addObject().put("text", "2");
    request2.put("outputDimensionality", 64);

    // Third request
    ObjectNode request3 = requests.addObject();
    ObjectNode request3Inner = request3.putObject("request");
    ObjectNode content3 = request3Inner.putObject("content");
    ArrayNode parts3 = content3.putArray("parts");
    parts3.addObject().put("text", "3");
    request3.put("outputDimensionality", 64);

    // Define the paths to move
    Map<String, String> paths = new HashMap<>();
    paths.put("requests[].*", "requests[].request.*");

    // Execute the move operation
    Common.moveValueByPath(data, paths);

    // Verify the result
    ArrayNode resultRequests = (ArrayNode) data.get("requests");

    // Check first request
    ObjectNode resultRequest1 = (ObjectNode) resultRequests.get(0);
    ObjectNode resultRequest1Inner = (ObjectNode) resultRequest1.get("request");
    assertEquals(
        "1",
        resultRequest1Inner
            .get("content")
            .get("parts")
            .get(0)
            .get("text")
            .asText());
    assertEquals(64, resultRequest1Inner.get("outputDimensionality").asInt());
    assertNull(resultRequest1.get("outputDimensionality")); // Should be moved

    // Check second request
    ObjectNode resultRequest2 = (ObjectNode) resultRequests.get(1);
    ObjectNode resultRequest2Inner = (ObjectNode) resultRequest2.get("request");
    assertEquals(
        "2",
        resultRequest2Inner
            .get("content")
            .get("parts")
            .get(0)
            .get("text")
            .asText());
    assertEquals(64, resultRequest2Inner.get("outputDimensionality").asInt());
    assertNull(resultRequest2.get("outputDimensionality")); // Should be moved

    // Check third request
    ObjectNode resultRequest3 = (ObjectNode) resultRequests.get(2);
    ObjectNode resultRequest3Inner = (ObjectNode) resultRequest3.get("request");
    assertEquals(
        "3",
        resultRequest3Inner
            .get("content")
            .get("parts")
            .get(0)
            .get("text")
            .asText());
    assertEquals(64, resultRequest3Inner.get("outputDimensionality").asInt());
    assertNull(resultRequest3.get("outputDimensionality")); // Should be moved
  }

  @Test
  public void testSetValueByPathInternal_mergeAliasedObject_doesNotMutateSource() {
    ObjectNode source = JsonSerializable.objectMapper.createObjectNode();
    source.put("a", "1");

    ObjectNode dest = JsonSerializable.objectMapper.createObjectNode();
    Common.setValueByPathInternal(dest, new String[] {"target"}, source);
    assertSame(source, dest.get("target"));
    ObjectNode extra = JsonSerializable.objectMapper.createObjectNode();
    extra.put("b", "2");
    Common.setValueByPathInternal(dest, new String[] {"target"}, extra);

    assertEquals("1", dest.get("target").get("a").asText());
    assertEquals("2", dest.get("target").get("b").asText());
    assertFalse(source.has("b"));
    assertEquals(1, source.size());
  }

  @Test
  public void testSetValueByPathInternal_intermediateKeyOnAliasedNodes_doesNotMutateSource() {
    ObjectNode src = JsonSerializable.objectMapper.createObjectNode();
    src.put("a", "1");
    ObjectNode nested = src.putObject("nested");
    nested.put("x", "10");

    ObjectNode dest = JsonSerializable.objectMapper.createObjectNode();
    Common.setValueByPathInternal(dest, new String[] {"x"}, src);
    Common.setValueByPathInternal(dest, new String[] {"x", "b"}, "2");
    Common.setValueByPathInternal(dest, new String[] {"x", "nested", "y"}, "20");

    assertEquals("1", dest.get("x").get("a").asText());
    assertEquals("2", dest.get("x").get("b").asText());
    assertEquals("20", dest.get("x").get("nested").get("y").asText());
    assertFalse(src.has("b"));
    assertFalse(nested.has("y"));

    ArrayNode srcArrIndex0 = JsonSerializable.objectMapper.createArrayNode();
    srcArrIndex0.addObject().put("k", "v1");
    ObjectNode arrDestIndex0 = JsonSerializable.objectMapper.createObjectNode();
    Common.setValueByPathInternal(arrDestIndex0, new String[] {"items"}, srcArrIndex0);
    Common.setValueByPathInternal(arrDestIndex0, new String[] {"items[0]", "extra"}, "e1");

    assertEquals("e1", arrDestIndex0.get("items").get(0).get("extra").asText());
    assertFalse(srcArrIndex0.get(0).has("extra"));

    ArrayNode srcArrWildcard = JsonSerializable.objectMapper.createArrayNode();
    srcArrWildcard.addObject().put("k", "v1");
    ObjectNode arrDestWildcard = JsonSerializable.objectMapper.createObjectNode();
    Common.setValueByPathInternal(arrDestWildcard, new String[] {"items"}, srcArrWildcard);
    Common.setValueByPathInternal(arrDestWildcard, new String[] {"items[]", "extra2"}, "e2");

    assertEquals("e2", arrDestWildcard.get("items").get(0).get("extra2").asText());
    assertFalse(srcArrWildcard.get(0).has("extra2"));
    assertEquals("[{\"k\":\"v1\"}]", srcArrWildcard.toString());

    ArrayNode srcArrList = JsonSerializable.objectMapper.createArrayNode();
    srcArrList.addObject().put("k", "v1");
    srcArrList.addObject().put("k", "v2");
    ObjectNode arrDestList = JsonSerializable.objectMapper.createObjectNode();
    Common.setValueByPathInternal(arrDestList, new String[] {"items"}, srcArrList);
    Common.setValueByPathInternal(
        arrDestList, new String[] {"items[]", "tag"}, Arrays.asList("t1", "t2"));

    assertEquals("t1", arrDestList.get("items").get(0).get("tag").asText());
    assertEquals("t2", arrDestList.get("items").get(1).get("tag").asText());
    assertFalse(srcArrList.get(0).has("tag"));
    assertFalse(srcArrList.get(1).has("tag"));
  }

  @Test
  public void testSetValueByPath_publicPreservesDetachedCopyAndNormalizesSpecialNodes() {
    ObjectNode src = JsonSerializable.objectMapper.createObjectNode();
    src.put("a", "1");
    src.putPOJO("pojo", Collections.singletonMap("k", "v"));
    src.set("missing", MissingNode.getInstance());

    ObjectNode dest = JsonSerializable.objectMapper.createObjectNode();
    ObjectNode parent = dest.putObject("parent");
    Common.setValueByPath(dest, new String[] {"parent", "sub"}, src);

    assertSame(parent, dest.get("parent"));
    JsonNode sub = dest.get("parent").get("sub");
    assertNotSame(src, sub);
    assertTrue(sub.get("pojo").isObject());
    assertEquals("v", sub.get("pojo").get("k").asText());
    assertTrue(sub.get("missing").isNull());

    src.put("later", "mutated");
    assertFalse(sub.has("later"));
  }

  @Test
  public void testFromApiResponse_callerJsonNodeWithSpecialChildren_normalizedAndIsolated() {
    ObjectNode apiResp = JsonSerializable.objectMapper.createObjectNode();
    apiResp.put("name", "operations/op1");
    apiResp.put("done", true);
    ObjectNode meta = apiResp.putObject("metadata");
    meta.putPOJO("pojoChild", Collections.singletonMap("k", "v"));
    meta.set("missingChild", MissingNode.getInstance());

    GenerateVideosOperation op =
        GenerateVideosOperation.builder().build().fromApiResponse(apiResp, false);

    Map<String, Object> parsedMeta = op.metadata().orElseThrow(AssertionError::new);
    assertTrue(parsedMeta.get("pojoChild") instanceof Map);
    assertEquals("v", ((Map<?, ?>) parsedMeta.get("pojoChild")).get("k"));
    assertTrue(parsedMeta.containsKey("missingChild"));
    assertNull(parsedMeta.get("missingChild"));

    String jsonBefore = op.toJson();
    meta.put("after", "mutated");
    assertEquals(jsonBefore, op.toJson());
  }
}
