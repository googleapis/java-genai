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
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.api.core.BetaApi;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.common.collect.ImmutableMap;
import com.google.genai.types.HttpOptions;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

public class ClientTest {
  private static final String API_KEY = "api-key";
  private static final String PROJECT = "project";
  private static final String LOCATION = "location";
  private static final HttpOptions HTTP_OPTIONS = HttpOptions.builder().baseUrl("test-url").build();
  private static final DebugConfig DEBUG_CONFIG =
      new DebugConfig("replay", "replay-id", "replay-dir");
  private static final GoogleCredentials CREDENTIALS = GoogleCredentials.newBuilder().build();

  @Test
  public void testInitClientFromBuilder_mldev() {
    // Act
    Client client = Client.builder().apiKey(API_KEY).vertexAI(false).build();

    // Assert
    assertEquals(API_KEY, client.apiKey());
    assertEquals(null, client.project());
    assertEquals(null, client.location());
    assertFalse(client.vertexAI());
    assertEquals("https://generativelanguage.googleapis.com", client.baseUrl().orElse(null));
  }

  @Test
  public void testInitClientFromBuilder_vertex() {
    // Act
    Client client =
        Client.builder()
            .project(PROJECT)
            .location(LOCATION)
            .credentials(CREDENTIALS)
            .vertexAI(true)
            .build();

    // Assert
    assertEquals(null, client.apiKey());
    assertEquals(PROJECT, client.project());
    assertEquals(LOCATION, client.location());
    assertTrue(client.vertexAI());
    assertEquals(
        String.format("https://%s-aiplatform.googleapis.com", LOCATION),
        client.baseUrl().orElse(null));
  }

  @Test
  public void testInitClientFromBuilder_withCredentialsAndHttpOptions() {
    // Act
    Client client =
        Client.builder()
            .project(PROJECT)
            .location(LOCATION)
            .credentials(CREDENTIALS)
            .vertexAI(true)
            .httpOptions(HTTP_OPTIONS)
            .build();

    // Assert
    assertEquals(null, client.apiKey());
    assertEquals(PROJECT, client.project());
    assertEquals(LOCATION, client.location());
    assertTrue(client.vertexAI());
    assertEquals("test-url", client.baseUrl().orElse(null));
  }

  @Test
  public void testReplayClient_mldev() {
    // Act
    Client client =
        Client.builder().apiKey(API_KEY).vertexAI(false).debugConfig(DEBUG_CONFIG).build();

    // Assert
    assertEquals(API_KEY, client.apiKey());
    assertEquals("replay", client.clientMode());
    assertEquals("replay-id", client.debugConfig().replayId());
    assertEquals("replay-dir", client.debugConfig().replaysDirectory());
  }

  @Test
  public void testReplayClient_vertex() {

    // Act
    Client client =
        Client.builder()
            .project(PROJECT)
            .location(LOCATION)
            .credentials(CREDENTIALS)
            .vertexAI(true)
            .debugConfig(DEBUG_CONFIG)
            .build();

    // Assert
    assertEquals(PROJECT, client.project());
    assertEquals(LOCATION, client.location());
    assertTrue(client.vertexAI());
    assertEquals("replay", client.clientMode());
    assertEquals("replay-id", client.debugConfig().replayId());
    assertEquals("replay-dir", client.debugConfig().replaysDirectory());
  }

  @Test
  public void testInitClientFromBuilder_setApiKeyInVertex() {
    // Act
    Client client = Client.builder().apiKey(API_KEY).vertexAI(true).build();

    // Assert
    assertEquals(API_KEY, client.apiKey());
    assertEquals(null, client.project());
    assertEquals(null, client.location());
    assertTrue(client.vertexAI());
    assertEquals("https://aiplatform.googleapis.com", client.baseUrl().orElse(null));
  }

