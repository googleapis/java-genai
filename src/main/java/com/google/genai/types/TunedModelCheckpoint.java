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
 * TunedModelCheckpoint for the Tuned Model of a Tuning Job. This data type is not supported in
 * Gemini API.
 */
@AutoValue
@JsonDeserialize(builder = TunedModelCheckpoint.Builder.class)
public abstract class TunedModelCheckpoint extends JsonSerializable {
  /** The ID of the checkpoint. */
  @JsonProperty("checkpointId")
  public abstract Optional<String> checkpointId();

  /** The epoch of the checkpoint. */
  @JsonProperty("epoch")
  public abstract Optional<Long> epoch();

  /** The step of the checkpoint. */
  @JsonProperty("step")
  public abstract Optional<Long> step();

  /**
   * The Endpoint resource name that the checkpoint is deployed to. Format:
   * `projects/{project}/locations/{location}/endpoints/{endpoint}`.
   */
  @JsonProperty("endpoint")
  public abstract Optional<String> endpoint();

  /** Instantiates a builder for TunedModelCheckpoint. */
  @ExcludeFromGeneratedCoverageReport
  public static Builder builder() {
    return new AutoValue_TunedModelCheckpoint.Builder();
  }

  /** Creates a builder with the same values as this instance. */
  public abstract Builder toBuilder();

  /** Builder for TunedModelCheckpoint. */
  @AutoValue.Builder
  public abstract static class Builder {
    /** For internal usage. Please use `TunedModelCheckpoint.builder()` for instantiation. */
    @JsonCreator
    private static Builder create() {
      return new AutoValue_TunedModelCheckpoint.Builder();
    }

    /**
     * Setter for checkpointId.
     *
     * <p>checkpointId: The ID of the checkpoint.
     */
    @JsonProperty("checkpointId")
    public abstract Builder checkpointId(String checkpointId);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder checkpointId(Optional<String> checkpointId);

    /** Clears the value of checkpointId field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearCheckpointId() {
      return checkpointId(Optional.empty());
    }

    /**
     * Setter for epoch.
     *
     * <p>epoch: The epoch of the checkpoint.
     */
    @JsonProperty("epoch")
    public abstract Builder epoch(Long epoch);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder epoch(Optional<Long> epoch);

    /** Clears the value of epoch field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearEpoch() {
      return epoch(Optional.empty());
    }

    /**
     * Setter for step.
     *
     * <p>step: The step of the checkpoint.
     */
    @JsonProperty("step")
    public abstract Builder step(Long step);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder step(Optional<Long> step);

    /** Clears the value of step field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearStep() {
      return step(Optional.empty());
    }

    /**
     * Setter for endpoint.
     *
     * <p>endpoint: The Endpoint resource name that the checkpoint is deployed to. Format:
     * `projects/{project}/locations/{location}/endpoints/{endpoint}`.
     */
    @JsonProperty("endpoint")
    public abstract Builder endpoint(String endpoint);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder endpoint(Optional<String> endpoint);

    /** Clears the value of endpoint field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearEndpoint() {
      return endpoint(Optional.empty());
    }

    public abstract TunedModelCheckpoint build();
  }

  /** Deserializes a JSON string to a TunedModelCheckpoint object. */
  @ExcludeFromGeneratedCoverageReport
  public static TunedModelCheckpoint fromJson(String jsonString) {
    return JsonSerializable.fromJsonString(jsonString, TunedModelCheckpoint.class);
  }
}
