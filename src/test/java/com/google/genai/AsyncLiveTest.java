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

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.JsonNode;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.genai.types.ClientOptions;
import com.google.genai.types.Content;
import com.google.genai.types.FunctionDeclaration;
import com.google.genai.types.HttpOptions;
import com.google.genai.types.HttpRetryOptions;
import com.google.genai.types.LiveClientContextUpdate;
import com.google.genai.types.LiveClientContextUpdateTools;
import com.google.genai.types.LiveConnectConfig;
import com.google.genai.types.LiveServerMessage;
import com.google.genai.types.Part;
import com.google.genai.types.ResourceScope;
import com.google.genai.types.Tool;
import com.google.genai.types.VoiceActivity;
import com.google.genai.types.VoiceActivityType;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URI;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

public class AsyncLiveTest {
  private ApiClient apiClient;
  private AsyncLive asyncLive;

  @BeforeEach
  public void setUp() {
    apiClient = mock(ApiClient.class);
    asyncLive = new AsyncLive(apiClient);
  }

  @Test
  public void testGetWebSocketUri_VertexCustomBaseUrlNoAuth() throws Exception {
    when(apiClient.vertexAI()).thenReturn(true);
    when(apiClient.customBaseUrl()).thenReturn("https://my-custom-endpoint.com");
    when(apiClient.project()).thenReturn(null);
    when(apiClient.location()).thenReturn(null);
    when(apiClient.apiKey()).thenReturn(null);
    when(apiClient.httpOptions())
        .thenReturn(HttpOptions.builder().baseUrl("https://my-custom-endpoint.com").build());

    Method getWebSocketUri =
        AsyncLive.class.getDeclaredMethod("getWebSocketUri", HttpOptions.class);
    getWebSocketUri.setAccessible(true);
    URI uri = (URI) getWebSocketUri.invoke(asyncLive, apiClient.httpOptions());

    assertEquals("wss://my-custom-endpoint.com", uri.toString());
  }

  @Test
  public void testGetWebSocketHeaders_VertexQuotaProject() throws Exception {
    GoogleCredentials credentials = mock(GoogleCredentials.class);
    when(credentials.getAccessToken())
        .thenReturn(AccessToken.newBuilder().setTokenValue("test-token").build());
    when(credentials.getQuotaProjectId()).thenReturn("test-quota-project");

    when(apiClient.vertexAI()).thenReturn(true);
    when(apiClient.credentials()).thenReturn(credentials);
    when(apiClient.httpOptions()).thenReturn(HttpOptions.builder().build());

    Method getWebSocketHeaders =
        AsyncLive.class.getDeclaredMethod("getWebSocketHeaders", HttpOptions.class);
    getWebSocketHeaders.setAccessible(true);
    Map<String, String> headers =
        (Map<String, String>) getWebSocketHeaders.invoke(asyncLive, apiClient.httpOptions());

    assertEquals("Bearer test-token", headers.get("Authorization"));
    assertEquals("test-quota-project", headers.get("x-goog-user-project"));
  }

  @Test
  public void testGetWebSocketHeaders_VertexApiKey() throws Exception {
    when(apiClient.vertexAI()).thenReturn(true);
    when(apiClient.apiKey()).thenReturn("vertex-api-key");
    when(apiClient.credentials()).thenReturn(null);
    when(apiClient.httpOptions()).thenReturn(HttpOptions.builder().build());

    Method getWebSocketHeaders =
        AsyncLive.class.getDeclaredMethod("getWebSocketHeaders", HttpOptions.class);
    getWebSocketHeaders.setAccessible(true);
    Map<String, String> headers =
        (Map<String, String>) getWebSocketHeaders.invoke(asyncLive, apiClient.httpOptions());

    assertEquals("vertex-api-key", headers.get("x-goog-api-key"));
  }

