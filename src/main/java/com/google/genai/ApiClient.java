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

import static com.google.common.base.Preconditions.checkNotNull;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.api.core.InternalApi;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.genai.errors.GenAiIOException;
import com.google.genai.types.ClientOptions;
import com.google.genai.types.HttpOptions;
import com.google.genai.types.HttpRetryOptions;
import com.google.genai.types.ProxyOptions;
import com.google.genai.types.ProxyType;
import com.google.genai.types.ResourceScope.Known;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;
import java.util.stream.Stream;
import okhttp3.Credentials;
import okhttp3.Dispatcher;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jspecify.annotations.Nullable;

/** Interface for an API client which issues HTTP requests to the GenAI APIs. */
@InternalApi
public abstract class ApiClient implements AutoCloseable {

  // {x-version-update-start:google-genai:released}
  private static final String SDK_VERSION = "2.12.0";
  // {x-version-update-end:google-genai:released}
  static final String GOOGLE_AI_API_DEFAULT_VERSION =
      "v1";
  private static final Logger logger = Logger.getLogger(ApiClient.class.getName());

  // Preserves Jackson's default Include.ALWAYS so explicit null overrides in HttpOptions.extraBody
  // are serialized identically to `new ObjectMapper()` (unlike JsonSerializable.objectMapper()
  // which configures Include.NON_ABSENT).
  private static final ObjectMapper DEFAULT_OBJECT_MAPPER = new ObjectMapper();

  private static final String API_VERSION_PLACEHOLDER = "{api_version}";

  private static final ImmutableSet<String> METHODS_WITH_BODY =
      ImmutableSet.of("POST", "PATCH", "PUT");

  private static final ImmutableSet<String> VALID_HTTP_METHODS =
      ImmutableSet.<String>builder().addAll(METHODS_WITH_BODY).add("GET").add("DELETE").build();

  private static final ImmutableSet<String> MULTI_REGIONAL_LOCATIONS = ImmutableSet.of("us", "eu");

  private static Optional<String> geminiBaseUrl = Optional.empty();
  private static Optional<String> vertexBaseUrl = Optional.empty();

  final OkHttpClient httpClient;
  HttpOptions httpOptions;
  final boolean vertexAI;
  private final boolean defaultApiVersion;
  final Optional<ClientOptions> clientOptions;

  final Optional<String> customBaseUrl;
  // For Google AI APIs
  final Optional<String> apiKey;
  // For Vertex AI APIs
  final Optional<String> project;
  final Optional<String> location;
  final Optional<GoogleCredentials> credentials;

  /** Constructs an ApiClient for Google AI APIs. */
  protected ApiClient(
      Optional<String> apiKey,
      Optional<HttpOptions> customHttpOptions,
      Optional<ClientOptions> clientOptions) {
    checkNotNull(apiKey, "API Key cannot be null");
    checkNotNull(customHttpOptions, "customHttpOptions cannot be null");
    checkNotNull(clientOptions, "clientOptions cannot be null");

    try {
      this.apiKey = Optional.of(apiKey.orElse(getApiKeyFromEnv()));
    } catch (NullPointerException e) {
      throw new IllegalArgumentException(
          "API key must either be provided or set in the environment variable"
              + " GOOGLE_API_KEY or GEMINI_API_KEY. If both are set, GOOGLE_API_KEY will be used.",
          e);
    }

    this.project = Optional.empty();
    this.location = Optional.empty();
    this.credentials = Optional.empty();
    this.vertexAI = false;
    this.defaultApiVersion =
        computeIsDefaultApiVersion(
            customHttpOptions, defaultEnvironmentVariables().get("apiVersion"));
    this.clientOptions = clientOptions;
    this.customBaseUrl =
        customHttpOptions.flatMap(HttpOptions::baseUrl).map(url -> url.replaceAll("/$", ""));

    this.httpOptions =
        defaultHttpOptions(
            /* vertexAI= */ false, this.location, this.apiKey, this.customBaseUrl, Optional.empty());

    if (customHttpOptions.isPresent()) {
      this.httpOptions = mergeHttpOptions(customHttpOptions.get());
    }

    this.httpClient = createHttpClient(httpOptions, clientOptions);

  }

