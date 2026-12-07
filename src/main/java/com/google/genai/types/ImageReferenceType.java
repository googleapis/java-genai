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

/** How the model uses this image. */
public class ImageReferenceType {

  /** Enum representing the known values for ImageReferenceType. */
  public enum Known {
    /** Default value. No masked-editing role is assigned to the image. */
    REFERENCE_TYPE_UNSPECIFIED,

    /**
     * The image to edit; the mask is applied to it. At most one per turn. If no image is marked,
     * the model selects the image to edit.
     */
    BASE_IMAGE,

    /**
     * A mask over the base image. White pixels mark the area to edit. Exactly one per masked edit;
     * must match the base image's size.
     */
    MASK,

    IMAGE_REFERENCE_TYPE_UNSPECIFIED
  }

  private Known imageReferenceTypeEnum;
  private final String value;

  @JsonCreator
  public ImageReferenceType(String value) {
    this.value = value;
    for (Known imageReferenceTypeEnum : Known.values()) {
      if (Ascii.equalsIgnoreCase(imageReferenceTypeEnum.toString(), value)) {
        this.imageReferenceTypeEnum = imageReferenceTypeEnum;
        break;
      }
    }
    if (this.imageReferenceTypeEnum == null) {
      this.imageReferenceTypeEnum = Known.IMAGE_REFERENCE_TYPE_UNSPECIFIED;
    }
  }

  public ImageReferenceType(Known knownValue) {
    this.imageReferenceTypeEnum = knownValue;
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

    if (!(o instanceof ImageReferenceType)) {
      return false;
    }

    ImageReferenceType other = (ImageReferenceType) o;

    if (this.imageReferenceTypeEnum != Known.IMAGE_REFERENCE_TYPE_UNSPECIFIED
        && other.imageReferenceTypeEnum != Known.IMAGE_REFERENCE_TYPE_UNSPECIFIED) {
      return this.imageReferenceTypeEnum == other.imageReferenceTypeEnum;
    } else if (this.imageReferenceTypeEnum == Known.IMAGE_REFERENCE_TYPE_UNSPECIFIED
        && other.imageReferenceTypeEnum == Known.IMAGE_REFERENCE_TYPE_UNSPECIFIED) {
      return this.value.equals(other.value);
    }
    return false;
  }

  @ExcludeFromGeneratedCoverageReport
  @Override
  public int hashCode() {
    if (this.imageReferenceTypeEnum != Known.IMAGE_REFERENCE_TYPE_UNSPECIFIED) {
      return this.imageReferenceTypeEnum.hashCode();
    } else {
      return Objects.hashCode(this.value);
    }
  }

  @ExcludeFromGeneratedCoverageReport
  public Known knownEnum() {
    return this.imageReferenceTypeEnum;
  }
}
