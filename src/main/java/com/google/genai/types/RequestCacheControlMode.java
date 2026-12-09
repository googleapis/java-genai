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
 * Request-level prefix caching mode.
 *
 * <p>Omitting `cache_control` applies the project or platform default. This enum is not supported
 * in Gemini platform.
 */
public class RequestCacheControlMode {

  /** Enum representing the known values for RequestCacheControlMode. */
  public enum Known {
    /**
     * Unspecified caching mode. Set `mode` explicitly when `cache_control` is provided on the
     * request.
     */
    MODE_UNSPECIFIED,

    /** Disables all cache writes for this request while still allowing cached-read lookups. */
    OFF,

    REQUEST_CACHE_CONTROL_MODE_UNSPECIFIED
  }

  private Known requestCacheControlModeEnum;
  private final String value;

  @JsonCreator
  public RequestCacheControlMode(String value) {
    this.value = value;
    for (Known requestCacheControlModeEnum : Known.values()) {
      if (Ascii.equalsIgnoreCase(requestCacheControlModeEnum.toString(), value)) {
        this.requestCacheControlModeEnum = requestCacheControlModeEnum;
        break;
      }
    }
    if (this.requestCacheControlModeEnum == null) {
      this.requestCacheControlModeEnum = Known.REQUEST_CACHE_CONTROL_MODE_UNSPECIFIED;
    }
  }

  public RequestCacheControlMode(Known knownValue) {
    this.requestCacheControlModeEnum = knownValue;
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

    if (!(o instanceof RequestCacheControlMode)) {
      return false;
    }

    RequestCacheControlMode other = (RequestCacheControlMode) o;

    if (this.requestCacheControlModeEnum != Known.REQUEST_CACHE_CONTROL_MODE_UNSPECIFIED
        && other.requestCacheControlModeEnum != Known.REQUEST_CACHE_CONTROL_MODE_UNSPECIFIED) {
      return this.requestCacheControlModeEnum == other.requestCacheControlModeEnum;
    } else if (this.requestCacheControlModeEnum == Known.REQUEST_CACHE_CONTROL_MODE_UNSPECIFIED
        && other.requestCacheControlModeEnum == Known.REQUEST_CACHE_CONTROL_MODE_UNSPECIFIED) {
      return this.value.equals(other.value);
    }
    return false;
  }

  @ExcludeFromGeneratedCoverageReport
  @Override
  public int hashCode() {
    if (this.requestCacheControlModeEnum != Known.REQUEST_CACHE_CONTROL_MODE_UNSPECIFIED) {
      return this.requestCacheControlModeEnum.hashCode();
    } else {
      return Objects.hashCode(this.value);
    }
  }

  @ExcludeFromGeneratedCoverageReport
  public Known knownEnum() {
    return this.requestCacheControlModeEnum;
  }
}