  ApiClient(
      Optional<String> apiKey,
      Optional<String> project,
      Optional<String> location,
      Optional<GoogleCredentials> credentials,
      Optional<HttpOptions> customHttpOptions,
      Optional<ClientOptions> clientOptions) {
    checkNotNull(apiKey, "API Key cannot be null");
    checkNotNull(project, "project cannot be null");
    checkNotNull(location, "location cannot be null");
    checkNotNull(credentials, "credentials cannot be null");
    checkNotNull(customHttpOptions, "customHttpOptions cannot be null");
    checkNotNull(clientOptions, "clientOptions cannot be null");

    ImmutableMap<String, String> environmentVariables = defaultEnvironmentVariables();

    // Retrieve implicitly set values from the environment.
    String envApiKeyValue = getApiKeyFromEnv();
    String envProjectValue = environmentVariables.get("project");
    String envLocationValue = environmentVariables.get("location");

    // Constructor arguments take priority over environment variables.
    String apiKeyValue = apiKey.orElse(envApiKeyValue);
    String projectValue = project.orElse(envProjectValue);
    String locationValue = location.orElse(envLocationValue);

    // Has environment variable values.
    boolean hasEnvApiKeyValue = envApiKeyValue != null && !envApiKeyValue.isEmpty();
    boolean hasEnvProjectValue = envProjectValue != null && !envProjectValue.isEmpty();
    boolean hasEnvLocationValue = envLocationValue != null && !envLocationValue.isEmpty();

    // Constructor arguments.
    boolean hasApiKey = apiKey != null && apiKey.isPresent();
    boolean hasCredentials = credentials != null && credentials.isPresent();
    boolean hasProject = project != null && project.isPresent();
    boolean hasLocation = location != null && location.isPresent();

    Optional<String> customBaseUrl =
        customHttpOptions.flatMap(HttpOptions::baseUrl).map(url -> url.replaceAll("/$", ""));

    // Validate constructor arguments combinations.
    if (hasCredentials && hasApiKey) {
      throw new IllegalArgumentException(
          "For Vertex AI APIs, API key cannot be set together with credentials. Please provide"
              + " only one of them.");
    }

    // Handle when to use Vertex AI in express mode (api key).
    // Explicit initializer arguments are already validated above.
    if (hasCredentials && hasEnvApiKeyValue) {
      logger.warning(
          "Warning: The user provided Google Cloud credentials will take precedence over the API"
              + " key from the environment variable.");
      apiKeyValue = null;
    }
    if (hasApiKey && !hasProject && !hasLocation && (hasEnvProjectValue || hasEnvLocationValue)) {
      // Explicit API key takes precedence over implicit project/location.
      logger.warning(
          "Warning: The user provided Vertex AI API key will take precedence over the"
              + " project/location from the environment variables.");
      projectValue = null;
      locationValue = null;
    } else if ((hasProject || hasLocation) && !hasApiKey && hasEnvApiKeyValue) {
      // Explicit project/location takes precedence over implicit API key.
      logger.warning(
          "Warning: The user provided project/location will take precedence over the API key from"
              + " the environment variable.");
      apiKeyValue = null;
    } else if (!hasProject
        && !hasLocation
        && !hasApiKey
        && (hasEnvProjectValue || hasEnvLocationValue)
        && hasEnvApiKeyValue) {
      // Implicit project/location takes precedence over implicit API key.
      logger.warning(
          "Warning: The project/location from the environment variables will take precedence over"
              + " the API key from the environment variable.");
      apiKeyValue = null;
    }

    if (locationValue == null && apiKeyValue == null && !customBaseUrl.isPresent()) {
      locationValue = "global";
    } else if (locationValue == null
        && apiKeyValue == null
        && customBaseUrl.isPresent()
        && customBaseUrl.get().endsWith(".googleapis.com")) {
      locationValue = "global";
    }

    boolean hasSufficientAuth =
        (projectValue != null && locationValue != null) || apiKeyValue != null;
    if (!hasSufficientAuth && !customBaseUrl.isPresent()) {
      throw new IllegalArgumentException(
          "Authentication is not set up. Please provide either a project and location, or an API"
              + " key, or a custom base URL.");
    }

    boolean hasConstructorAuth = (hasProject && hasLocation) || hasApiKey;
    HttpOptions.Builder initHttpOptionsBuilder = HttpOptions.builder();
    if (customBaseUrl.isPresent() && !hasConstructorAuth) {
      initHttpOptionsBuilder.baseUrl(customBaseUrl.get());
      projectValue = null;
      locationValue = null;
    } else if ((apiKeyValue != null && locationValue == null && !customBaseUrl.isPresent())
        || (locationValue != null
            && locationValue.equals("global")
            && !customBaseUrl.isPresent())) {
      initHttpOptionsBuilder.baseUrl("https://aiplatform.googleapis.com");
    } else if (locationValue != null
        && MULTI_REGIONAL_LOCATIONS.contains(locationValue)
        && !customBaseUrl.isPresent()) {
      initHttpOptionsBuilder.baseUrl(
          String.format("https://aiplatform.%s.rep.googleapis.com", locationValue));
    } else if (locationValue != null && !customBaseUrl.isPresent()) {
      initHttpOptionsBuilder.baseUrl(
          String.format("https://%s-aiplatform.googleapis.com", locationValue));
    }

    this.apiKey = Optional.ofNullable(apiKeyValue);
    this.project = Optional.ofNullable(projectValue);
    this.location = Optional.ofNullable(locationValue);
    this.customBaseUrl = customBaseUrl;

    // Only set credentials if using project/location and no API key is provided.
    this.credentials =
        (!this.project.isPresent() || this.apiKey.isPresent())
            ? Optional.empty()
            : Optional.of(credentials.orElseGet(() -> defaultCredentials()));

    this.clientOptions = clientOptions;

    this.httpOptions =
        defaultHttpOptions(
            /* vertexAI= */ true,
            this.location,
            this.apiKey,
            this.customBaseUrl,
            initHttpOptionsBuilder.build().baseUrl());

    if (customHttpOptions.isPresent()) {
      this.httpOptions = mergeHttpOptions(customHttpOptions.get());
    }
    this.vertexAI = true;
    this.defaultApiVersion =
        computeIsDefaultApiVersion(customHttpOptions, environmentVariables.get("apiVersion"));
    this.httpClient = createHttpClient(httpOptions, clientOptions);

  }

