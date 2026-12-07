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
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.genai.Client;
import com.google.genai.gaos.models.operations.UploadEnvironmentFileRequest;
import com.google.genai.types.HttpOptions;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/** Unit tests for path traversal validation and URL encoding in {@link Files}. */
public final class EnvironmentFilesValidationTest {

  private static final String[][] INVALID_CASES =
      new String[][] {
        {"env_123", "../../models"},
        {"env_123", "src/../../../v1beta/files"},
        {"env_123", "src/%2e%2e/secret"},
        {"env_123", "src/..;foo/bar"},
        {"env_123", "src\\..\\secret"},
        {"env_123", "src/main.py?extra=1"},
        {"env_123", "src/main.py#frag"},
        {"env_123", "src/{api_version}/main.py"},
        {"env_123", "src/main.py\n"},
        {"env_123", "src//main.py"},
        {"env_123", "src/./main.py"},
        {"env_123", "src/"},
        {"env_123", "/"},
        {"env_123", ""},
        {"", "src/main.py"},
        {"environments/", "src/main.py"},
        {"../other", "src/main.py"},
        {"..;foo", "src/main.py"},
        {"env_123/extra", "src/main.py"},
        {"env_123?x=1", "src/main.py"},
        {"{path}", "src/main.py"},
        {"env\n1", "src/main.py"},
      };

  @Test
  public void validateEnvironmentIdAndPath_acceptValidInputs() {
    assertEquals("env_123", Files.validateEnvironmentId("env_123"));
    assertEquals("env_123", Files.validateEnvironmentId("environments/env_123"));
    assertEquals("src/main.py", Files.validateEnvironmentFilePath("/src/main.py"));
    assertEquals("reports/my file.txt", Files.validateEnvironmentFilePath("reports/my file.txt"));
  }

  @Test
  public void validateEnvironmentIdAndPath_rejectNulls() {
    assertThrows(IllegalArgumentException.class, () -> Files.validateEnvironmentId(null));
    assertThrows(IllegalArgumentException.class, () -> Files.validateEnvironmentFilePath(null));
  }

  @Test
  public void buildDownloadUrl_percentEncodesSpacesPerSegment() {
    Client client =
        Client.builder()
            .apiKey("test-key")
            .httpOptions(HttpOptions.builder().baseUrl("https://example.com").build())
            .build();
    String url =
        client.environments.files().buildDownloadUrl("environments/env_123", "reports/my file.txt", null);
    assertTrue(
        url.endsWith("/environments/env_123/files/reports/my%20file.txt?alt=media"),
        "Unexpected download URL: " + url);
    assertEquals(url, URI.create(url).toString());
  }

  @Test
  public void downloadAndUpload_rejectTraversalAndDisallowedCharacters() {
    Client client =
        Client.builder()
            .apiKey("test-key")
            .httpOptions(HttpOptions.builder().baseUrl("http://127.0.0.1:1").build())
            .build();
    byte[] data = "data".getBytes(StandardCharsets.UTF_8);

    for (String[] testCase : INVALID_CASES) {
      String badEnv = testCase[0];
      String badPath = testCase[1];
      String ctx = "env=" + badEnv + ", path=" + badPath;

      assertThrows(
          IllegalArgumentException.class,
          () -> client.environments.files().download(badEnv, badPath),
          "sync download should reject: " + ctx);
      assertThrows(
          IllegalArgumentException.class,
          () ->
              client
                  .environments
                  .files()
                  .upload(
                      UploadEnvironmentFileRequest.builder()
                          .environment(badEnv)
                          .path(badPath)
                          .bytes(data)
                          .build()),
          "sync upload should reject: " + ctx);
      assertThrows(
          IllegalArgumentException.class,
          () -> client.async.environments.files().download(badEnv, badPath),
          "async download should reject: " + ctx);
      assertThrows(
          IllegalArgumentException.class,
          () ->
              client
                  .async
                  .environments
                  .files()
                  .upload(
                      UploadEnvironmentFileRequest.builder()
                          .environment(badEnv)
                          .path(badPath)
                          .bytes(data)
                          .build()),
          "async upload should reject: " + ctx);
    }
  }
}
