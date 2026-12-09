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

// Auto-generated code. Do not edit.

package com.google.genai.types;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.auto.value.AutoValue;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.genai.JsonSerializable;
import java.util.Optional;

/**
 * Request-level prefix caching controls.
 *
 * <p>This data type is not supported in Gemini platform.
 */
@AutoValue
@JsonDeserialize(builder = RequestCacheControl.Builder.class)
public abstract class RequestCacheControl extends JsonSerializable {
  /**
   * Required. Request-level prefix caching mode. Omitting `cache_control` applies the project or
   * platform default.
   */
  @JsonProperty("mode")
  public abstract Optional<RequestCacheControlMode> mode();

  /** Instantiates a builder for RequestCacheControl. */
  @ExcludeFromGeneratedCoverageReport
  public static Builder builder() {
    return new AutoValue_RequestCacheControl.Builder();
  }

  /** Creates a builder with the same values as this instance. */
  public abstract Builder toBuilder();

  /** Builder for RequestCacheControl. */
  @AutoValue.Builder
  public abstract static class Builder {
    /** For internal usage. Please use `RequestCacheControl.builder()` for instantiation. */
    @JsonCreator
    private static Builder create() {
      return new AutoValue_RequestCacheControl.Builder();
    }

    /**
     * Setter for mode.
     *
     * <p>mode: Required. Request-level prefix caching mode. Omitting `cache_control` applies the
     * project or platform default.
     */
    @JsonProperty("mode")
    public abstract Builder mode(RequestCacheControlMode mode);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder mode(Optional<RequestCacheControlMode> mode);

    /** Clears the value of mode field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearMode() {
      return mode(Optional.empty());
    }

    /**
     * Setter for mode given a known enum.
     *
     * <p>mode: Required. Request-level prefix caching mode. Omitting `cache_control` applies the
     * project or platform default.
     */
    @CanIgnoreReturnValue
    public Builder mode(RequestCacheControlMode.Known knownType) {
      return mode(new RequestCacheControlMode(knownType));
    }

    /**
     * Setter for mode given a string.
     *
     * <p>mode: Required. Request-level prefix caching mode. Omitting `cache_control` applies the
     * project or platform default.
     */
    @CanIgnoreReturnValue
    public Builder mode(String mode) {
      return mode(new RequestCacheControlMode(mode));
    }

    public abstract RequestCacheControl build();
  }

  /** Deserializes a JSON string to a RequestCacheControl object. */
  @ExcludeFromGeneratedCoverageReport
  public static RequestCacheControl fromJson(String jsonString) {
    return JsonSerializable.fromJsonString(jsonString, RequestCacheControl.class);
  }
}
