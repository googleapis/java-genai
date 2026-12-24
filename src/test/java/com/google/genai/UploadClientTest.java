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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.genai.types.ClientOptions;
import com.google.genai.types.HttpOptions;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UploadClientTest {

  private static final FakeUploadApiClient API_CLIENT = new FakeUploadApiClient();
  private static final String UPLOAD_URL = "upload-url";
  private static final String FILE_PATH = "./test-file.txt";
  private static final int CHUNK_SIZE = 10;
  private static final int TEST_BYTES_SIZE = 95;
  private byte[] testBytes;

  @BeforeEach
  public void setUp() {
    API_CLIENT.files.clear();
    API_CLIENT.lastHeaders = null;
    File file = new File(FILE_PATH);
    Random random = new Random();
    testBytes = new byte[TEST_BYTES_SIZE];
    random.nextBytes(testBytes);
    try {
      FileOutputStream fos = new FileOutputStream(file);
      fos.write(testBytes);
      fos.close();
    } catch (IOException e) {
      System.err.println("An error occurred while writing to the file: " + e.getMessage());
    }
  }

  @Test
  public void upload_file_success() throws IOException {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    ResponseBody responseBody = uploadClient.upload(UPLOAD_URL, FILE_PATH, Optional.empty());
    assertBytesEqual(testBytes, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertNotNull(responseBody);
  }

  @Test
  public void upload_bytes_success() throws IOException {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    ResponseBody responseBody = uploadClient.upload(UPLOAD_URL, testBytes, Optional.empty());
    assertBytesEqual(testBytes, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertNotNull(responseBody);
  }

  @Test
  public void upload_stream_success() throws IOException {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    ResponseBody responseBody;
    try (InputStream inputStream = new FileInputStream(FILE_PATH)) {
      responseBody = uploadClient.upload(UPLOAD_URL, inputStream, testBytes.length, Optional.empty());
    }
    assertBytesEqual(testBytes, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertNotNull(responseBody);
  }

  @Test
  public void upload_file_with_retriable_error_success() throws IOException {
    API_CLIENT.makeFileUploadFail(UPLOAD_URL, 1);
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    ResponseBody responseBody = uploadClient.upload(UPLOAD_URL, FILE_PATH, Optional.empty());
    assertBytesEqual(testBytes, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertNotNull(responseBody);
  }

  @Test
  public void upload_file_retries_exhausted_throws() throws IOException {
    API_CLIENT.makeFileUploadFail(UPLOAD_URL, 4);
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    assertThrows(
        IllegalStateException.class, () -> uploadClient.upload(UPLOAD_URL, FILE_PATH, Optional.empty()));
  }

  @Test
  public void upload_with_http_options_success() throws IOException {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    Map<String, String> customHeaders = new HashMap<>();
    customHeaders.put("X-My-Custom-Header", "my-test-value");
    HttpOptions httpOptions = HttpOptions.builder().headers(customHeaders).build();

    ResponseBody responseBody = uploadClient.upload(UPLOAD_URL, testBytes, Optional.of(httpOptions));

    assertBytesEqual(testBytes, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertNotNull(responseBody);

    // Ensure the fake client actually received the custom header intact
    assertEquals("my-test-value", API_CLIENT.lastHeaders.get("X-My-Custom-Header"));
  }


  @Test
  public void upload_with_http_options_does_not_override_required_headers() throws IOException {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    Map<String, String> customHeaders = new HashMap<>();
    // User accidentally or maliciously tries to override the upload offset
    customHeaders.put("X-Goog-Upload-Offset", "99999");
    customHeaders.put("X-Goog-Upload-Command", "invalid-command");
    HttpOptions httpOptions = HttpOptions.builder().headers(customHeaders).build();

    ResponseBody responseBody = uploadClient.upload(UPLOAD_URL, testBytes, Optional.of(httpOptions));

    assertBytesEqual(testBytes, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertNotNull(responseBody);

    // Verify that the SDK's calculated offset and commands were used instead of the user's.
    // FakeUploadApiClient strictly asserts the offset and command, so if the user's "99999" 
    // had leaked through, FakeUploadApiClient would have thrown an IllegalArgumentException.
    assertEquals("upload, finalize", API_CLIENT.lastHeaders.get("X-Goog-Upload-Command"));
    assertEquals(String.valueOf(TEST_BYTES_SIZE - (TEST_BYTES_SIZE % CHUNK_SIZE)), API_CLIENT.lastHeaders.get("X-Goog-Upload-Offset"));
  }

  @Test
  public void upload_emptyBytes_success() {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    byte[] empty = new byte[0];

    ResponseBody responseBody = uploadClient.upload(UPLOAD_URL, empty, Optional.empty());

    assertNotNull(responseBody);
    assertBytesEqual(empty, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertEquals("upload, finalize", API_CLIENT.lastHeaders.get("X-Goog-Upload-Command"));
    assertEquals("0", API_CLIENT.lastHeaders.get("X-Goog-Upload-Offset"));
  }

  @Test
  public void upload_emptyStream_success() throws IOException {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    byte[] empty = new byte[0];

    ResponseBody responseBody;
    try (InputStream inputStream = new ByteArrayInputStream(empty)) {
      responseBody = uploadClient.upload(UPLOAD_URL, inputStream, 0L, Optional.empty());
    }

    assertNotNull(responseBody);
    assertBytesEqual(empty, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertEquals("upload, finalize", API_CLIENT.lastHeaders.get("X-Goog-Upload-Command"));
    assertEquals("0", API_CLIENT.lastHeaders.get("X-Goog-Upload-Offset"));
  }

  @Test
  public void upload_exactSingleChunkSize_success() {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    byte[] payload = new byte[CHUNK_SIZE];
    new Random(1).nextBytes(payload);

    ResponseBody responseBody = uploadClient.upload(UPLOAD_URL, payload, Optional.empty());

    assertNotNull(responseBody);
    assertBytesEqual(payload, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertEquals("upload, finalize", API_CLIENT.lastHeaders.get("X-Goog-Upload-Command"));
    assertEquals("0", API_CLIENT.lastHeaders.get("X-Goog-Upload-Offset"));
  }

  @Test
  public void upload_exactMultipleOfChunkSize_success() {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    byte[] payload = new byte[CHUNK_SIZE * 3];
    new Random(2).nextBytes(payload);

    ResponseBody responseBody = uploadClient.upload(UPLOAD_URL, payload, Optional.empty());

    assertNotNull(responseBody);
    assertBytesEqual(payload, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertEquals("upload, finalize", API_CLIENT.lastHeaders.get("X-Goog-Upload-Command"));
    assertEquals(String.valueOf(CHUNK_SIZE * 2), API_CLIENT.lastHeaders.get("X-Goog-Upload-Offset"));
  }

  @Test
  public void upload_shortReadingStream_singleChunk_success() throws IOException {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    byte[] payload = new byte[8];
    new Random(3).nextBytes(payload);

    ResponseBody responseBody;
    try (InputStream inputStream = shortReadingStream(payload, 3)) {
      responseBody = uploadClient.upload(UPLOAD_URL, inputStream, payload.length, Optional.empty());
    }

    assertNotNull(responseBody);
    assertBytesEqual(payload, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertEquals("upload, finalize", API_CLIENT.lastHeaders.get("X-Goog-Upload-Command"));
    assertEquals("0", API_CLIENT.lastHeaders.get("X-Goog-Upload-Offset"));
  }

  @Test
  public void upload_shortReadingStream_exactChunkMultiple_success() throws IOException {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    byte[] payload = new byte[CHUNK_SIZE * 3];
    new Random(4).nextBytes(payload);

    ResponseBody responseBody;
    try (InputStream inputStream = shortReadingStream(payload, 3)) {
      responseBody = uploadClient.upload(UPLOAD_URL, inputStream, payload.length, Optional.empty());
    }

    assertNotNull(responseBody);
    assertBytesEqual(payload, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertEquals("upload, finalize", API_CLIENT.lastHeaders.get("X-Goog-Upload-Command"));
    assertEquals(String.valueOf(CHUNK_SIZE * 2), API_CLIENT.lastHeaders.get("X-Goog-Upload-Offset"));
  }

  @Test
  public void upload_shortReadingStream_partialFinalChunk_success() throws IOException {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    byte[] payload = new byte[25];
    new Random(5).nextBytes(payload);

    ResponseBody responseBody;
    try (InputStream inputStream = shortReadingStream(payload, 3)) {
      responseBody = uploadClient.upload(UPLOAD_URL, inputStream, payload.length, Optional.empty());
    }

    assertNotNull(responseBody);
    assertBytesEqual(payload, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertEquals("upload, finalize", API_CLIENT.lastHeaders.get("X-Goog-Upload-Command"));
    assertEquals("20", API_CLIENT.lastHeaders.get("X-Goog-Upload-Offset"));
  }

  @Test
  public void upload_prematureEofMidChunk_finalizesCleanly() throws IOException {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    byte[] actualBytes = new byte[15];
    new Random(6).nextBytes(actualBytes);

    ResponseBody responseBody;
    try (InputStream inputStream = new ByteArrayInputStream(actualBytes)) {
      responseBody = uploadClient.upload(UPLOAD_URL, inputStream, 50L, Optional.empty());
    }

    assertNotNull(responseBody);
    assertBytesEqual(actualBytes, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertEquals("upload, finalize", API_CLIENT.lastHeaders.get("X-Goog-Upload-Command"));
    assertEquals("10", API_CLIENT.lastHeaders.get("X-Goog-Upload-Offset"));
  }

  @Test
  public void upload_prematureEofOnChunkBoundary_finalizesCleanly() throws IOException {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    byte[] actualBytes = new byte[20];
    new Random(7).nextBytes(actualBytes);

    ResponseBody responseBody;
    try (InputStream inputStream = new ByteArrayInputStream(actualBytes)) {
      responseBody = uploadClient.upload(UPLOAD_URL, inputStream, 50L, Optional.empty());
    }

    assertNotNull(responseBody);
    assertBytesEqual(actualBytes, API_CLIENT.files.get(UPLOAD_URL).uploadedBytes);
    assertEquals("upload, finalize", API_CLIENT.lastHeaders.get("X-Goog-Upload-Command"));
    assertEquals("20", API_CLIENT.lastHeaders.get("X-Goog-Upload-Offset"));
  }

  @Test
  public void upload_exceedingTwoGiB_tracksLongOffsetWithoutOverflow() throws IOException {
    long totalSize = (long) Integer.MAX_VALUE + 10_000_000L;
    AtomicLong expectedOffset = new AtomicLong(0L);
    AtomicLong maxSeenOffset = new AtomicLong(-1L);
    AtomicInteger finalizeCount = new AtomicInteger(0);

    ApiClient countingApiClient =
        new ApiClient(
            Optional.of("fake-api-key"),
            Optional.<HttpOptions>empty(),
            Optional.<ClientOptions>empty()) {
          @Override
          public ApiResponse request(
              String httpMethod,
              String path,
              String requestJson,
              Optional<HttpOptions> httpOptions) {
            throw new UnsupportedOperationException();
          }

          @Override
          public ApiResponse request(
              String httpMethod,
              String path,
              byte[] requestBytes,
              Optional<HttpOptions> httpOptions) {
            Map<String, String> headers = httpOptions.get().headers().get();
            long offset = Long.parseLong(headers.get("X-Goog-Upload-Offset"));
            assertEquals(expectedOffset.get(), offset);
            maxSeenOffset.set(offset);
            expectedOffset.addAndGet(requestBytes.length);

            String command = headers.get("X-Goog-Upload-Command");
            boolean isFinal = "upload, finalize".equals(command);
            if (isFinal) {
              finalizeCount.incrementAndGet();
            } else {
              assertEquals("upload", command);
            }
            return new FakeApiResponse(
                Headers.of("X-Goog-Upload-Status", isFinal ? "final" : "active"),
                ResponseBody.create("", MediaType.get("text/plain")));
          }

          @Override
          public CompletableFuture<ApiResponse> asyncRequest(
              String httpMethod,
              String path,
              String requestJson,
              Optional<HttpOptions> httpOptions) {
            throw new UnsupportedOperationException();
          }

          @Override
          public CompletableFuture<ApiResponse> asyncRequest(
              String httpMethod,
              String path,
              byte[] requestBytes,
              Optional<HttpOptions> httpOptions) {
            throw new UnsupportedOperationException();
          }
        };

    InputStream syntheticLargeStream =
        new InputStream() {
          private long remaining = totalSize;

          @Override
          public int read() {
            if (remaining <= 0) {
              return -1;
            }
            remaining--;
            return 0;
          }

          @Override
          public int read(byte[] b, int off, int len) {
            if (remaining <= 0) {
              return -1;
            }
            int toRead = (int) Math.min(len, remaining);
            remaining -= toRead;
            return toRead;
          }
        };

    UploadClient uploadClient = new UploadClient(countingApiClient);
    ResponseBody responseBody =
        uploadClient.upload(UPLOAD_URL, syntheticLargeStream, totalSize, Optional.empty());

    assertNotNull(responseBody);
    assertEquals(totalSize, expectedOffset.get());
    assertEquals(1, finalizeCount.get());
    assertTrue(
        maxSeenOffset.get() > Integer.MAX_VALUE,
        "Expected final chunk offset to exceed Integer.MAX_VALUE");
  }

  @Test
  public void upload_negativeSize_throwsIllegalArgumentException() {
    UploadClient uploadClient = new UploadClient(API_CLIENT, CHUNK_SIZE);
    assertThrows(
        IllegalArgumentException.class,
        () ->
            uploadClient.upload(
                UPLOAD_URL, new ByteArrayInputStream(new byte[0]), -1L, Optional.empty()));
  }

  @Test
  public void constructor_nonPositiveChunkSize_throwsIllegalArgumentException() {
    assertThrows(IllegalArgumentException.class, () -> new UploadClient(API_CLIENT, 0));
    assertThrows(IllegalArgumentException.class, () -> new UploadClient(API_CLIENT, -1));
  }

  private static InputStream shortReadingStream(byte[] data, int maxBytesPerRead) {
    return new FilterInputStream(new ByteArrayInputStream(data)) {
      @Override
      public int read(byte[] b, int off, int len) throws IOException {
        return super.read(b, off, Math.min(len, maxBytesPerRead));
      }
    };
  }


  private void assertBytesEqual(byte[] expected, ArrayList<Byte> actual) {
    assertEquals(expected.length, actual.size());
    for (int i = 0; i < expected.length; i++) {
      assertEquals(expected[i], actual.get(i));
    }
  }

  @AfterEach
  public void tearDown() {
    File fileToDelete = new File(FILE_PATH);
    if (fileToDelete.exists()) {
      fileToDelete.delete();
    }
  }
}
