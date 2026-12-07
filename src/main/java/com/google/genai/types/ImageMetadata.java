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

/** Metadata describing how the model uses an input image. */
@AutoValue
@JsonDeserialize(builder = ImageMetadata.Builder.class)
public abstract class ImageMetadata extends JsonSerializable {
  /** Optional. How the model uses this image. */
  @JsonProperty("referenceType")
  public abstract Optional<ImageReferenceType> referenceType();

  /** Instantiates a builder for ImageMetadata. */
  @ExcludeFromGeneratedCoverageReport
  public static Builder builder() {
    return new AutoValue_ImageMetadata.Builder();
  }

  /** Creates a builder with the same values as this instance. */
  public abstract Builder toBuilder();

  /** Builder for ImageMetadata. */
  @AutoValue.Builder
  public abstract static class Builder {
    /** For internal usage. Please use `ImageMetadata.builder()` for instantiation. */
    @JsonCreator
    private static Builder create() {
      return new AutoValue_ImageMetadata.Builder();
    }

    /**
     * Setter for referenceType.
     *
     * <p>referenceType: Optional. How the model uses this image.
     */
    @JsonProperty("referenceType")
    public abstract Builder referenceType(ImageReferenceType referenceType);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder referenceType(Optional<ImageReferenceType> referenceType);

    /** Clears the value of referenceType field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearReferenceType() {
      return referenceType(Optional.empty());
    }

    /**
     * Setter for referenceType given a known enum.
     *
     * <p>referenceType: Optional. How the model uses this image.
     */
    @CanIgnoreReturnValue
    public Builder referenceType(ImageReferenceType.Known knownType) {
      return referenceType(new ImageReferenceType(knownType));
    }

    /**
     * Setter for referenceType given a string.
     *
     * <p>referenceType: Optional. How the model uses this image.
     */
    @CanIgnoreReturnValue
    public Builder referenceType(String referenceType) {
      return referenceType(new ImageReferenceType(referenceType));
    }

    public abstract ImageMetadata build();
  }

  /** Deserializes a JSON string to a ImageMetadata object. */
  @ExcludeFromGeneratedCoverageReport
  public static ImageMetadata fromJson(String jsonString) {
    return JsonSerializable.fromJsonString(jsonString, ImageMetadata.class);
  }
}