  private OkHttpClient createHttpClient(
      HttpOptions httpOptions, Optional<ClientOptions> clientOptions) {
    OkHttpClient.Builder builder;
    Optional<OkHttpClient> customClient = clientOptions.flatMap(ClientOptions::customHttpClient);

    if (customClient.isPresent()) {
      builder = customClient.get().newBuilder();
    } else {
      builder = new OkHttpClient.Builder();
      // Remove timeouts by default (OkHttp has a default of 10 seconds)
      builder.connectTimeout(Duration.ofMillis(0));
      builder.readTimeout(Duration.ofMillis(0));
      builder.writeTimeout(Duration.ofMillis(0));

      clientOptions.ifPresent(
          options -> {
            Dispatcher dispatcher = new Dispatcher();
            options.maxConnections().ifPresent(dispatcher::setMaxRequests);
            options.maxConnectionsPerHost().ifPresent(dispatcher::setMaxRequestsPerHost);
            builder.dispatcher(dispatcher);
            options
                .proxyOptions()
                .ifPresent(
                    proxyOptions -> {
                      applyProxyOptions(proxyOptions, builder);
                    });
          });
    }

    HttpRetryOptions retryOptions =
        httpOptions.retryOptions().orElse(HttpRetryOptions.builder().build());
    // RetryInterceptor applies HttpOptions.timeout to each attempt.
    builder.addInterceptor(new RetryInterceptor(retryOptions, httpOptions.timeout()));
    // Must come after RetryInterceptor so that it runs once per attempt.
    builder.addInterceptor(new Reauthorizer());

    return builder.build();
  }

  /** Applies the proxy options to the OkHttpClient builder. */
  private void applyProxyOptions(ProxyOptions proxyOptions, OkHttpClient.Builder builder) {
    final ProxyType proxyType = proxyOptions.type().orElse(new ProxyType("HTTP"));
    final Proxy.Type type;

    switch (proxyType.knownEnum()) {
      case SOCKS:
        type = Proxy.Type.SOCKS;
        break;
      case HTTP:
        type = Proxy.Type.HTTP;
        break;
      case DIRECT:
        builder.proxy(Proxy.NO_PROXY);
        return;
      default:
        throw new IllegalArgumentException("Unsupported proxy type: " + proxyType);
    }
    // Set the proxy for non-direct types.
    String host =
        proxyOptions
            .host()
            .orElseThrow(
                () -> new IllegalArgumentException("Proxy host is required in the ProxyOptions."));
    int port =
        proxyOptions
            .port()
            .orElseThrow(
                () -> new IllegalArgumentException("Proxy port is required in the ProxyOptions."));

    builder.proxy(new Proxy(type, new InetSocketAddress(host, port)));

    // Set the proxy authenticator if username and password are provided.
    boolean userPresent = proxyOptions.username().isPresent();
    boolean passPresent = proxyOptions.password().isPresent();

    if (userPresent != passPresent) {
      throw new IllegalArgumentException(
          "Proxy username and password must both be provided or not at all.");
    }
    if (userPresent && passPresent) {
      final String credential =
          Credentials.basic(proxyOptions.username().get(), proxyOptions.password().get());
      builder.proxyAuthenticator(
          (route, response) -> {
            if (response.request().header("Proxy-Authorization") != null) {
              return null;
            }
            return response
                .request()
                .newBuilder()
                .header("Proxy-Authorization", credential)
                .build();
          });
    }
  }



