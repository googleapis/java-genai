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

package com.google.genai.gaos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.genai.Client;
import com.google.genai.gaos.models.environments.CreateEnvironmentRequest;
import com.google.genai.gaos.models.environments.Environment;
import com.google.genai.gaos.models.interactions.AudioContent;
import com.google.genai.gaos.models.interactions.AudioContentMimeType;
import com.google.genai.gaos.models.interactions.Empty;
import com.google.genai.gaos.models.interactions.EnvironmentMode;
import com.google.genai.gaos.models.interactions.Function;
import com.google.genai.gaos.models.interactions.Interaction;
import com.google.genai.gaos.models.interactions.TextDelta;
import com.google.genai.gaos.models.interactions.ToolSearch;
import com.google.genai.gaos.models.interactions.ToolSearchCallStep;
import com.google.genai.gaos.models.interactions.ToolSearchResultStep;
import com.google.genai.gaos.models.operations.CreateInteractionRequest;
import com.google.genai.gaos.models.operations.CreateInteractionRequestBody;
import com.google.genai.gaos.models.operations.GetEnvironmentResponse;
import com.google.genai.gaos.models.operations.ListEnvironmentsRequest;
import com.google.genai.gaos.models.operations.ListEnvironmentsRequestBuilder;
import com.google.genai.gaos.models.operations.ListEnvironmentsResponse;
import com.google.genai.gaos.testmodels.SimulatedShiftedModel;
import com.google.genai.gaos.utils.Options;
import com.google.genai.gaos.utils.Utils;
import com.google.genai.types.ClientOptions;
import com.google.genai.types.HttpOptions;
import com.google.genai.types.HttpRetryOptions;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.Test;

/**
 * Verifies that GAOS operations support both the canonical {@code maxMethodParams: 0} {@code
 * Request}-object overloads and the frozen {@code @Deprecated} {@code v0} compatibility shims.
 */
public final class GaosV0CompatShimsTest {

  private static final MediaType JSON_MEDIA_TYPE = MediaType.get("application/json");
  private static final String LIST_ENVS_JSON =
      "{\"environments\":[{\"id\":\"env-1\",\"status\":\"active\"}],\"next_page_token\":\"\"}";
  private static final String ENV_JSON = "{\"id\":\"env-created\",\"status\":\"active\"}";

  private static final class RecordingInterceptor implements Interceptor {
    final List<HttpUrl> urls = new ArrayList<>();
    String responseJson = LIST_ENVS_JSON;

    @Override
    public Response intercept(Chain chain) {
      Request req = chain.request();
      synchronized (this) {
        urls.add(req.url());
      }
      return new Response.Builder()
          .request(req)
          .protocol(Protocol.HTTP_1_1)
          .code(200)
          .message("OK")
          .header("Content-Type", "application/json")
          .body(ResponseBody.create(responseJson, JSON_MEDIA_TYPE))
          .build();
    }
  }

  private static Client makeClient(Interceptor interceptor, ScheduledExecutorService scheduler) {
    Client.Builder builder =
        Client.builder()
            .apiKey("test-key")
            .vertexAI(false)
            .httpOptions(
                HttpOptions.builder()
                    .retryOptions(HttpRetryOptions.builder().attempts(1).build())
                    .build())
            .clientOptions(
                ClientOptions.builder()
                    .customHttpClient(
                        new OkHttpClient.Builder().addInterceptor(interceptor).build())
                    .build());
    if (scheduler != null) {
      builder.asyncRetryScheduler(scheduler);
    }
    return builder.build();
  }