  @Test
  public void testGetWebSocketUri_GoogleAiEphemeralToken() throws Exception {
    when(apiClient.vertexAI()).thenReturn(false);
    when(apiClient.apiKey()).thenReturn("auth_tokens/ephemeral-token");
    when(apiClient.httpOptions()).thenReturn(HttpOptions.builder()
        .baseUrl("https://generativelanguage.googleapis.com")
        .apiVersion("v1alpha")
        .build());

    Method getWebSocketUri =
        AsyncLive.class.getDeclaredMethod("getWebSocketUri", HttpOptions.class);
    getWebSocketUri.setAccessible(true);
    URI uri = (URI) getWebSocketUri.invoke(asyncLive, apiClient.httpOptions());

    assertTrue(uri.toString().contains("BidiGenerateContentConstrained"));
    assertTrue(uri.toString().contains("v1alpha"));
  }

  @Test
  public void testGetWebSocketUri_GoogleAiDefaultApiVersion() throws Exception {
    when(apiClient.vertexAI()).thenReturn(false);
    when(apiClient.apiKey()).thenReturn("api-key");
    when(apiClient.httpOptions())
        .thenReturn(
            HttpOptions.builder().baseUrl("https://generativelanguage.googleapis.com").build());

    Method getWebSocketUri =
        AsyncLive.class.getDeclaredMethod("getWebSocketUri", HttpOptions.class);
    getWebSocketUri.setAccessible(true);
    URI uri = (URI) getWebSocketUri.invoke(asyncLive, apiClient.httpOptions());

    assertEquals(
        "wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage."
            + ApiClient.GOOGLE_AI_API_DEFAULT_VERSION
            + ".GenerativeService.BidiGenerateContent",
        uri.toString());
  }

  @Test
  public void testGetWebSocketHeaders_GoogleAiEphemeralToken() throws Exception {
    when(apiClient.vertexAI()).thenReturn(false);
    when(apiClient.apiKey()).thenReturn("auth_tokens/ephemeral-token");
    when(apiClient.httpOptions()).thenReturn(HttpOptions.builder().build());

    Method getWebSocketHeaders =
        AsyncLive.class.getDeclaredMethod("getWebSocketHeaders", HttpOptions.class);
    getWebSocketHeaders.setAccessible(true);
    Map<String, String> headers =
        (Map<String, String>) getWebSocketHeaders.invoke(asyncLive, apiClient.httpOptions());

    assertEquals("Token auth_tokens/ephemeral-token", headers.get("Authorization"));
  }

  @Test
  public void testMergeHttpOptions_NoRequestHttpOptions_UsesClientHttpOptions() throws Exception {
    HttpOptions clientHttpOptions = HttpOptions.builder().apiVersion("v1beta").build();
    when(apiClient.httpOptions()).thenReturn(clientHttpOptions);

    assertEquals(clientHttpOptions, invokeMergeHttpOptions(asyncLive, null));
    assertEquals(
        clientHttpOptions, invokeMergeHttpOptions(asyncLive, LiveConnectConfig.builder().build()));
  }

  @Test
  public void testConnect_RequestHttpOptionsOverrideClientHttpOptions() throws Exception {
    Request handshake =
        liveHandshake(
            Client.builder()
                .apiKey("api-key")
                .vertexAI(false)
                .httpOptions(
                    HttpOptions.builder()
                        .headers(
                            ImmutableMap.of("x-goog-api-client", "client-lib/1.0", "X-Client", "c"))
                        .build()),
            LiveConnectConfig.builder()
                .httpOptions(
                    HttpOptions.builder()
                        .baseUrl("https://example.com")
                        .apiVersion("v1alpha")
                        .headers(
                            ImmutableMap.of(
                                "x-goog-api-client", "request-lib/2.0", "X-Request", "r"))
                        .build())
                .build());

    assertEquals(
        "https://example.com/ws/google.ai.generativelanguage.v1alpha.GenerativeService"
            + ".BidiGenerateContent",
        handshake.url().toString());
    String apiClientHeader = handshake.header("x-goog-api-client");
    assertTrue(apiClientHeader.startsWith("google-genai-sdk/"), apiClientHeader);
    assertTrue(apiClientHeader.endsWith(" client-lib/1.0 request-lib/2.0"), apiClientHeader);
    assertEquals("c", handshake.header("X-Client"));
    assertEquals("r", handshake.header("X-Request"));
    assertEquals("api-key", handshake.header("x-goog-api-key"));
  }

