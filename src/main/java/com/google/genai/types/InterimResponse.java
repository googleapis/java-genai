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
import com.fasterxml.jackson.annotation.JsonValue;
import com.google.common.base.Ascii;
import java.util.Objects;

/**
 * Specifies whether the model gives an interim response before calling this function. This is a
 * hint to the model, so the behavior is best effort. This field is currently only supported by the
 * BidiGenerateContent method. This enum is not supported in Gemini API.
 */
public class InterimResponse {

  /** Enum representing the known values for InterimResponse. */
  public enum Known {
    /** Defaults to `AUTO`. */
    INTERIM_RESPONSE_UNSPECIFIED,

    /** Uses the model's default behavior. */
    AUTO,

    /** The model gives an interim response before calling the function. */
    ENABLED,

    /** The model calls the function without an interim response. */
    DISABLED
  }

  private Known interimResponseEnum;
  private final String value;

  @JsonCreator
  public InterimResponse(String value) {
    this.value = value;
    for (Known interimResponseEnum : Known.values()) {
      if (Ascii.equalsIgnoreCase(interimResponseEnum.toString(), value)) {
        this.interimResponseEnum = interimResponseEnum;
        break;
      }
    }
    if (this.interimResponseEnum == null) {
      this.interimResponseEnum = Known.INTERIM_RESPONSE_UNSPECIFIED;
    }
  }

  public InterimResponse(Known knownValue) {
    this.interimResponseEnum = knownValue;
    this.value = knownValue.toString();
  }

  @ExcludeFromGeneratedCoverageReport
  @Override
  @JsonValue
  public String toString() {
    return this.value;
  }

  @ExcludeFromGeneratedCoverageReport
  @SuppressWarnings("PatternMatchingInstanceof")
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null) {
      return false;
    }

    if (!(o instanceof InterimResponse)) {
      return false;
    }

    InterimResponse other = (InterimResponse) o;

    if (this.interimResponseEnum != Known.INTERIM_RESPONSE_UNSPECIFIED
        && other.interimResponseEnum != Known.INTERIM_RESPONSE_UNSPECIFIED) {
      return this.interimResponseEnum == other.interimResponseEnum;
    } else if (this.interimResponseEnum == Known.INTERIM_RESPONSE_UNSPECIFIED
        && other.interimResponseEnum == Known.INTERIM_RESPONSE_UNSPECIFIED) {
      return this.value.equals(other.value);
    }
    return false;
  }

  @ExcludeFromGeneratedCoverageReport
  @Override
  public int hashCode() {
    if (this.interimResponseEnum != Known.INTERIM_RESPONSE_UNSPECIFIED) {
      return this.interimResponseEnum.hashCode();
    } else {
      return Objects.hashCode(this.value);
    }
  }

  @ExcludeFromGeneratedCoverageReport
  public Known knownEnum() {
    return this.interimResponseEnum;
  }
}
