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

/** Controls text normalization before speech synthesis. */
public class TextNormalization {

  /** Enum representing the known values for TextNormalization. */
  public enum Known {
    /** Unspecified text normalization mode. Defaults to `AUTO`. */
    TEXT_NORMALIZATION_UNSPECIFIED,

    /**
     * Automatically determines whether to apply text normalization based on the model and speech
     * mode.
     */
    AUTO,

    /** Enables text normalization for numbers, currencies, dates, and units. */
    ENABLED,

    /** Disables text normalization for pre-normalized or phonetic inputs. */
    DISABLED
  }

  private Known textNormalizationEnum;
  private final String value;

  @JsonCreator
  public TextNormalization(String value) {
    this.value = value;
    for (Known textNormalizationEnum : Known.values()) {
      if (Ascii.equalsIgnoreCase(textNormalizationEnum.toString(), value)) {
        this.textNormalizationEnum = textNormalizationEnum;
        break;
      }
    }
    if (this.textNormalizationEnum == null) {
      this.textNormalizationEnum = Known.TEXT_NORMALIZATION_UNSPECIFIED;
    }
  }

  public TextNormalization(Known knownValue) {
    this.textNormalizationEnum = knownValue;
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

    if (!(o instanceof TextNormalization)) {
      return false;
    }

    TextNormalization other = (TextNormalization) o;

    if (this.textNormalizationEnum != Known.TEXT_NORMALIZATION_UNSPECIFIED
        && other.textNormalizationEnum != Known.TEXT_NORMALIZATION_UNSPECIFIED) {
      return this.textNormalizationEnum == other.textNormalizationEnum;
    } else if (this.textNormalizationEnum == Known.TEXT_NORMALIZATION_UNSPECIFIED
        && other.textNormalizationEnum == Known.TEXT_NORMALIZATION_UNSPECIFIED) {
      return this.value.equals(other.value);
    }
    return false;
  }

  @ExcludeFromGeneratedCoverageReport
  @Override
  public int hashCode() {
    if (this.textNormalizationEnum != Known.TEXT_NORMALIZATION_UNSPECIFIED) {
      return this.textNormalizationEnum.hashCode();
    } else {
      return Objects.hashCode(this.value);
    }
  }

  @ExcludeFromGeneratedCoverageReport
  public Known knownEnum() {
    return this.textNormalizationEnum;
  }
}
