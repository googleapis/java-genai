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
 * Optional image task.
 *
 * <p>If not set, the model decides what to do from the prompt and input images.
 */
public class ImageTask {

  /** Enum representing the known values for ImageTask. */
  public enum Known {
    /** The model decides what to do from the prompt and input images. */
    TASK_UNSPECIFIED,

    /**
     * Upscales the input images to `image_size` without changing their content. Returns one image
     * per input image, in input order.
     */
    UPSCALE,

    /** Generates an image as separate SVG layers. */
    SVG_LAYERING,

    IMAGE_TASK_UNSPECIFIED
  }

  private Known imageTaskEnum;
  private final String value;

  @JsonCreator
  public ImageTask(String value) {
    this.value = value;
    for (Known imageTaskEnum : Known.values()) {
      if (Ascii.equalsIgnoreCase(imageTaskEnum.toString(), value)) {
        this.imageTaskEnum = imageTaskEnum;
        break;
      }
    }
    if (this.imageTaskEnum == null) {
      this.imageTaskEnum = Known.IMAGE_TASK_UNSPECIFIED;
    }
  }

  public ImageTask(Known knownValue) {
    this.imageTaskEnum = knownValue;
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

    if (!(o instanceof ImageTask)) {
      return false;
    }

    ImageTask other = (ImageTask) o;

    if (this.imageTaskEnum != Known.IMAGE_TASK_UNSPECIFIED
        && other.imageTaskEnum != Known.IMAGE_TASK_UNSPECIFIED) {
      return this.imageTaskEnum == other.imageTaskEnum;
    } else if (this.imageTaskEnum == Known.IMAGE_TASK_UNSPECIFIED
        && other.imageTaskEnum == Known.IMAGE_TASK_UNSPECIFIED) {
      return this.value.equals(other.value);
    }
    return false;
  }

  @ExcludeFromGeneratedCoverageReport
  @Override
  public int hashCode() {
    if (this.imageTaskEnum != Known.IMAGE_TASK_UNSPECIFIED) {
      return this.imageTaskEnum.hashCode();
    } else {
      return Objects.hashCode(this.value);
    }
  }

  @ExcludeFromGeneratedCoverageReport
  public Known knownEnum() {
    return this.imageTaskEnum;
  }
}