  @Test
  public void testInitClientFromBuilder_setProjectInMldev_throwsException() {
    // Act
    IllegalArgumentException exception =
        assertThrows(
            IllegalArgumentException.class,
            () -> Client.builder().vertexAI(false).project(PROJECT).build());

    // Assert
    assertEquals("Gemini API does not support project/location.", exception.getMessage());
  }

  @Test
  public void testInitClientFromBuilder_setBothApiKeyAndProject_throwsException() {
    // Act
    IllegalArgumentException exception =
        assertThrows(
            IllegalArgumentException.class,
            () -> Client.builder().apiKey(API_KEY).project(PROJECT).build());

    // Assert
    assertEquals("Gemini API does not support project/location.", exception.getMessage());
  }

  @Test
  public void testInitClientFromBuilder_setApiKeyAndProjectAndLocationInVertex_success() {
    // Act
    Client client =
        Client.builder().apiKey(API_KEY).project(PROJECT).location(LOCATION).vertexAI(true).build();

    // Assert
    assertEquals(API_KEY, client.apiKey());
    assertEquals(PROJECT, client.project());
    assertEquals(LOCATION, client.location());
    assertTrue(client.vertexAI());
    assertEquals("https://location-aiplatform.googleapis.com", client.baseUrl().orElse(null));
  }

  @Test
  public void testSetDefaultBaseUrls() {
    // Act
    Client.setDefaultBaseUrls(Optional.of("gemini-base-url"), Optional.of("vertex-base-url"));
    Client vertexClient =
        Client.builder()
            .project(PROJECT)
            .location(LOCATION)
            .credentials(CREDENTIALS)
            .vertexAI(true)
            .build();
    Client mldevClient = Client.builder().apiKey(API_KEY).vertexAI(false).build();

    assertEquals("gemini-base-url", mldevClient.baseUrl().orElse(null));
    assertEquals("vertex-base-url", vertexClient.baseUrl().orElse(null));

    // Reset the base URLs after the test.
    Client.setDefaultBaseUrls(Optional.empty(), Optional.empty());
  }

  @Test
  public void testInitClientFromBuilder_globalLocation() {
    // Act
    Client client =
        Client.builder()
            .project(PROJECT)
            .location("global")
            .credentials(CREDENTIALS)
            .vertexAI(true)
            .build();

    // Assert
    assertEquals("global", client.location());
    assertTrue(client.vertexAI());
    assertEquals("https://aiplatform.googleapis.com", client.baseUrl().orElse(null));
  }

  @Test
  public void testInitClientFromBuilder_globalLocationWithCustomBaseUrl() {
    // Act
    Client client =
        Client.builder()
            .httpOptions(HttpOptions.builder().baseUrl("https://my-endpoint.com").build())
            .vertexAI(true)
            .build();

    // Assert
    assertEquals(null, client.location());
    assertTrue(client.vertexAI());
    assertEquals("https://my-endpoint.com", client.baseUrl().orElse(null));
  }

  @Test
  void enterpriseFlag_whenSetToTrue_isRespected() {
    Client client =
        Client.builder()
            .enterprise(true)
            .project("project")
            .location("location")
            .credentials(CREDENTIALS)
            .build();

    assertTrue(client.vertexAI());
  }

  @Test
  void enterpriseFlag_whenSetToFalse_isRespected() {
    Client client = Client.builder().enterprise(false).apiKey("api-key").build();
    assertFalse(client.vertexAI());
  }

  @Test
  void vertexAIFlag_whenSetToTrue_isRespected() {
    Client client =
        Client.builder()
            .vertexAI(true)
            .project("project")
            .location("location")
            .credentials(CREDENTIALS)
            .build();

    assertTrue(client.vertexAI());
  }

  @Test
  void conflictingFlags_throwsException() {
    IllegalArgumentException exception =
        assertThrows(
            IllegalArgumentException.class,
            () ->
                Client.builder()
                    .enterprise(true)
                    .vertexAI(false)
                    .credentials(CREDENTIALS)
                    .project("project")
                    .location("location")
                    .build());
    assertEquals(
        "enterprise and vertexAI flags have conflicting values, please set enterprise value only.",
        exception.getMessage());
  }