  @Test
  // Deliberately exercising @Deprecated v0 compatibility shims alongside canonical Request calls.
  @SuppressWarnings("deprecation")
  public void requestObjectAndDeprecatedV0ResourceOverloadsCoexist() throws Exception {
    RecordingInterceptor http = new RecordingInterceptor();
    ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    Client client = makeClient(http, scheduler);
    try {
      // 1. Canonical maxMethodParams: 0 Request-object overload.
      ListEnvironmentsResponse res1 =
          client.environments.listEnvironments(
              ListEnvironmentsRequest.builder().pageSize(7).pageToken("tok-new").build());
      assertTrue(res1.listEnvironmentsResponse().isPresent());
      assertEquals("7", http.urls.get(0).queryParameter("page_size"));
      assertEquals("tok-new", http.urls.get(0).queryParameter("page_token"));

      // 2. Deprecated v0 Direct() overload.
      ListEnvironmentsResponse res2 = client.environments.listEnvironmentsDirect();
      assertTrue(res2.listEnvironmentsResponse().isPresent());
      assertEquals(null, http.urls.get(1).queryParameter("page_size"));

      // 3. Deprecated v0 positional list overload.
      ListEnvironmentsResponse res3 =
          client.environments.listEnvironments("v1beta", 12, "tok-v0", null);
      assertTrue(res3.listEnvironmentsResponse().isPresent());
      assertEquals("12", http.urls.get(2).queryParameter("page_size"));
      assertEquals("tok-v0", http.urls.get(2).queryParameter("page_token"));

      // 4. Async canonical Request-object overload + deprecated v0 Direct() overload.
      com.google.genai.gaos.models.operations.async.ListEnvironmentsResponse res4 =
          client
              .async
              .environments
              .listEnvironments(ListEnvironmentsRequest.builder().pageSize(9).build())
              .get(5, TimeUnit.SECONDS);
      assertTrue(res4.listEnvironmentsResponse().isPresent());
      assertEquals("9", http.urls.get(3).queryParameter("page_size"));

      com.google.genai.gaos.models.operations.async.ListEnvironmentsResponse res5 =
          client.async.environments.listEnvironmentsDirect().get(5, TimeUnit.SECONDS);
      assertTrue(res5.listEnvironmentsResponse().isPresent());

      // 5. Unqualified domain CreateEnvironmentRequest import resolves cleanly to the 1-arg body
      // shim alongside the operation-wrapper CreateEnvironmentRequest overload, plus id-only get.
      http.responseJson = ENV_JSON;
      CreateEnvironmentRequest body = CreateEnvironmentRequest.builder().build();
      assertEquals(
          "env-created",
          client.environments.createEnvironment(body).environment().get().id().orElse(""));
      assertEquals(
          "env-created",
          client
              .environments
              .createEnvironment(
                  com.google.genai.gaos.models.operations.CreateEnvironmentRequest.builder()
                      .body(body)
                      .build())
              .environment()
              .get()
              .id()
              .orElse(""));

      GetEnvironmentResponse getRes = client.environments.getEnvironment("env-created");
      assertEquals("env-created", getRes.environment().get().id().orElse(""));
      assertTrue(http.urls.get(7).encodedPath().endsWith("/environments/env-created"));
    } finally {
      client.close();
      scheduler.shutdownNow();
    }
  }

  @Test
  // Deliberately exercising @Deprecated v0 RequestBuilder field setters.
  @SuppressWarnings("deprecation")
  public void requestBuilderSupportsRequestObjectZeroArgAndDeprecatedSetters() {
    RecordingInterceptor http = new RecordingInterceptor();
    Client client = makeClient(http, null);
    try {
      // 1. Zero-setter builder call (listEnvironments().call()).
      assertTrue(
          client.environments.listEnvironments().call().listEnvironmentsResponse().isPresent());
      assertEquals(null, http.urls.get(0).queryParameter("page_size"));

      // 2. Deprecated per-field builder setters (including mode shipped in v2.5.0).
      assertTrue(
          client
              .environments
              .listEnvironments()
              .mode(EnvironmentMode.SELF_HOSTED)
              .pageSize(4)
              .pageToken("p4")
              .call()
              .listEnvironmentsResponse()
              .isPresent());
      assertEquals("self_hosted", http.urls.get(1).queryParameter("mode"));
      assertEquals("4", http.urls.get(1).queryParameter("page_size"));
      assertEquals("p4", http.urls.get(1).queryParameter("page_token"));

      // 3. Canonical .request(req) builder setter.
      assertTrue(
          client
              .environments
              .listEnvironments()
              .request(ListEnvironmentsRequest.builder().pageSize(15).build())
              .call()
              .listEnvironmentsResponse()
              .isPresent());
      assertEquals("15", http.urls.get(2).queryParameter("page_size"));

      // 4. Last-call-wins if caller overrides .pageSize(...) with .request(...), or vice versa.
      assertTrue(
          client
              .environments
              .listEnvironments()
              .pageSize(1)
              .request(ListEnvironmentsRequest.builder().pageSize(20).build())
              .call()
              .listEnvironmentsResponse()
              .isPresent());
      assertEquals("20", http.urls.get(3).queryParameter("page_size"));

      assertTrue(
          client
              .environments
              .listEnvironments()
              .request(ListEnvironmentsRequest.builder().pageSize(20).build())
              .pageSize(2)
              .call()
              .listEnvironmentsResponse()
              .isPresent());
      assertEquals("2", http.urls.get(4).queryParameter("page_size"));

      // 5. Alternating legacy setter -> .request(...) -> legacy setter resets _compatBuilder so
      // fields set before .request(...) do not leak into subsequent legacy setter calls.
      assertTrue(
          client
              .environments
              .listEnvironments()
              .pageSize(99)
              .request(ListEnvironmentsRequest.builder().pageSize(20).build())
              .pageToken("fresh-after-request")
              .call()
              .listEnvironmentsResponse()
              .isPresent());
      assertEquals(null, http.urls.get(5).queryParameter("page_size"));
      assertEquals("fresh-after-request", http.urls.get(5).queryParameter("page_token"));
    } finally {
      client.close();
    }
  }

