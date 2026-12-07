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

/** Background transparency mode for generated images. */
public class Background {

  /** Enum representing the known values for Background. */
  public enum Known {
    /** Default value. Treated as `AUTO`. */
    BACKGROUND_UNSPECIFIED,

    /**
     * The model automatically decides whether the background is transparent or opaque based on the
     * prompt. Supported when the output MIME type is `image/png`, `image/jpeg`, or unset (when
     * unset, transparent images are returned as `image/png` and opaque images as `image/jpeg`).
     */
    AUTO,

    /**
     * Generates an image with a transparent background. Supported when the output MIME type is
     * `image/png` or unset (unset returns `image/png`); fails with `INVALID_ARGUMENT` when the
     * output MIME type is `image/jpeg`.
     */
    TRANSPARENT,

    /** Generates an image with an opaque background. */
    OPAQUE
  }

  private Known backgroundEnum;
  private final String value;

  @JsonCreator
  public Background(String value) {
    this.value = value;
    for (Known backgroundEnum : Known.values()) {
      if (Ascii.equalsIgnoreCase(backgroundEnum.toString(), value)) {
        this.backgroundEnum = backgroundEnum;
        break;
      }
    }
    if (this.backgroundEnum == null) {
      this.backgroundEnum = Known.BACKGROUND_UNSPECIFIED;
    }
  }

  public Background(Known knownValue) {
    this.backgroundEnum = knownValue;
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

    if (!(o instanceof Background)) {
      return false;
    }

    Background other = (Background) o;

    if (this.backgroundEnum != Known.BACKGROUND_UNSPECIFIED
        && other.backgroundEnum != Known.BACKGROUND_UNSPECIFIED) {
      return this.backgroundEnum == other.backgroundEnum;
    } else if (this.backgroundEnum == Known.BACKGROUND_UNSPECIFIED
        && other.backgroundEnum == Known.BACKGROUND_UNSPECIFIED) {
      return this.value.equals(other.value);
    }
    return false;
  }

  @ExcludeFromGeneratedCoverageReport
  @Override
  public int hashCode() {
    if (this.backgroundEnum != Known.BACKGROUND_UNSPECIFIED) {
      return this.backgroundEnum.hashCode();
    } else {
      return Objects.hashCode(this.value);
    }
  }

  @ExcludeFromGeneratedCoverageReport
  public Known knownEnum() {
    return this.backgroundEnum;
  }
}