  /** Builds a HTTP request given the http method, path, and request json string. */
  @SuppressWarnings("unchecked")
  protected Request buildRequest(
      String httpMethod,
      String path,
      String requestJson,
      Optional<HttpOptions> requestHttpOptions) {
    String capitalizedHttpMethod = Ascii.toUpperCase(httpMethod);
    HttpOptions mergedHttpOptions = mergeHttpOptions(requestHttpOptions.orElse(null));

    boolean prependProjectLocation =
        shouldPrependVertexProjectPath(capitalizedHttpMethod, path, mergedHttpOptions);

    if (prependProjectLocation) {
      path =
          String.format("projects/%s/locations/%s/", this.project.get(), this.location.get())
              + path;
    }

    String requestUrl;

    String baseUrl =
        mergedHttpOptions
            .baseUrl()
            .orElseThrow(() -> new IllegalStateException("baseUrl is required."));
    if (baseUrl.endsWith("/")) {
      // Sometimes users set the base URL with a trailing slash, so we need to remove it.
      baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
    }
    String apiVersion =
        mergedHttpOptions
            .apiVersion()
            .orElseThrow(() -> new IllegalStateException("apiVersion is required."));

    if (path.contains(API_VERSION_PLACEHOLDER)) {
      requestUrl = String.format("%s/%s", baseUrl, resolveApiVersionInPath(path, apiVersion));
    } else if (apiVersion.isEmpty()) {
      requestUrl = String.format("%s/%s", baseUrl, path);
    } else {
      requestUrl = String.format("%s/%s/%s", baseUrl, apiVersion, path);
    }

    if (!VALID_HTTP_METHODS.contains(capitalizedHttpMethod)) {
      throw new IllegalArgumentException("Unsupported HTTP method: " + capitalizedHttpMethod);
    }

    RequestBody body;
    if (METHODS_WITH_BODY.contains(capitalizedHttpMethod)) {
      body = RequestBody.create(requestJson, MediaType.parse("application/json"));
    } else {
      body = null;
    }

    if (mergedHttpOptions.extraBody().isPresent() && body != null) {
      try {
        Map<String, Object> requestBodyMap =
            DEFAULT_OBJECT_MAPPER.readValue(requestJson, Map.class);
        mergeMaps(requestBodyMap, mergedHttpOptions.extraBody().get());
        requestJson = DEFAULT_OBJECT_MAPPER.writeValueAsString(requestBodyMap);
        body = RequestBody.create(requestJson, MediaType.parse("application/json"));
      } catch (JsonProcessingException e) {
        logger.warning("Failed to merge extraBody into request body: " + e.getMessage());
        // If merging fails, proceed with the original request body
        body = RequestBody.create(requestJson, MediaType.parse("application/json"));
      }
    } else if (mergedHttpOptions.extraBody().isPresent()) {
      logger.warning(
          "HttpOptions.extraBody is set, but the HTTP method does not support a request body. "
              + "The extraBody will be ignored.");
    }

    Request.Builder requestBuilder =
        new Request.Builder().url(requestUrl).method(capitalizedHttpMethod, body);

    requestHttpOptions.ifPresent(
        httpOptions -> {
          requestBuilder.tag(HttpOptions.class, httpOptions);
          if (httpOptions.retryOptions().isPresent()) {
            requestBuilder.tag(HttpRetryOptions.class, mergedHttpOptions.retryOptions().get());
          }
        });

    setHeaders(requestBuilder, mergedHttpOptions);
    return requestBuilder.build();
  }

  /** Builds a HTTP request given the http method, url, and request bytes. */
  protected Request buildRequest(
      String httpMethod,
      String url,
      byte[] requestBytes,
      Optional<HttpOptions> requestHttpOptions) {
    HttpOptions mergedHttpOptions = mergeHttpOptions(requestHttpOptions.orElse(null));

    String finalUrl = url;
    if (mergedHttpOptions.baseUrl().isPresent()) {
      try {
        URI originalUri = new URI(url);
        URI baseUri = new URI(mergedHttpOptions.baseUrl().get());

        String baseUriPath = baseUri.getRawPath() != null ? baseUri.getRawPath() : "";
        String originalUriPath = originalUri.getRawPath() != null ? originalUri.getRawPath() : "";

        String combinedPath;
        if (baseUriPath.endsWith("/") && originalUriPath.startsWith("/")) {
          combinedPath = baseUriPath + originalUriPath.substring(1);
        } else {
          combinedPath = baseUriPath + originalUriPath;
        }

        finalUrl =
            new URI(
                    baseUri.getScheme(),
                    baseUri.getRawAuthority(),
                    combinedPath,
                    originalUri.getRawQuery(),
                    originalUri.getRawFragment())
                .toString();
      } catch (URISyntaxException e) {
        logger.warning("Failed to rewrite upload URL with base URL: " + e.getMessage());
      }
    }

    if (httpMethod.equalsIgnoreCase("POST")) {
      RequestBody body =
          RequestBody.create(requestBytes, MediaType.get("application/octet-stream"));
      Request.Builder requestBuilder = new Request.Builder().url(finalUrl).post(body);
      requestHttpOptions.ifPresent(
          httpOptions -> {
            if (httpOptions.retryOptions().isPresent()) {
              requestBuilder.tag(HttpRetryOptions.class, mergedHttpOptions.retryOptions().get());
            }
          });
      setHeaders(requestBuilder, mergedHttpOptions);
      return requestBuilder.build();
    } else {
      throw new IllegalArgumentException(
          "The request method with bytes is only supported for POST. Unsupported HTTP method: "
              + httpMethod);
    }
  }

  /**
   * Substitutes {@code {api_version}} in a path template such as {@code
   * upload/{api_version}/files}. When {@code apiVersion} is empty, omits the placeholder segment
   * without leaving a double slash.
   */
  static String resolveApiVersionInPath(String path, String apiVersion) {
    if (!apiVersion.isEmpty()) {
      return path.replace(API_VERSION_PLACEHOLDER, apiVersion);
    }
    return path.replace(API_VERSION_PLACEHOLDER + "/", "")
        .replace("/" + API_VERSION_PLACEHOLDER, "")
        .replace(API_VERSION_PLACEHOLDER, "");
  }

