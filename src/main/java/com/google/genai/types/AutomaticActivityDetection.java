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

/** Configures automatic detection of activity. */
@AutoValue
@JsonDeserialize(builder = AutomaticActivityDetection.Builder.class)
public abstract class AutomaticActivityDetection extends JsonSerializable {
  /**
   * If enabled, detected voice and text input count as activity. If disabled, the client must send
   * activity signals.
   */
  @JsonProperty("disabled")
  public abstract Optional<Boolean> disabled();

  /** Determines how likely speech is to be detected. */
  @JsonProperty("startOfSpeechSensitivity")
  public abstract Optional<StartSensitivity> startOfSpeechSensitivity();

  /** Determines how likely detected speech is ended. */
  @JsonProperty("endOfSpeechSensitivity")
  public abstract Optional<EndSensitivity> endOfSpeechSensitivity();

  /**
   * The duration of audio in milliseconds to include before speech is detected. This look-back
   * ensures the model captures the full onset of speech, including the first syllable, which may
   * start before voice activity detection triggers. A smaller value may cause the beginning of
   * words to be clipped.
   */
  @JsonProperty("prefixPaddingMs")
  public abstract Optional<Integer> prefixPaddingMs();

  /**
   * The required duration of detected non-speech (e.g. silence) before end-of-speech is committed.
   * The larger this value, the longer speech gaps can be without interrupting the user's activity
   * but this will increase the model's latency.
   */
  @JsonProperty("silenceDurationMs")
  public abstract Optional<Integer> silenceDurationMs();

  /** Instantiates a builder for AutomaticActivityDetection. */
  @ExcludeFromGeneratedCoverageReport
  public static Builder builder() {
    return new AutoValue_AutomaticActivityDetection.Builder();
  }

  /** Creates a builder with the same values as this instance. */
  public abstract Builder toBuilder();

  /** Builder for AutomaticActivityDetection. */
  @AutoValue.Builder
  public abstract static class Builder {
    /** For internal usage. Please use `AutomaticActivityDetection.builder()` for instantiation. */
    @JsonCreator
    private static Builder create() {
      return new AutoValue_AutomaticActivityDetection.Builder();
    }

    /**
     * Setter for disabled.
     *
     * <p>disabled: If enabled, detected voice and text input count as activity. If disabled, the
     * client must send activity signals.
     */
    @JsonProperty("disabled")
    public abstract Builder disabled(boolean disabled);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder disabled(Optional<Boolean> disabled);

    /** Clears the value of disabled field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearDisabled() {
      return disabled(Optional.empty());
    }

    /**
     * Setter for startOfSpeechSensitivity.
     *
     * <p>startOfSpeechSensitivity: Determines how likely speech is to be detected.
     */
    @JsonProperty("startOfSpeechSensitivity")
    public abstract Builder startOfSpeechSensitivity(StartSensitivity startOfSpeechSensitivity);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder startOfSpeechSensitivity(Optional<StartSensitivity> startOfSpeechSensitivity);

    /** Clears the value of startOfSpeechSensitivity field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearStartOfSpeechSensitivity() {
      return startOfSpeechSensitivity(Optional.empty());
    }

    /**
     * Setter for startOfSpeechSensitivity given a known enum.
     *
     * <p>startOfSpeechSensitivity: Determines how likely speech is to be detected.
     */
    @CanIgnoreReturnValue
    public Builder startOfSpeechSensitivity(StartSensitivity.Known knownType) {
      return startOfSpeechSensitivity(new StartSensitivity(knownType));
    }

    /**
     * Setter for startOfSpeechSensitivity given a string.
     *
     * <p>startOfSpeechSensitivity: Determines how likely speech is to be detected.
     */
    @CanIgnoreReturnValue
    public Builder startOfSpeechSensitivity(String startOfSpeechSensitivity) {
      return startOfSpeechSensitivity(new StartSensitivity(startOfSpeechSensitivity));
    }

    /**
     * Setter for endOfSpeechSensitivity.
     *
     * <p>endOfSpeechSensitivity: Determines how likely detected speech is ended.
     */
    @JsonProperty("endOfSpeechSensitivity")
    public abstract Builder endOfSpeechSensitivity(EndSensitivity endOfSpeechSensitivity);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder endOfSpeechSensitivity(Optional<EndSensitivity> endOfSpeechSensitivity);

    /** Clears the value of endOfSpeechSensitivity field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearEndOfSpeechSensitivity() {
      return endOfSpeechSensitivity(Optional.empty());
    }

    /**
     * Setter for endOfSpeechSensitivity given a known enum.
     *
     * <p>endOfSpeechSensitivity: Determines how likely detected speech is ended.
     */
    @CanIgnoreReturnValue
    public Builder endOfSpeechSensitivity(EndSensitivity.Known knownType) {
      return endOfSpeechSensitivity(new EndSensitivity(knownType));
    }

    /**
     * Setter for endOfSpeechSensitivity given a string.
     *
     * <p>endOfSpeechSensitivity: Determines how likely detected speech is ended.
     */
    @CanIgnoreReturnValue
    public Builder endOfSpeechSensitivity(String endOfSpeechSensitivity) {
      return endOfSpeechSensitivity(new EndSensitivity(endOfSpeechSensitivity));
    }

    /**
     * Setter for prefixPaddingMs.
     *
     * <p>prefixPaddingMs: The duration of audio in milliseconds to include before speech is
     * detected. This look-back ensures the model captures the full onset of speech, including the
     * first syllable, which may start before voice activity detection triggers. A smaller value may
     * cause the beginning of words to be clipped.
     */
    @JsonProperty("prefixPaddingMs")
    public abstract Builder prefixPaddingMs(Integer prefixPaddingMs);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder prefixPaddingMs(Optional<Integer> prefixPaddingMs);

    /** Clears the value of prefixPaddingMs field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearPrefixPaddingMs() {
      return prefixPaddingMs(Optional.empty());
    }

    /**
     * Setter for silenceDurationMs.
     *
     * <p>silenceDurationMs: The required duration of detected non-speech (e.g. silence) before
     * end-of-speech is committed. The larger this value, the longer speech gaps can be without
     * interrupting the user's activity but this will increase the model's latency.
     */
    @JsonProperty("silenceDurationMs")
    public abstract Builder silenceDurationMs(Integer silenceDurationMs);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder silenceDurationMs(Optional<Integer> silenceDurationMs);

    /** Clears the value of silenceDurationMs field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearSilenceDurationMs() {
      return silenceDurationMs(Optional.empty());
    }

    public abstract AutomaticActivityDetection build();
  }

  /** Deserializes a JSON string to a AutomaticActivityDetection object. */
  @ExcludeFromGeneratedCoverageReport
  public static AutomaticActivityDetection fromJson(String jsonString) {
    return JsonSerializable.fromJsonString(jsonString, AutomaticActivityDetection.class);
  }
}
