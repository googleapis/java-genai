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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.BinaryNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.MissingNode;
import com.fasterxml.jackson.databind.node.NullNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.POJONode;
import com.google.genai.errors.GenAiIOException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class JsonSerializableTest {

  // Jackson's default limit is 20,000,000
  private static final int DEFAULT_LIMIT = 20_000_000;
  // A new limit for testing
  private static final int NEW_LIMIT = 30_000_000;

  /** A simple helper class that extends JsonSerializable for testing deserialization. */
  static class TestPayload extends JsonSerializable {
    @JsonProperty("largeField")
    public String largeField;
  }

  @AfterEach
  void tearDown() {
    // Reset the static mapper to its default state
    JsonSerializable.setMaxReadLength(DEFAULT_LIMIT);
  }

  /** Helper method to create a large JSON string. */
  private String createLargeJson(int jsonSize) {
    StringBuilder sb = new StringBuilder();
    sb.append("{\"largeField\":\"");
    for (int i = 0; i < jsonSize; i++) {
      sb.append('a');
    }
    sb.append("\"}");
    return sb.toString();
  }

  @Test
  void fromJsonString_withDefaultLimit_failsOnLargeString() {
    // Arrange
    String json = createLargeJson(DEFAULT_LIMIT + 100); // ~20.0001 MB

    // Act
    // assertThrows returns the exception, which we can store and inspect
    GenAiIOException exception =
        assertThrows(
            GenAiIOException.class,
            () -> {
              TestPayload.fromJsonString(json, TestPayload.class);
            });

    // Assert
    assertTrue(exception.getCause() instanceof JsonProcessingException);
    assertTrue(exception.getCause().getMessage().contains("String value length"));
    assertTrue(exception.getCause().getMessage().contains("exceeds the maximum allowed (20000000"));
  }

  @Test
  void fromJsonString_withCustomLimit_succeedsOnLargeString() {
    // Arrange
    JsonSerializable.setMaxReadLength(NEW_LIMIT); // 30MB
    String json = createLargeJson(DEFAULT_LIMIT + 100); // ~20.0001 MB

    // Act
    TestPayload payload = TestPayload.fromJsonString(json, TestPayload.class);

    // Assert
    assertNotNull(payload);
    assertEquals(DEFAULT_LIMIT + 100, payload.largeField.length());
  }

  @Test
  void fromJsonString_withCustomLimit_failsOnEvenLargerString() {
    // Arrange
    JsonSerializable.setMaxReadLength(NEW_LIMIT); // 30MB
    String json = createLargeJson(NEW_LIMIT + 100); // ~30.0001 MB

    // Act
    GenAiIOException exception =
        assertThrows(
            GenAiIOException.class,
            () -> {
              TestPayload.fromJsonString(json, TestPayload.class);
            });

    // Assert
    assertTrue(exception.getCause() instanceof JsonProcessingException);
    assertTrue(exception.getCause().getMessage().contains("String value length"));
    assertTrue(exception.getCause().getMessage().contains("exceeds the maximum allowed (30000000"));
  }

  @Test
  void setMaxReadLength_withInvalidInput_throwsException() {
    // Act & Assert for 0
    IllegalArgumentException ex1 =
        assertThrows(
            IllegalArgumentException.class,
            () -> {
              JsonSerializable.setMaxReadLength(0);
            });
    assertEquals("Invalid JSON max read length: 0", ex1.getMessage());

    // Act & Assert for -100
    IllegalArgumentException ex2 =
        assertThrows(
            IllegalArgumentException.class,
            () -> {
              JsonSerializable.setMaxReadLength(-100);
            });
    assertEquals("Invalid JSON max read length: -100", ex2.getMessage());
  }

  @Test
  void toJsonNode_existingJsonNode_returnsDetachedCopy() {
    ObjectNode src = JsonNodeFactory.instance.objectNode();
    src.put("a", "1");

    ObjectNode copy = (ObjectNode) JsonSerializable.toJsonNode(src);
    assertNotSame(src, copy);
    assertEquals(src, copy);
    copy.put("x", 1);
    assertFalse(src.has("x"));
  }

  @Test
  void toJsonNodeInternal_existingJsonNode_returnsSameInstance() {
    ObjectNode nested = JsonNodeFactory.instance.objectNode();
    nested.put("empty", "");
    nested.putNull("nil");
    nested.put("maxInt64", Long.MAX_VALUE);
    nested.put("minInt64", Long.MIN_VALUE);
    nested.set("bytes", new BinaryNode(new byte[] {1, 2, 3, -1}));
    ArrayNode array = nested.putArray("items");
    array.addObject().put("k", "v");
    array.add(NullNode.getInstance());

    assertSame(nested, JsonSerializable.toJsonNodeInternal(nested));
    assertEquals(JsonSerializable.toJsonNode(nested), nested);
    assertSame(array, JsonSerializable.toJsonNodeInternal(array));
    assertSame(NullNode.getInstance(), JsonSerializable.toJsonNodeInternal(NullNode.getInstance()));
  }

  @Test
  void toJsonNodeInternal_convertsPojoMissingAndNull() {
    TestPayload payload = new TestPayload();
    payload.largeField = "value";
    JsonNode convertedPojo = JsonSerializable.toJsonNodeInternal(new POJONode(payload));
    assertTrue(convertedPojo.isObject());
    assertEquals("value", convertedPojo.get("largeField").asText());

    assertEquals(
        JsonSerializable.toJsonNode(MissingNode.getInstance()),
        JsonSerializable.toJsonNodeInternal(MissingNode.getInstance()));
    assertEquals(JsonSerializable.toJsonNode(null), JsonSerializable.toJsonNodeInternal(null));
  }
}
