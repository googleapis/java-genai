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

/** The image generation configuration to be used in GenerateContentConfig. */
@AutoValue
@JsonDeserialize(builder = ImageConfig.Builder.class)
public abstract class ImageConfig extends JsonSerializable {
  /**
   * Aspect ratio of the generated images. Supported values depend on the model and include "1:1",
   * "1:4", "4:1", "1:8", "8:1", "2:3", "3:2", "3:4", "4:3", "4:5", "5:4", "9:16", "16:9", and
   * "21:9". Cannot be specified when `image_size` is set to custom pixel dimensions.
   */
  @JsonProperty("aspectRatio")
  public abstract Optional<String> aspectRatio();

  /**
   * Optional. Specifies the size of generated images. Supported values depend on the model and
   * include `512`, `1K`, `2K`, `4K`, `8K`, or custom pixel dimensions in
   * `&lt;width&gt;x&lt;height&gt;` format (for example, `1024x1024`). Custom pixel dimensions
   * cannot be combined with `aspect_ratio`. If not specified, the model uses its default size.
   */
  @JsonProperty("imageSize")
  public abstract Optional<String> imageSize();

  /**
   * Controls the generation of people. Supported values are: ALLOW_ALL, ALLOW_ADULT, ALLOW_NONE.
   */
  @JsonProperty("personGeneration")
  public abstract Optional<String> personGeneration();

  /**
   * Optional. Controls whether prominent people (celebrities) generation is allowed. If used with
   * personGeneration, personGeneration enum would take precedence. For instance, if ALLOW_NONE is
   * set, all person generation would be blocked. If this field is unspecified, the default behavior
   * is to allow prominent people. This field is not supported in Gemini API.
   */
  @JsonProperty("prominentPeople")
  public abstract Optional<ProminentPeople> prominentPeople();

  /** MIME type of the generated image. This field is not supported in Gemini API. */
  @JsonProperty("outputMimeType")
  public abstract Optional<String> outputMimeType();

  /**
   * Compression quality of the generated image (for ``image/jpeg`` only). This field is not
   * supported in Gemini API.
   */
  @JsonProperty("outputCompressionQuality")
  public abstract Optional<Integer> outputCompressionQuality();

  /**
   * Optional. The image output format for generated images. This field is not supported in Gemini
   * API.
   */
  @JsonProperty("imageOutputOptions")
  public abstract Optional<ImageConfigImageOutputOptions> imageOutputOptions();

  /** Optional. Background transparency mode for generated images. */
  @JsonProperty("background")
  public abstract Optional<Background> background();

  /**
   * Optional. Optional image task. If not set, the model decides what to do from the prompt and
   * input images.
   */
  @JsonProperty("task")
  public abstract Optional<ImageTask> task();

  /** Instantiates a builder for ImageConfig. */
  @ExcludeFromGeneratedCoverageReport
  public static Builder builder() {
    return new AutoValue_ImageConfig.Builder();
  }

  /** Creates a builder with the same values as this instance. */
  public abstract Builder toBuilder();

  /** Builder for ImageConfig. */
  @AutoValue.Builder
  public abstract static class Builder {
    /** For internal usage. Please use `ImageConfig.builder()` for instantiation. */
    @JsonCreator
    private static Builder create() {
      return new AutoValue_ImageConfig.Builder();
    }

    /**
     * Setter for aspectRatio.
     *
     * <p>aspectRatio: Aspect ratio of the generated images. Supported values depend on the model
     * and include "1:1", "1:4", "4:1", "1:8", "8:1", "2:3", "3:2", "3:4", "4:3", "4:5", "5:4",
     * "9:16", "16:9", and "21:9". Cannot be specified when `image_size` is set to custom pixel
     * dimensions.
     */
    @JsonProperty("aspectRatio")
    public abstract Builder aspectRatio(String aspectRatio);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder aspectRatio(Optional<String> aspectRatio);

    /** Clears the value of aspectRatio field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearAspectRatio() {
      return aspectRatio(Optional.empty());
    }

    /**
     * Setter for imageSize.
     *
     * <p>imageSize: Optional. Specifies the size of generated images. Supported values depend on
     * the model and include `512`, `1K`, `2K`, `4K`, `8K`, or custom pixel dimensions in
     * `&lt;width&gt;x&lt;height&gt;` format (for example, `1024x1024`). Custom pixel dimensions
     * cannot be combined with `aspect_ratio`. If not specified, the model uses its default size.
     */
    @JsonProperty("imageSize")
    public abstract Builder imageSize(String imageSize);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder imageSize(Optional<String> imageSize);

    /** Clears the value of imageSize field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearImageSize() {
      return imageSize(Optional.empty());
    }

    /**
     * Setter for personGeneration.
     *
     * <p>personGeneration: Controls the generation of people. Supported values are: ALLOW_ALL,
     * ALLOW_ADULT, ALLOW_NONE.
     */
    @JsonProperty("personGeneration")
    public abstract Builder personGeneration(String personGeneration);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder personGeneration(Optional<String> personGeneration);

    /** Clears the value of personGeneration field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearPersonGeneration() {
      return personGeneration(Optional.empty());
    }

    /**
     * Setter for prominentPeople.
     *
     * <p>prominentPeople: Optional. Controls whether prominent people (celebrities) generation is
     * allowed. If used with personGeneration, personGeneration enum would take precedence. For
     * instance, if ALLOW_NONE is set, all person generation would be blocked. If this field is
     * unspecified, the default behavior is to allow prominent people. This field is not supported
     * in Gemini API.
     */
    @JsonProperty("prominentPeople")
    public abstract Builder prominentPeople(ProminentPeople prominentPeople);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder prominentPeople(Optional<ProminentPeople> prominentPeople);