  @Test
  public void deprecatedAnnotationsMarkOnlyFrozenV0Shims() throws Exception {
    Method canonicalResource =
        Environments.class.getMethod("listEnvironments", ListEnvironmentsRequest.class);
    assertFalse(canonicalResource.isAnnotationPresent(Deprecated.class));

    Method deprecatedDirect = Environments.class.getMethod("listEnvironmentsDirect");
    assertTrue(deprecatedDirect.isAnnotationPresent(Deprecated.class));

    Method deprecatedBodyOverload =
        Environments.class.getMethod("createEnvironment", CreateEnvironmentRequest.class);
    assertTrue(deprecatedBodyOverload.isAnnotationPresent(Deprecated.class));

    Method canonicalBuilderRequest =
        ListEnvironmentsRequestBuilder.class.getMethod("request", ListEnvironmentsRequest.class);
    assertFalse(canonicalBuilderRequest.isAnnotationPresent(Deprecated.class));

    Method deprecatedBuilderSetter =
        ListEnvironmentsRequestBuilder.class.getMethod("pageSize", Integer.class);
    assertNotNull(deprecatedBuilderSetter);
    assertTrue(deprecatedBuilderSetter.isAnnotationPresent(Deprecated.class));

    Method deprecatedModeSetter =
        ListEnvironmentsRequestBuilder.class.getMethod("mode", EnvironmentMode.class);
    assertTrue(deprecatedModeSetter.isAnnotationPresent(Deprecated.class));

    Method deprecatedAsyncModeSetter =
        com.google.genai.gaos.models.operations.async.ListEnvironmentsRequestBuilder.class
            .getMethod("mode", EnvironmentMode.class);
    assertTrue(deprecatedAsyncModeSetter.isAnnotationPresent(Deprecated.class));

    Method deprecatedListWithMode =
        Environments.class.getMethod(
            "listEnvironments",
            String.class,
            EnvironmentMode.class,
            Integer.class,
            String.class,
            Options.class);
    assertTrue(deprecatedListWithMode.isAnnotationPresent(Deprecated.class));

    Method deprecatedAsyncListWithMode =
        AsyncEnvironments.class.getMethod(
            "listEnvironments",
            String.class,
            EnvironmentMode.class,
            Integer.class,
            String.class,
            Options.class);
    assertTrue(deprecatedAsyncListWithMode.isAnnotationPresent(Deprecated.class));

    // All frozen v0 non-0-arg POJO constructors (both @JsonCreator and secondary required-only)
    // are @Deprecated while 0-arg constructors remain non-deprecated.
    Constructor<AudioContent> audioAllArgs =
        AudioContent.class.getConstructor(
            Integer.class, String.class, AudioContentMimeType.class, Integer.class, String.class);
    assertTrue(audioAllArgs.isAnnotationPresent(Deprecated.class));
    assertFalse(AudioContent.class.getConstructor().isAnnotationPresent(Deprecated.class));

    assertTrue(
        Environment.class.getConstructor(String.class).isAnnotationPresent(Deprecated.class));
    assertTrue(TextDelta.class.getConstructor(String.class).isAnnotationPresent(Deprecated.class));
    assertFalse(Empty.class.getConstructor().isAnnotationPresent(Deprecated.class));

    // CreateInteractionRequest's frozen v0 constructors (4-arg patched and 1-arg body-only) are
    // both @Deprecated.
    Constructor<CreateInteractionRequest> createIntFourArg =
        CreateInteractionRequest.class.getConstructor(
            String.class,
            CreateInteractionRequestBody.class,
            Boolean.class,
            java.time.Duration.class);
    assertTrue(createIntFourArg.isAnnotationPresent(Deprecated.class));
    assertTrue(
        CreateInteractionRequest.class
            .getConstructor(CreateInteractionRequestBody.class)
            .isAnnotationPresent(Deprecated.class));

    // Live Case-2 & Case-3 verification on real SDK models:
    // - AudioContent gained `processing` in v2.4.0: both the legacy 5-arg constructor (preserved
    //   via a generated compatibility shim) and the shipped 6-arg @JsonCreator are public
    //   @Deprecated, while 0-arg AudioContent() remains public non-deprecated.
    assertEquals(3, AudioContent.class.getConstructors().length);
    // - Function gained `deferLoading` and `shortDescription` in v2.4.0: both the legacy 3-arg
    //   constructor (preserved via a generated compatibility shim) and the shipped 5-arg
    //   @JsonCreator are public @Deprecated, alongside 0-arg Function().
    Constructor<Function> fnV0 =
        Function.class.getConstructor(String.class, String.class, Object.class);
    assertTrue(fnV0.isAnnotationPresent(Deprecated.class));
    assertEquals(3, Function.class.getConstructors().length);
    // - ToolSearch, ToolSearchCallStep, and ToolSearchResultStep shipped in v2.4.0/v2.5.0: their
    //   non-0-arg constructors are preserved as @Deprecated public while 0-arg constructors remain
    //   non-deprecated.
    assertEquals(2, ToolSearch.class.getConstructors().length);
    for (Constructor<?> ctor : ToolSearchCallStep.class.getConstructors()) {
      assertTrue(ctor.isAnnotationPresent(Deprecated.class));
    }
    for (Constructor<?> ctor : ToolSearchResultStep.class.getConstructors()) {
      assertTrue(ctor.isAnnotationPresent(Deprecated.class));
    }
  }