  @Test
  void nonConflictingFlags_doesNotThrowException() {
    Client client =
        Client.builder()
            .enterprise(true)
            .vertexAI(true)
            .project("project")
            .location("location")
            .credentials(CREDENTIALS)
            .build();

    assertTrue(client.vertexAI());
  }

  @Test
  void enterpriseEnvVar_isRespected() {
    try (MockedStatic<ApiClient> mocked =
            Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS);
        MockedStatic<GoogleCredentials> mockedCredentials =
            Mockito.mockStatic(GoogleCredentials.class)) {
      mockedCredentials.when(GoogleCredentials::getApplicationDefault).thenReturn(CREDENTIALS);

      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(
              ImmutableMap.of("enterprise", "true", "project", "project", "location", "location"));
      Client client = new Client();
      assertTrue(client.vertexAI());
    }
  }

  @Test
  void vertexAIEnvVar_isRespected() {
    try (MockedStatic<ApiClient> mocked =
            Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS);
        MockedStatic<GoogleCredentials> mockedCredentials =
            Mockito.mockStatic(GoogleCredentials.class)) {
      mockedCredentials.when(GoogleCredentials::getApplicationDefault).thenReturn(CREDENTIALS);

      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(
              ImmutableMap.of("vertexAI", "true", "project", "project", "location", "location"));
      Client client = new Client();
      assertTrue(client.vertexAI());
    }
  }

  @Test
  void enterpriseEnvVar_takesPrecedenceOverVertexAIEnvVar() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(
              ImmutableMap.of(
                  "enterprise", "false", "vertexAI", "true", "googleApiKey", "api-key"));
      Client client = new Client();
      assertFalse(client.vertexAI());
    }
  }

  @Test
  void flags_takePrecedenceOverEnvVars() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(ImmutableMap.of("enterprise", "false"));
      Client client =
          Client.builder()
              .enterprise(true)
              .project("project")
              .location("location")
              .credentials(CREDENTIALS)
              .build();

      assertTrue(client.vertexAI());
    }
  }

  @Test
  void defaultIsFalse_whenNoFlagsOrEnvsAreSet() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(ImmutableMap.of("googleApiKey", "api-key"));
      Client client = new Client();
      assertFalse(client.vertexAI());
    }
  }

  @Test
  void defaultApiVersion_perBackend_whenNoEnvVar() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked.when(ApiClient::defaultEnvironmentVariables).thenReturn(ImmutableMap.of());
      Client mldevClient = Client.builder().apiKey(API_KEY).vertexAI(false).build();
      assertEquals(
          Optional.of(ApiClient.GOOGLE_AI_API_DEFAULT_VERSION),
          mldevClient.models.apiClient.httpOptions().apiVersion());

      Client vertexClient =
          Client.builder()
              .project(PROJECT)
              .location(LOCATION)
              .credentials(CREDENTIALS)
              .vertexAI(true)
              .build();
      assertEquals(
          Optional.of("v1beta1"), vertexClient.models.apiClient.httpOptions().apiVersion());
    }
  }

  @Test
  void apiVersionEnvVar_emptyString_fallsBackToDefault() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(ImmutableMap.of("googleApiKey", "api-key", "apiVersion", ""));
      Client client = new Client();
      assertEquals(
          Optional.of(ApiClient.GOOGLE_AI_API_DEFAULT_VERSION),
          client.models.apiClient.httpOptions().apiVersion());

      Client vertexClient =
          Client.builder()
              .project(PROJECT)
              .location(LOCATION)
              .credentials(CREDENTIALS)
              .vertexAI(true)
              .build();
      assertEquals(
          Optional.of("v1beta1"), vertexClient.models.apiClient.httpOptions().apiVersion());
    }
  }

  @Test
  void apiVersionEnvVar_isRespected_mldev() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(ImmutableMap.of("googleApiKey", "api-key", "apiVersion", "v1alpha"));
      Client client = new Client();
      assertFalse(client.vertexAI());
      assertEquals(Optional.of("v1alpha"), client.models.apiClient.httpOptions().apiVersion());
    }
  }

  @Test
  void apiVersionEnvVar_isRespected_vertex() {
    try (MockedStatic<ApiClient> mocked =
            Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS);
        MockedStatic<GoogleCredentials> mockedCredentials =
            Mockito.mockStatic(GoogleCredentials.class)) {
      mockedCredentials.when(GoogleCredentials::getApplicationDefault).thenReturn(CREDENTIALS);

      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(
              ImmutableMap.of(
                  "vertexAI",
                  "true",
                  "project",
                  "project",
                  "location",
                  "location",
                  "apiVersion",
                  "v1"));
      Client client = new Client();
      assertTrue(client.vertexAI());
      assertEquals(Optional.of("v1"), client.models.apiClient.httpOptions().apiVersion());
    }
  }

  @Test
  void apiVersionEnvVar_appliesToMldevAndVertex() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(ImmutableMap.of("apiVersion", "v1alpha"));

      Client mldevClient = Client.builder().apiKey(API_KEY).vertexAI(false).build();
      assertEquals(
          Optional.of("v1alpha"), mldevClient.models.apiClient.httpOptions().apiVersion());

      Client vertexClient =
          Client.builder()
              .project(PROJECT)
              .location(LOCATION)
              .credentials(CREDENTIALS)
              .vertexAI(true)
              .build();
      assertEquals(
          Optional.of("v1alpha"), vertexClient.models.apiClient.httpOptions().apiVersion());

      Client vertexClientWithExplicitVersion =
          Client.builder()
              .project(PROJECT)
              .location(LOCATION)
              .credentials(CREDENTIALS)
              .vertexAI(true)
              .httpOptions(HttpOptions.builder().apiVersion("v1").build())
              .build();
      assertEquals(
          Optional.of("v1"),
          vertexClientWithExplicitVersion.models.apiClient.httpOptions().apiVersion());
    }
  }

  @Test
  void betaApiVersionEnvVar_selectsBackendBetaVersion() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(ImmutableMap.of("apiVersion", "beta"));

      Client mldevClient = Client.builder().apiKey(API_KEY).vertexAI(false).build();
      assertEquals(Optional.of("v1beta"), mldevClient.models.apiClient.httpOptions().apiVersion());

      Client vertexClient =
          Client.builder()
              .project(PROJECT)
              .location(LOCATION)
              .credentials(CREDENTIALS)
              .vertexAI(true)
              .build();
      assertEquals(
          Optional.of("v1beta1"), vertexClient.models.apiClient.httpOptions().apiVersion());

      Client vertexClientWithExplicitVersion =
          Client.builder()
              .project(PROJECT)
              .location(LOCATION)
              .credentials(CREDENTIALS)
              .vertexAI(true)
              .httpOptions(HttpOptions.builder().apiVersion("v1").build())
              .build();
      assertEquals(
          Optional.of("v1"),
          vertexClientWithExplicitVersion.models.apiClient.httpOptions().apiVersion());
    }
  }

  @Test
  void explicitApiVersion_overridesEnvVar_withoutThrowing() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(ImmutableMap.of("googleApiKey", "api-key", "apiVersion", "v1alpha"));

      Client clientWithHttpOptionsApiVersion =
          Client.builder()
              .apiKey(API_KEY)
              .vertexAI(false)
              .httpOptions(HttpOptions.builder().apiVersion("v1beta").build())
              .build();
      assertEquals(
          Optional.of("v1beta"),
          clientWithHttpOptionsApiVersion.models.apiClient.httpOptions().apiVersion());
    }
  }

  @Test
  void isDefaultApiVersion_trueWhenUnconfigured() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked.when(ApiClient::defaultEnvironmentVariables).thenReturn(ImmutableMap.of());

      Client mldevClient = Client.builder().apiKey(API_KEY).enterprise(false).build();
      assertTrue(mldevClient.isDefaultApiVersion());

      Client enterpriseClient =
          Client.builder()
              .project(PROJECT)
              .location(LOCATION)
              .credentials(CREDENTIALS)
              .enterprise(true)
              .build();
      assertTrue(enterpriseClient.isDefaultApiVersion());

      HttpOptions nonVersionOptions =
          HttpOptions.builder()
              .baseUrl("https://custom.example.com")
              .headers(ImmutableMap.of("X-Test", "1"))
              .timeout(5000)
              .build();
      Client mldevWithNonVersionOptions =
          Client.builder().apiKey(API_KEY).enterprise(false).httpOptions(nonVersionOptions).build();
      assertTrue(mldevWithNonVersionOptions.isDefaultApiVersion());

      Client enterpriseWithNonVersionOptions =
          Client.builder()
              .project(PROJECT)
              .location(LOCATION)
              .credentials(CREDENTIALS)
              .enterprise(true)
              .httpOptions(nonVersionOptions)
              .build();
      assertTrue(enterpriseWithNonVersionOptions.isDefaultApiVersion());
    }
  }

  @Test
  void isDefaultApiVersion_falseWhenHttpOptionsApiVersionSet() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked.when(ApiClient::defaultEnvironmentVariables).thenReturn(ImmutableMap.of());

      for (String version :
          new String[] {ApiClient.GOOGLE_AI_API_DEFAULT_VERSION, "v1", "v1beta", "v1alpha", ""}) {
        Client mldevClient =
            Client.builder()
                .apiKey(API_KEY)
                .enterprise(false)
                .httpOptions(HttpOptions.builder().apiVersion(version).build())
                .build();
        assertFalse(mldevClient.isDefaultApiVersion(), "version=" + version);
      }

      for (String version : new String[] {"v1beta1", "v1", ""}) {
        Client enterpriseClient =
            Client.builder()
                .project(PROJECT)
                .location(LOCATION)
                .credentials(CREDENTIALS)
                .enterprise(true)
                .httpOptions(HttpOptions.builder().apiVersion(version).build())
                .build();
        assertFalse(enterpriseClient.isDefaultApiVersion(), "version=" + version);
      }
    }
  }

  @Test
  void isDefaultApiVersion_envVarHandling() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      HttpOptions nonVersionOptions =
          HttpOptions.builder()
              .baseUrl("https://custom.example.com")
              .headers(ImmutableMap.of("X-Test", "1"))
              .timeout(5000)
              .build();
      for (String envVersion : new String[] {"v1", "v1alpha", "beta"}) {
        mocked
            .when(ApiClient::defaultEnvironmentVariables)
            .thenReturn(ImmutableMap.of("apiVersion", envVersion));

        Client mldevClient = Client.builder().apiKey(API_KEY).enterprise(false).build();
        assertFalse(mldevClient.isDefaultApiVersion(), "envVersion=" + envVersion);

        Client enterpriseClient =
            Client.builder()
                .project(PROJECT)
                .location(LOCATION)
                .credentials(CREDENTIALS)
                .enterprise(true)
                .build();
        assertFalse(enterpriseClient.isDefaultApiVersion(), "envVersion=" + envVersion);

        Client mldevWithNonVersionOptions =
            Client.builder()
                .apiKey(API_KEY)
                .enterprise(false)
                .httpOptions(nonVersionOptions)
                .build();
        assertFalse(mldevWithNonVersionOptions.isDefaultApiVersion(), "envVersion=" + envVersion);

        Client enterpriseWithNonVersionOptions =
            Client.builder()
                .project(PROJECT)
                .location(LOCATION)
                .credentials(CREDENTIALS)
                .enterprise(true)
                .httpOptions(nonVersionOptions)
                .build();
        assertFalse(
            enterpriseWithNonVersionOptions.isDefaultApiVersion(), "envVersion=" + envVersion);
      }

      mocked
          .when(ApiClient::defaultEnvironmentVariables)
          .thenReturn(ImmutableMap.of("googleApiKey", API_KEY, "apiVersion", ""));
      Client emptyEnvClient = new Client();
      assertTrue(emptyEnvClient.isDefaultApiVersion());

      Client emptyEnvEnterpriseClient =
          Client.builder()
              .project(PROJECT)
              .location(LOCATION)
              .credentials(CREDENTIALS)
              .enterprise(true)
              .build();
      assertTrue(emptyEnvEnterpriseClient.isDefaultApiVersion());
    }
  }

  @Test
  void isDefaultApiVersion_replayClient() {
    try (MockedStatic<ApiClient> mocked =
        Mockito.mockStatic(ApiClient.class, Mockito.CALLS_REAL_METHODS)) {
      mocked.when(ApiClient::defaultEnvironmentVariables).thenReturn(ImmutableMap.of());

      Client defaultReplay =
          Client.builder().apiKey(API_KEY).enterprise(false).debugConfig(DEBUG_CONFIG).build();
      assertTrue(defaultReplay.isDefaultApiVersion());

      Client configuredReplay =
          Client.builder()
              .apiKey(API_KEY)
              .enterprise(false)
              .debugConfig(DEBUG_CONFIG)
              .httpOptions(HttpOptions.builder().apiVersion("v1alpha").build())
              .build();
      assertFalse(configuredReplay.isDefaultApiVersion());
    }
  }

  static class TestApiClient extends ApiClient {
    TestApiClient(HttpOptions httpOptions) {
      super(Optional.of("dummy-api-key"), Optional.of(httpOptions), Optional.empty());
    }

    @Override
    public ApiResponse request(
        String httpMethod, String path, String requestJson, Optional<HttpOptions> httpOptions) {
      return null;
    }

    @Override
    public ApiResponse request(
        String httpMethod, String path, byte[] requestBytes, Optional<HttpOptions> httpOptions) {
      return null;
    }

    @Override
    public CompletableFuture<ApiResponse> asyncRequest(
        String httpMethod, String path, String requestJson, Optional<HttpOptions> httpOptions) {
      return null;
    }

    @Override
    public CompletableFuture<ApiResponse> asyncRequest(
        String httpMethod, String path, byte[] requestBytes, Optional<HttpOptions> httpOptions) {
      return null;
    }

    @Override
    public void close() {}
  }

  @Test
  void testBuildRequest_preservesBaseUrlPath() throws Exception {
    HttpOptions httpOptions =
        HttpOptions.builder().baseUrl("http://my-proxy.company.com/api/Gemini/Proxy").build();
    TestApiClient client = new TestApiClient(httpOptions);

    okhttp3.Request request =
        client.buildRequest(
            "POST",
            "https://generativelanguage.googleapis.com/upload/v1beta/files?upload_id=xxx",
            new byte[0],
            Optional.empty());

    assertEquals(
        "http://my-proxy.company.com/api/Gemini/Proxy/upload/v1beta/files?upload_id=xxx",
        request.url().toString());
  }

  @Test
  void testExperimentalGaosFieldsAnnotatedWithBetaApi() throws Exception {
    for (String fieldName : new String[] {"agents", "environments", "triggers", "credentials"}) {
      BetaApi syncAnnotation = Client.class.getField(fieldName).getAnnotation(BetaApi.class);
      assertTrue(
          syncAnnotation != null && syncAnnotation.value().contains("experimental"),
          "Expected @BetaApi on Client." + fieldName);

      BetaApi asyncAnnotation =
          Client.Async.class.getField(fieldName).getAnnotation(BetaApi.class);
      assertTrue(
          asyncAnnotation != null && asyncAnnotation.value().contains("experimental"),
          "Expected @BetaApi on Client.Async." + fieldName);
    }
  }
}