  /** Sets the required headers (including auth) on the request object. */
  private void setHeaders(Request.Builder request, HttpOptions requestHttpOptions) {
    for (Map.Entry<String, String> header :
        requestHttpOptions.headers().orElse(ImmutableMap.of()).entrySet()) {
      request.header(header.getKey(), header.getValue());
    }

    if (apiKey.isPresent()) {
      // Sets API key for Gemini Developer API or Vertex AI Express mode
      request.header("x-goog-api-key", apiKey.get());
    } else if (credentials.isPresent()) {
      GoogleCredentials cred = credentials.get();
      try {
        cred.refreshIfExpired();
      } catch (IOException e) {
        throw new GenAiIOException("Failed to refresh credentials.", e);
      }
      String authorization = "Bearer " + cred.getAccessToken().getTokenValue();
      request.header("Authorization", authorization);
      request.tag(SdkAuthorization.class, new SdkAuthorization(authorization));

      if (cred.getQuotaProjectId() != null) {
        request.header("x-goog-user-project", cred.getQuotaProjectId());
      }
    } else if (!customBaseUrl.isPresent()) {
      throw new IllegalStateException("credentials is required");
    }
  }

  /**
   * Re-applies credentials before each attempt, so that a retried or queued request does not
   * carry an access token that expired after the request was built.
   *
   * <p>The refresh goes through {@link #setHeaders} for the same Boq conformance reason as {@link
   * #refreshAndGetAccessToken}. A request whose Authorization header was changed after the SDK set
   * it is sent unchanged.
   *
   * <p>This must stay a named class: Boq conformance treats a lambda or method reference as a call
   * from where it is created, which would make {@link #setHeaders} reachable from constructing a
   * {@link Client}.
   */
  private final class Reauthorizer implements Interceptor {
    @Override
    public Response intercept(Interceptor.Chain chain) throws IOException {
      Request request = chain.request();
      SdkAuthorization sdkAuthorization = request.tag(SdkAuthorization.class);
      if (sdkAuthorization == null
          || !sdkAuthorization.headerValue.equals(request.header("Authorization"))) {
        return chain.proceed(request);
      }
      Request.Builder builder = request.newBuilder();
      try {
        setHeaders(builder, HttpOptions.builder().build());
      } catch (GenAiIOException e) {
        // OkHttp only reports IOExceptions to async callbacks; others kill the dispatcher thread.
        throw new IOException(e.getMessage(), e);
      }
      return chain.proceed(builder.build());
    }
  }

  /** The Authorization header value that {@link #setHeaders} set on a request. */
  private static final class SdkAuthorization {
    final String headerValue;

    SdkAuthorization(String headerValue) {
      this.headerValue = headerValue;
    }
  }

  /**
   * Refreshes credentials (if needed) and returns the current access token.
   *
   * <p>This method routes through {@link #setHeaders} to leverage existing Boq conformance
   * exemptions that cover the blocking {@code refreshIfExpired()} call in that method.
   */
  @Nullable
  String refreshAndGetAccessToken() {
    if (apiKey.isPresent() || !credentials.isPresent()) {
      return null;
    }
    Request.Builder dummyBuilder = new Request.Builder().url("https://placeholder.invalid");
    setHeaders(dummyBuilder, httpOptions);
    String authHeader = dummyBuilder.build().header("Authorization");
    if (authHeader != null && authHeader.startsWith("Bearer ")) {
      return authHeader.substring("Bearer ".length());
    }
    return null;
  }

  /** Sends a Http request given the http method, path, and request json string. */
  public abstract ApiResponse request(
      String httpMethod, String path, String requestJson, Optional<HttpOptions> httpOptions);

  /** Sends a Http request given the http method, path, and request bytes. */
  public abstract ApiResponse request(
      String httpMethod, String path, byte[] requestBytes, Optional<HttpOptions> httpOptions);

  /**
   * Sends an asynchronous Http request given the http method, path, request json string, and http
   * options.
   */
  public abstract CompletableFuture<ApiResponse> asyncRequest(
      String httpMethod, String path, String requestJson, Optional<HttpOptions> httpOptions);

  /**
   * Sends an asynchronous Http request given the http method, path, request bytes, and http
   * options.
   */
  public abstract CompletableFuture<ApiResponse> asyncRequest(
      String httpMethod, String path, byte[] requestBytes, Optional<HttpOptions> httpOptions);

  /** Returns the library version. */
  static String libraryVersion() {
    // TODO: Automate revisions to the SDK library version.
    String libraryLabel = String.format("google-genai-sdk/%s", SDK_VERSION);
    String languageLabel = "gl-java/" + System.getProperty("java.version");
    return libraryLabel + " " + languageLabel;
  }

  private static boolean computeIsDefaultApiVersion(
      Optional<HttpOptions> customHttpOptions, @Nullable String envApiVersion) {
    return !customHttpOptions.flatMap(HttpOptions::apiVersion).isPresent()
        && (envApiVersion == null || envApiVersion.isEmpty());
  }