  @Test
  // Deliberately exercising @Deprecated v0 POJO constructors alongside Jackson and Builder.
  @SuppressWarnings("deprecation")
  public void pojoConstructorsAndPackagePrivateJsonCreatorSupportJacksonAndBuilder()
      throws Exception {
    // 1. Existing v0 @Deprecated @JsonCreator POJO deserializes via Jackson and populates
    // Interaction.outputText() via populateOutputProperties().
    Interaction parsedInteraction =
        Utils.mapper()
            .readValue(
                "{\"id\":\"int-1\",\"status\":\"completed\",\"steps\":"
                    + "[{\"type\":\"model_output\",\"content\":"
                    + "[{\"type\":\"text\",\"text\":\"Hello from Jackson\"}]}]}",
                Interaction.class);
    assertEquals("Hello from Jackson", parsedInteraction.outputText().orElse(null));

    AudioContent legacyAudio =
        new AudioContent(2, "ZGF0YQ==", AudioContentMimeType.AUDIO_WAV, 44100, "gs://b/a.wav");
    assertEquals(Integer.valueOf(2), legacyAudio.channels().orElse(null));
    assertEquals("audio", legacyAudio.type());

    // 2. Simulated Case-2 POJO in another package: shifted 3-arg @JsonCreator is package-private,
    // while frozen 2-arg v0 @Deprecated constructor is public.
    Constructor<?>[] publicCtors = SimulatedShiftedModel.class.getConstructors();
    assertEquals(1, publicCtors.length);
    assertEquals(2, publicCtors[0].getParameterCount());
    assertTrue(publicCtors[0].isAnnotationPresent(Deprecated.class));

    Constructor<?>[] declaredCtors = SimulatedShiftedModel.class.getDeclaredConstructors();
    boolean sawPkgPrivateThreeArg = false;
    for (Constructor<?> ctor : declaredCtors) {
      if (ctor.getParameterCount() == 3) {
        assertFalse(Modifier.isPublic(ctor.getModifiers()));
        sawPkgPrivateThreeArg = true;
      }
    }
    assertTrue(sawPkgPrivateThreeArg);

    // Jackson deserializes JSON (including the newly added `mode` field) across packages through
    // the package-private @JsonCreator constructor and runs post-init hooks.
    SimulatedShiftedModel fromJson =
        Utils.mapper()
            .readValue(
                "{\"id\":\"m-json\",\"label\":\"lbl\",\"mode\":\"byos\"}",
                SimulatedShiftedModel.class);
    assertEquals("m-json", fromJson.id());
    assertEquals("lbl", fromJson.label().orElse(null));
    assertEquals("byos", fromJson.mode());
    assertEquals("m-json:lbl:byos", fromJson.derivedSummary());

    // Frozen v0 2-arg constructor delegates through Builder.build(), preserving defaults,
    // post-init hooks, and @Nonnull precondition checks.
    SimulatedShiftedModel fromV0Shim = new SimulatedShiftedModel("m-v0", "legacy");
    assertEquals("m-v0", fromV0Shim.id());
    assertEquals("hosted_default", fromV0Shim.mode());
    assertEquals("m-v0:legacy:hosted_default", fromV0Shim.derivedSummary());

    assertThrows(
        IllegalArgumentException.class, () -> new SimulatedShiftedModel(null, "bad-null-id"));

    // Builder sets the newly added field cleanly.
    SimulatedShiftedModel fromBuilder =
        SimulatedShiftedModel.builder().id("m-builder").mode("custom").build();
    assertEquals("custom", fromBuilder.mode());
    assertEquals("m-builder::custom", fromBuilder.derivedSummary());
  }
}
