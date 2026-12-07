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

package com.google.genai.gaos.testmodels;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.util.Optional;

/**
 * Fixture in a separate package from {@code GaosV0CompatShimsTest} mirroring the exact code emitted
 * by the SDK generator's compatibility shim post-processor when an existing v0 POJO gains a new
 * field: a package-private {@code @JsonCreator} all-args constructor plus a {@code @Deprecated
 * public} v0 constructor delegating through {@link #builder()}.
 */
public class SimulatedShiftedModel {
  @JsonProperty("id")
  private String id;

  @JsonProperty("label")
  private String label;

  @JsonProperty("mode")
  private String mode;

  private String derivedSummary;

  @JsonCreator
  SimulatedShiftedModel(
      @JsonProperty("id") @Nonnull String id,
      @JsonProperty("label") @Nullable String label,
      @JsonProperty("mode") @Nullable String mode) {
    this.id =
        Optional.ofNullable(id)
            .orElseThrow(() -> new IllegalArgumentException("id cannot be null"));
    this.label = label;
    this.mode = Optional.ofNullable(mode).orElse("hosted_default");
    populateDerivedSummary();
  }

  /**
   * @deprecated Prefer {@link #builder()} so new optional schema fields do not shift positional
   *     constructor arguments.
   */
  @Deprecated
  public SimulatedShiftedModel(
      @jakarta.annotation.Nonnull String id, @jakarta.annotation.Nullable String label) {
    SimulatedShiftedModel _built = SimulatedShiftedModel.builder().id(id).label(label).build();
    this.id = _built.id;
    this.label = _built.label;
    this.mode = _built.mode;
    this.derivedSummary = _built.derivedSummary;
  }

  private void populateDerivedSummary() {
    this.derivedSummary = this.id + ":" + (this.label == null ? "" : this.label) + ":" + this.mode;
  }

  public String id() {
    return this.id;
  }

  public Optional<String> label() {
    return Optional.ofNullable(this.label);
  }

  public String mode() {
    return this.mode;
  }

  public String derivedSummary() {
    return this.derivedSummary;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private String id;
    private String label;
    private String mode;

    private Builder() {}

    public Builder id(@Nonnull String id) {
      this.id = id;
      return this;
    }

    public Builder label(@Nullable String label) {
      this.label = label;
      return this;
    }

    public Builder mode(@Nullable String mode) {
      this.mode = mode;
      return this;
    }

    public SimulatedShiftedModel build() {
      return new SimulatedShiftedModel(id, label, mode);
    }
  }
}