  /** Returns whether the client is using Vertex AI APIs. */
  public boolean vertexAI() {
    return vertexAI;
  }

  /** Returns whether no API version was configured for the client. */
  public boolean isDefaultApiVersion() {
    return defaultApiVersion;
  }

  /** Returns the project ID for Vertex AI APIs. */
  public @Nullable String project() {
    return project.orElse(null);
  }

  /** Returns the location for Vertex AI APIs. */
  public @Nullable String location() {
    return location.orElse(null);
  }

  /** Returns the API key for Google AI APIs. */
  public @Nullable String apiKey() {
    return apiKey.orElse(null);
  }

  /** Returns the custom base URL if provided. */
  public @Nullable String customBaseUrl() {
    return customBaseUrl.orElse(null);
  }

  /** Returns the HttpClient for API calls. */
  public OkHttpClient httpClient() {
    return httpClient;
  }

  /** Returns the GoogleCredentials for Vertex AI APIs. */
  public @Nullable GoogleCredentials credentials() {
    return credentials.orElse(null);
  }

  /** Returns the HTTP options for API calls. */
  public HttpOptions httpOptions() {
    return httpOptions;
  }

  /**
   * Merges two maps recursively. If a key exists in both maps, the value from `source` overwrites
   * the value in `target`. If the value is a list, then update the whole list. A warning is logged
   * if the types of the values for the same key are different.
   *
   * @param target The target map to merge into.
   * @param source The source map to merge from.
   */
  @SuppressWarnings("unchecked")
  private void mergeMaps(Map<String, Object> target, Map<String, Object> source) {
    for (Map.Entry<String, Object> entry : source.entrySet()) {
      String key = entry.getKey();
      Object sourceValue = entry.getValue();

      if (target.containsKey(key)) {
        Object targetValue = target.get(key);

        if (targetValue instanceof Map && sourceValue instanceof Map) {
          // Both values are maps, recursively merge them
          mergeMaps((Map<String, Object>) targetValue, (Map<String, Object>) sourceValue);
        } else if (targetValue instanceof List && sourceValue instanceof List) {
          // Both values are lists, replace the target list with the source list
          target.put(key, sourceValue);
        } else {
          // Values are not both maps or both lists, check if they have the same type
          if (targetValue.getClass() != sourceValue.getClass()) {
            logger.warning(
                String.format(
                    "Type mismatch for key '%s'. Original type: %s, new type: %s.  Overwriting"
                        + " with the new value.",
                    key, targetValue.getClass().getName(), sourceValue.getClass().getName()));
          }
          target.put(key, sourceValue);
        }
      } else {
        // Key does not exist in target, add it
        target.put(key, sourceValue);
      }
    }
  }

  private Optional<Map<String, String>> getTimeoutHeader(HttpOptions httpOptionsToApply) {
    if (httpOptionsToApply.timeout().isPresent()) {
      int timeoutInSeconds = (int) Math.ceil((double) httpOptionsToApply.timeout().get() / 1000.0);
      // TODO(b/329147724): Document the usage of X-Server-Timeout header.
      return Optional.of(ImmutableMap.of("X-Server-Timeout", Integer.toString(timeoutInSeconds)));
    }
    return Optional.empty();
  }

  /**
   * Merges two user agent values, handling a special case for vertex-genai-modules.
   *
   * <p>Example:
   * <li>val1 = google-genai-sdk/2.12.0 gl-java/22.0.2
   * <li>val2 = vertex-genai-modules/2.12.0
   * <li>Result: google-genai-sdk/2.12.0+vertex-genai-modules/1.2.3 gl-java/22.0.2
   *
   * @param val1 The first value.
   * @param val2 The second value.
   * @return The merged user agent value.
   */
  private String mergeUserAgentValues(String val1, String val2) {
    String extensionRegex = "^vertex-genai-modules/[^ ]+.*";
    boolean val1Matches = val1.matches(extensionRegex);
    boolean val2Matches = val2.matches(extensionRegex);

    if (val1Matches || val2Matches) {
      String extensionHeader = val1Matches ? val1 : val2;
      String baseHeader = val1Matches ? val2 : val1;

      // Find google-genai-sdk/x.y.z in baseHeader
      if (baseHeader.contains("google-genai-sdk/")) {
        // $1 refers to the matched (google-genai-sdk/[^ ]+) group
        return baseHeader.replaceFirst("(google-genai-sdk/[^ ]+)", "$1+" + extensionHeader);
      }
    }
    return val1 + " " + val2;
  }