  @Test
  public void testConnect_VertexRequestHttpOptionsOverrideClientHttpOptions() throws Exception {
    Request handshake =
        liveHandshake(
            Client.builder().apiKey("api-key").vertexAI(true),
            LiveConnectConfig.builder()
                .httpOptions(
                    HttpOptions.builder()
                        .apiVersion("v1")
                        .headers(ImmutableMap.of("x-goog-api-client", "request-lib/2.0"))
                        .build())
                .build());

    assertEquals(
        "https://aiplatform.googleapis.com/ws/google.cloud.aiplatform.v1.LlmBidiService"
            + "/BidiGenerateContent",
        handshake.url().toString());
    String apiClientHeader = handshake.header("x-goog-api-client");
    assertTrue(apiClientHeader.startsWith("google-genai-sdk/"), apiClientHeader);
    assertTrue(apiClientHeader.endsWith(" request-lib/2.0"), apiClientHeader);
    assertEquals("api-key", handshake.header("x-goog-api-key"));
  }

  /**
   * Connects through a client built by {@code clientBuilder} and returns the live handshake request
   * it sent, which it then fails.
   */
  private static Request liveHandshake(Client.Builder clientBuilder, LiveConnectConfig config)
      throws Exception {
    BlockingQueue<Request> handshakes = new LinkedBlockingQueue<>();
    OkHttpClient httpClient =
        new OkHttpClient.Builder()
            .addInterceptor(
                chain -> {
                  handshakes.add(chain.request());
                  throw new IOException("Live handshake recorded");
                })
            .build();
    try (Client client =
        clientBuilder
            .clientOptions(ClientOptions.builder().customHttpClient(httpClient).build())
            .build()) {
      CompletableFuture<AsyncSession> unusedSession =
          client.async.live.connect("gemini-live", config);
      Request handshake = handshakes.poll(10, SECONDS);
      assertNotNull(handshake);
      return handshake;
    }
  }

  @Test
  public void testConnect_RequestHttpOptionsAreNotSentInSetupRequest() throws Exception {
    AsyncLive live =
        new AsyncLive(
            new HttpApiClient(Optional.of("api-key"), Optional.empty(), Optional.empty()));
    LiveConnectConfig config =
        LiveConnectConfig.builder()
            .httpOptions(
                HttpOptions.builder()
                    .headers(ImmutableMap.of("x-goog-api-client", "request-lib/2.0"))
                    .build())
            .build();

    Method getSetupRequest =
        AsyncLive.class.getDeclaredMethod("getSetupRequest", String.class, LiveConnectConfig.class);
    getSetupRequest.setAccessible(true);
    String setupRequest = (String) getSetupRequest.invoke(live, "gemini-live", config);

    assertFalse(setupRequest.contains("httpOptions"), setupRequest);
    assertFalse(setupRequest.contains("request-lib"), setupRequest);
  }

  @Test
  public void testConnect_UnsupportedRequestHttpOptions_Throws() {
    LiveConnectConfig config =
        LiveConnectConfig.builder()
            .httpOptions(
                HttpOptions.builder()
                    .headers(ImmutableMap.of("X-Request", "r"))
                    .baseUrlResourceScope(ResourceScope.Known.COLLECTION)
                    .timeout(1000)
                    .extraBody(ImmutableMap.of("key", "value"))
                    .retryOptions(HttpRetryOptions.builder().attempts(2).build())
                    .build())
            .build();

    IllegalArgumentException e =
        assertThrows(IllegalArgumentException.class, () -> asyncLive.connect("model", config));

    assertTrue(
        e.getMessage().endsWith("but got: baseUrlResourceScope, timeout, extraBody, retryOptions."),
        e.getMessage());
  }

  private static HttpOptions invokeMergeHttpOptions(AsyncLive live, LiveConnectConfig config)
      throws Exception {
    Method mergeHttpOptions =
        AsyncLive.class.getDeclaredMethod("mergeHttpOptions", LiveConnectConfig.class);
    mergeHttpOptions.setAccessible(true);
    return (HttpOptions) mergeHttpOptions.invoke(live, config);
  }