    /** Clears the value of prominentPeople field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearProminentPeople() {
      return prominentPeople(Optional.empty());
    }

    /**
     * Setter for prominentPeople given a known enum.
     *
     * <p>prominentPeople: Optional. Controls whether prominent people (celebrities) generation is
     * allowed. If used with personGeneration, personGeneration enum would take precedence. For
     * instance, if ALLOW_NONE is set, all person generation would be blocked. If this field is
     * unspecified, the default behavior is to allow prominent people. This field is not supported
     * in Gemini API.
     */
    @CanIgnoreReturnValue
    public Builder prominentPeople(ProminentPeople.Known knownType) {
      return prominentPeople(new ProminentPeople(knownType));
    }

    /**
     * Setter for prominentPeople given a string.
     *
     * <p>prominentPeople: Optional. Controls whether prominent people (celebrities) generation is
     * allowed. If used with personGeneration, personGeneration enum would take precedence. For
     * instance, if ALLOW_NONE is set, all person generation would be blocked. If this field is
     * unspecified, the default behavior is to allow prominent people. This field is not supported
     * in Gemini API.
     */
    @CanIgnoreReturnValue
    public Builder prominentPeople(String prominentPeople) {
      return prominentPeople(new ProminentPeople(prominentPeople));
    }

    /**
     * Setter for outputMimeType.
     *
     * <p>outputMimeType: MIME type of the generated image. This field is not supported in Gemini
     * API.
     */
    @JsonProperty("outputMimeType")
    public abstract Builder outputMimeType(String outputMimeType);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder outputMimeType(Optional<String> outputMimeType);

    /** Clears the value of outputMimeType field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearOutputMimeType() {
      return outputMimeType(Optional.empty());
    }

    /**
     * Setter for outputCompressionQuality.
     *
     * <p>outputCompressionQuality: Compression quality of the generated image (for ``image/jpeg``
     * only). This field is not supported in Gemini API.
     */
    @JsonProperty("outputCompressionQuality")
    public abstract Builder outputCompressionQuality(Integer outputCompressionQuality);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder outputCompressionQuality(Optional<Integer> outputCompressionQuality);

    /** Clears the value of outputCompressionQuality field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearOutputCompressionQuality() {
      return outputCompressionQuality(Optional.empty());
    }

    /**
     * Setter for imageOutputOptions.
     *
     * <p>imageOutputOptions: Optional. The image output format for generated images. This field is
     * not supported in Gemini API.
     */
    @JsonProperty("imageOutputOptions")
    public abstract Builder imageOutputOptions(ImageConfigImageOutputOptions imageOutputOptions);

    /**
     * Setter for imageOutputOptions builder.
     *
     * <p>imageOutputOptions: Optional. The image output format for generated images. This field is
     * not supported in Gemini API.
     */
    @CanIgnoreReturnValue
    public Builder imageOutputOptions(
        ImageConfigImageOutputOptions.Builder imageOutputOptionsBuilder) {
      return imageOutputOptions(imageOutputOptionsBuilder.build());
    }

    @ExcludeFromGeneratedCoverageReport
    abstract Builder imageOutputOptions(Optional<ImageConfigImageOutputOptions> imageOutputOptions);

    /** Clears the value of imageOutputOptions field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearImageOutputOptions() {
      return imageOutputOptions(Optional.empty());
    }

    /**
     * Setter for background.
     *
     * <p>background: Optional. Background transparency mode for generated images.
     */
    @JsonProperty("background")
    public abstract Builder background(Background background);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder background(Optional<Background> background);

    /** Clears the value of background field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearBackground() {
      return background(Optional.empty());
    }

    /**
     * Setter for background given a known enum.
     *
     * <p>background: Optional. Background transparency mode for generated images.
     */
    @CanIgnoreReturnValue
    public Builder background(Background.Known knownType) {
      return background(new Background(knownType));
    }

    /**
     * Setter for background given a string.
     *
     * <p>background: Optional. Background transparency mode for generated images.
     */
    @CanIgnoreReturnValue
    public Builder background(String background) {
      return background(new Background(background));
    }

    /**
     * Setter for task.
     *
     * <p>task: Optional. Optional image task. If not set, the model decides what to do from the
     * prompt and input images.
     */
    @JsonProperty("task")
    public abstract Builder task(ImageTask task);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder task(Optional<ImageTask> task);

    /** Clears the value of task field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearTask() {
      return task(Optional.empty());
    }

    /**
     * Setter for task given a known enum.
     *
     * <p>task: Optional. Optional image task. If not set, the model decides what to do from the
     * prompt and input images.
     */
    @CanIgnoreReturnValue
    public Builder task(ImageTask.Known knownType) {
      return task(new ImageTask(knownType));
    }

    /**
     * Setter for task given a string.
     *
     * <p>task: Optional. Optional image task. If not set, the model decides what to do from the
     * prompt and input images.
     */
    @CanIgnoreReturnValue
    public Builder task(String task) {
      return task(new ImageTask(task));
    }

    public abstract ImageConfig build();
  }

  /** Deserializes a JSON string to a ImageConfig object. */
  @ExcludeFromGeneratedCoverageReport
  public static ImageConfig fromJson(String jsonString) {
    return JsonSerializable.fromJsonString(jsonString, ImageConfig.class);
  }
}