  /**
   * Merges the http options to the client's http options.
   *
   * @param httpOptionsToApply the http options to apply
   * @return the merged http options
   */
  HttpOptions mergeHttpOptions(HttpOptions httpOptionsToApply) {
    if (httpOptionsToApply == null) {
      return this.httpOptions;
    }
    HttpOptions.Builder mergedHttpOptionsBuilder = this.httpOptions.toBuilder();

    httpOptionsToApply.baseUrl().ifPresent(mergedHttpOptionsBuilder::baseUrl);
    httpOptionsToApply.baseUrlResourceScope().ifPresent(mergedHttpOptionsBuilder::baseUrlResourceScope);
    httpOptionsToApply.apiVersion().ifPresent(mergedHttpOptionsBuilder::apiVersion);
    httpOptionsToApply.timeout().ifPresent(mergedHttpOptionsBuilder::timeout);
    httpOptionsToApply.extraBody().ifPresent(mergedHttpOptionsBuilder::extraBody);
    httpOptionsToApply.retryOptions().ifPresent(mergedHttpOptionsBuilder::retryOptions);

    if (httpOptionsToApply.headers().isPresent() || httpOptionsToApply.timeout().isPresent()) {
      Stream<Map.Entry<String, String>> headersStream =
          Stream.concat(
              Stream.concat(
                  this.httpOptions.headers().orElse(ImmutableMap.of()).entrySet().stream(),
                  getTimeoutHeader(httpOptionsToApply)
                      .orElse(ImmutableMap.of())
                      .entrySet()
                      .stream()),
              httpOptionsToApply.headers().orElse(ImmutableMap.of()).entrySet().stream());
      final Map<String, String> mergedHeaders = new HashMap<>();
      headersStream.forEach(
          entry ->
              mergedHeaders.merge(
                  entry.getKey(),
                  entry.getValue(),
                  (val1, val2) -> {
                    if (entry.getKey().equals("user-agent")
                        || entry.getKey().equals("x-goog-api-client")) {
                      return mergeUserAgentValues(val1, val2);
                    }
                    return val2;
                  }));
      mergedHttpOptionsBuilder.headers(ImmutableMap.copyOf(mergedHeaders));
    }

    return mergedHttpOptionsBuilder.build();
  }

  static HttpOptions defaultHttpOptions(
      boolean vertexAI,
      Optional<String> location,
      Optional<String> apiKey,
      Optional<String> customBaseUrl,
      Optional<String> initBaseUrl) {
    ImmutableMap.Builder<String, String> defaultHeaders = ImmutableMap.builder();
    defaultHeaders.put("Content-Type", "application/json");
    defaultHeaders.put("user-agent", libraryVersion());
    defaultHeaders.put("x-goog-api-client", libraryVersion());

    HttpOptions.Builder defaultHttpOptionsBuilder =
        HttpOptions.builder().headers(defaultHeaders.build());

    ImmutableMap<String, String> defaultEnvironmentVariables = defaultEnvironmentVariables();
    String envApiVersion = defaultEnvironmentVariables.get("apiVersion");
    if (vertexAI) {
      defaultHttpOptionsBuilder.apiVersion(
          envApiVersion == null || envApiVersion.isEmpty() || envApiVersion.equals("beta")
              ? "v1beta1"
              : envApiVersion);
      String defaultBaseUrl =
          vertexBaseUrl.orElseGet(() -> defaultEnvironmentVariables.get("vertexBaseUrl"));
      if (defaultBaseUrl != null) {
        defaultHttpOptionsBuilder.baseUrl(defaultBaseUrl);
      } else if (initBaseUrl.isPresent()) {
        defaultHttpOptionsBuilder.baseUrl(initBaseUrl.get());
      } else if (customBaseUrl.isPresent()
          && !customBaseUrl.get().endsWith(".googleapis.com")
          && !(location.isPresent() || apiKey.isPresent())) {
        defaultHttpOptionsBuilder.baseUrl(customBaseUrl.get());
      } else if (apiKey.isPresent() || location.get().equalsIgnoreCase("global")) {
        defaultHttpOptionsBuilder.baseUrl("https://aiplatform.googleapis.com");
      } else if (MULTI_REGIONAL_LOCATIONS.contains(location.get())) {
        defaultHttpOptionsBuilder.baseUrl(
            String.format("https://aiplatform.%s.rep.googleapis.com", location.get()));
      } else {
        defaultHttpOptionsBuilder.baseUrl(
            String.format("https://%s-aiplatform.googleapis.com", location.get()));
      }
    } else {
      defaultHttpOptionsBuilder.apiVersion(
          envApiVersion == null || envApiVersion.isEmpty()
              ? GOOGLE_AI_API_DEFAULT_VERSION
              : envApiVersion.equals("beta") ? "v1beta" : envApiVersion);
      String defaultBaseUrl =
          geminiBaseUrl.orElseGet(() -> defaultEnvironmentVariables.get("geminiBaseUrl"));
      if (defaultBaseUrl != null) {
        defaultHttpOptionsBuilder.baseUrl(defaultBaseUrl);
      } else {
        defaultHttpOptionsBuilder.baseUrl("https://generativelanguage.googleapis.com");
      }
    }

    return defaultHttpOptionsBuilder.build();
  }