  @Test
  public void testOnMessage_PopulatesSetupCompleteWithVoiceConsent() throws Exception {
    CompletableFuture<AsyncSession> future = new CompletableFuture<>();
    URI uri = new URI("wss://test");
    Map<String, String> headers = new HashMap<>();
    String setupRequest = "{}";

    AsyncLive.GenAiWebSocketClient client =
        new AsyncLive.GenAiWebSocketClient(uri, headers, setupRequest, future, apiClient);

    String message =
        "{\"setupComplete\":{\"voiceConsentSignature\":{\"signature\":\"test_sig\"}}}";

    client.onMessage(message);

    AsyncSession session = future.get();
    assertTrue(session != null);
    assertTrue(session.setupComplete() != null);
    assertTrue(session.setupComplete().voiceConsentSignature().isPresent());
    assertEquals(
        "test_sig", session.setupComplete().voiceConsentSignature().get().signature().get());
  }

  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  public void testSendContextUpdate_SystemInstruction(boolean vertexAI) throws Exception {
    when(apiClient.vertexAI()).thenReturn(vertexAI);
    AsyncLive.GenAiWebSocketClient websocket = mock(AsyncLive.GenAiWebSocketClient.class);
    AsyncSession session = new AsyncSession(apiClient, websocket, "test-session", null);

    LiveClientContextUpdate update =
        LiveClientContextUpdate.builder()
            .systemInstruction(
                Content.fromParts(Part.fromText("You are a helpful assistant.")))
            .build();

    session.sendContextUpdate(update).get();

    ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
    verify(websocket).send(captor.capture());
    JsonNode sentJson = JsonSerializable.stringToJsonNode(captor.getValue());
    assertTrue(sentJson.has("contextUpdate"));
    assertEquals(
        "You are a helpful assistant.",
        sentJson
            .get("contextUpdate")
            .get("systemInstruction")
            .get("parts")
            .get(0)
            .get("text")
            .asText());
  }

  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  public void testSendContextUpdate_ClearTools(boolean vertexAI) throws Exception {
    when(apiClient.vertexAI()).thenReturn(vertexAI);
    AsyncLive.GenAiWebSocketClient websocket = mock(AsyncLive.GenAiWebSocketClient.class);
    AsyncSession session = new AsyncSession(apiClient, websocket, "test-session", null);

    LiveClientContextUpdate update =
        LiveClientContextUpdate.builder()
            .tools(LiveClientContextUpdateTools.builder().tools(ImmutableList.of()).build())
            .build();

    session.sendContextUpdate(update).get();

    ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
    verify(websocket).send(captor.capture());
    JsonNode sentJson = JsonSerializable.stringToJsonNode(captor.getValue());
    assertTrue(sentJson.has("contextUpdate"));
    assertTrue(sentJson.get("contextUpdate").has("tools"));
    assertEquals(0, sentJson.get("contextUpdate").get("tools").get("tools").size());
  }

  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  public void testSendContextUpdate_WithFunctionDeclaration(boolean vertexAI) throws Exception {
    when(apiClient.vertexAI()).thenReturn(vertexAI);
    AsyncLive.GenAiWebSocketClient websocket = mock(AsyncLive.GenAiWebSocketClient.class);
    AsyncSession session = new AsyncSession(apiClient, websocket, "test-session", null);

    Tool tool =
        Tool.builder()
            .functionDeclarations(
                ImmutableList.of(
                    FunctionDeclaration.builder()
                        .name("get_current_weather")
                        .description("Gets the weather for a location.")
                        .build()))
            .build();
    LiveClientContextUpdate update =
        LiveClientContextUpdate.builder()
            .tools(LiveClientContextUpdateTools.builder().tools(ImmutableList.of(tool)).build())
            .build();

    session.sendContextUpdate(update).get();

    ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
    verify(websocket).send(captor.capture());
    JsonNode sentJson = JsonSerializable.stringToJsonNode(captor.getValue());
    assertTrue(sentJson.has("contextUpdate"));
    JsonNode toolsNode = sentJson.get("contextUpdate").get("tools").get("tools");
    assertEquals(1, toolsNode.size());
    assertEquals(
        "get_current_weather",
        toolsNode.get(0).get("functionDeclarations").get(0).get("name").asText());
  }

  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  public void testSendContextUpdate_BothSystemInstructionAndTools(boolean vertexAI)
      throws Exception {
    when(apiClient.vertexAI()).thenReturn(vertexAI);
    AsyncLive.GenAiWebSocketClient websocket = mock(AsyncLive.GenAiWebSocketClient.class);
    AsyncSession session = new AsyncSession(apiClient, websocket, "test-session", null);

    Tool tool =
        Tool.builder()
            .functionDeclarations(
                ImmutableList.of(
                    FunctionDeclaration.builder()
                        .name("get_current_weather")
                        .description("Gets the weather for a location.")
                        .build()))
            .build();
    LiveClientContextUpdate update =
        LiveClientContextUpdate.builder()
            .systemInstruction(
                Content.fromParts(Part.fromText("Updated instruction.")))
            .tools(LiveClientContextUpdateTools.builder().tools(ImmutableList.of(tool)).build())
            .build();

    session.sendContextUpdate(update).get();

    ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
    verify(websocket).send(captor.capture());
    JsonNode sentJson = JsonSerializable.stringToJsonNode(captor.getValue());
    assertTrue(sentJson.has("contextUpdate"));
    assertEquals(
        "Updated instruction.",
        sentJson
            .get("contextUpdate")
            .get("systemInstruction")
            .get("parts")
            .get(0)
            .get("text")
            .asText());
    JsonNode toolsNode = sentJson.get("contextUpdate").get("tools").get("tools");
    assertEquals(1, toolsNode.size());
    assertEquals(
        "get_current_weather",
        toolsNode.get(0).get("functionDeclarations").get(0).get("name").asText());
  }
  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  public void testHandleIncomingMessage_VoiceActivityTypePreserved(boolean vertexAI)
          throws Exception {
    when(apiClient.vertexAI()).thenReturn(vertexAI);
    CompletableFuture<AsyncSession> sessionFuture = new CompletableFuture<>();
    AsyncLive.GenAiWebSocketClient websocket =
            new AsyncLive.GenAiWebSocketClient(
                    URI.create("wss://example.com"),
                    ImmutableMap.of(),
                    "{}",
                    sessionFuture,
                    apiClient);

    AtomicReference<LiveServerMessage> received = new AtomicReference<>();
    websocket.setMessageCallback(received::set);
    // Complete setup handshake so subsequent messages go through the message callback path.
    websocket.onMessage("{\"setupComplete\":{}}");
    assertTrue(sessionFuture.isDone());

    websocket.onMessage(
            "{\"voiceActivity\":{\"type\":\"ACTIVITY_START\",\"audioOffset\":\"0.360s\"}}");
    LiveServerMessage startMessage = received.get();
    assertNotNull(startMessage);
    assertTrue(startMessage.voiceActivity().isPresent());
    VoiceActivity startActivity = startMessage.voiceActivity().get();
    assertTrue(startActivity.audioOffset().isPresent());
    assertEquals(Duration.ofMillis(360), startActivity.audioOffset().get());
    assertTrue(startActivity.voiceActivityType().isPresent());
    assertEquals(
            VoiceActivityType.Known.ACTIVITY_START,
            startActivity.voiceActivityType().get().knownEnum());

    websocket.onMessage(
            "{\"voiceActivity\":{\"type\":\"ACTIVITY_END\",\"audioOffset\":\"3.520s\"}}");
    LiveServerMessage endMessage = received.get();
    assertNotNull(endMessage);
    assertTrue(endMessage.voiceActivity().isPresent());
    VoiceActivity endActivity = endMessage.voiceActivity().get();
    assertTrue(endActivity.audioOffset().isPresent());
    assertEquals(Duration.ofMillis(3520), endActivity.audioOffset().get());
    assertTrue(endActivity.voiceActivityType().isPresent());
    assertEquals(
            VoiceActivityType.Known.ACTIVITY_END,
            endActivity.voiceActivityType().get().knownEnum());
  }
}