  boolean shouldPrependVertexProjectPath(
      String httpMethod, String path, HttpOptions httpOptions) {
    if (httpOptions.baseUrlResourceScope().isPresent()
        && httpOptions.baseUrl().isPresent()
        && httpOptions.baseUrlResourceScope().get().knownEnum() == Known.COLLECTION) {
      return false;
    }
    if (!this.vertexAI) {
      return false;
    }
    if (!this.project.isPresent() || !this.location.isPresent()) {
      return false;
    }
    if (path.startsWith("projects/")) {
      return false;
    }
    // These paths are used by Vertex's models.get and models.list calls. For base models Vertex
    // does not accept a project/location prefix (for tuned model the prefix is required).
    if (httpMethod.equals("GET") && path.startsWith("publishers/google/models")) {
      return false;
    }
    return true;
  }

  GoogleCredentials defaultCredentials() {
    try {
      return GoogleCredentials.getApplicationDefault()
          .createScoped("https://www.googleapis.com/auth/cloud-platform");
    } catch (IOException e) {
      throw new GenAiIOException(
          "Failed to get application default credentials, please explicitly provide credentials.",
          e);
    }
  }

  /** Returns the API key from defaultEnvironmentVariables. */
  static String getApiKeyFromEnv() {

    ImmutableMap<String, String> environmentVariables = defaultEnvironmentVariables();

    String googleApiKey = environmentVariables.get("googleApiKey");
    if (googleApiKey != null && googleApiKey.isEmpty()) {
      googleApiKey = null;
    }
    String geminiApiKey = environmentVariables.get("geminiApiKey");
    if (geminiApiKey != null && geminiApiKey.isEmpty()) {
      geminiApiKey = null;
    }
    if (googleApiKey != null && geminiApiKey != null) {
      logger.warning("Both GOOGLE_API_KEY and GEMINI_API_KEY are set. Using GOOGLE_API_KEY.");
    }
    if (googleApiKey != null) {
      return googleApiKey;
    }
    return geminiApiKey;
  }

  /**
   * Returns the default environment variables for the client. Supported environment variables:
   *
   * <ul>
   *   <li>googleApiKey -> GOOGLE_API_KEY environment variable.
   *   <li>geminiApiKey -> GEMINI_API_KEY environment variable.
   *   <li>project -> GOOGLE_CLOUD_PROJECT: Project ID for Vertex AI APIs.
   *   <li>location -> GOOGLE_CLOUD_LOCATION: Location for Vertex AI APIs.
   *   <li>vertexAI -> GOOGLE_GENAI_USE_VERTEXAI: Whether to use Vertex AI APIs(true or false).
   *   <li>geminiBaseUrl -> GOOGLE_GEMINI_BASE_URL: Base URL for Gemini APIs.
   *   <li>vertexBaseUrl -> GOOGLE_VERTEX_BASE_URL: Base URL for Vertex AI APIs.
   * </ul>
   */
  public static ImmutableMap<String, String> defaultEnvironmentVariables() {
    ImmutableMap.Builder<String, String> mapBuilder = ImmutableMap.builder();
    String value;
    value = System.getenv("GOOGLE_API_KEY");
    if (value != null && !value.isEmpty()) {
      mapBuilder.put("googleApiKey", value);
    }
    value = System.getenv("GEMINI_API_KEY");
    if (value != null && !value.isEmpty()) {
      mapBuilder.put("geminiApiKey", value);
    }
    value = System.getenv("GOOGLE_CLOUD_PROJECT");
    if (value != null && !value.isEmpty()) {
      mapBuilder.put("project", value);
    }
    value = System.getenv("GOOGLE_CLOUD_LOCATION");
    if (value != null && !value.isEmpty()) {
      mapBuilder.put("location", value);
    }
    value = System.getenv("GOOGLE_GENAI_USE_VERTEXAI");
    if (value != null && !value.isEmpty()) {
      mapBuilder.put("vertexAI", value);
    }
    value = System.getenv("GOOGLE_GENAI_USE_ENTERPRISE");
    if (value != null && !value.isEmpty()) {
      mapBuilder.put("enterprise", value);
    }
    value = System.getenv("GOOGLE_GEMINI_BASE_URL");
    if (value != null && !value.isEmpty()) {
      mapBuilder.put("geminiBaseUrl", value);
    }
    value = System.getenv("GOOGLE_VERTEX_BASE_URL");
    if (value != null && !value.isEmpty()) {
      mapBuilder.put("vertexBaseUrl", value);
    }
    value = System.getenv("GOOGLE_GENAI_API_VERSION");
    if (value != null && !value.isEmpty()) {
      mapBuilder.put("apiVersion", value);
    }
    return mapBuilder.buildOrThrow();
  }

  /** Overrides the base URLs for the Gemini API and/or Vertex AI API. */
  public static void setDefaultBaseUrls(
      Optional<String> geminiBaseUrl, Optional<String> vertexBaseUrl) {
    ApiClient.geminiBaseUrl = geminiBaseUrl;
    ApiClient.vertexBaseUrl = vertexBaseUrl;
  }

  @Override
  public void close() {
    try {
      httpClient().dispatcher().executorService().shutdown();
      httpClient().connectionPool().evictAll();
      if (httpClient().cache() != null) {
        httpClient().cache().close();
      }

    } catch (IOException e) {
      throw new GenAiIOException("Failed to close the client.", e);
    }
  }
}
