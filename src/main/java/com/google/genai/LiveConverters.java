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

package com.google.genai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.common.collect.ImmutableSet;

/** Internal SDK converter functions. */
final class LiveConverters {
  private final ApiClient apiClient;

  public LiveConverters(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  @ExcludeFromGeneratedCoverageReport
  void toolTypeVertexEnumValidate(Object enumValue) {
    ImmutableSet<String> invalidEnumValues = ImmutableSet.of("FILE_SEARCH");
    if (invalidEnumValues.contains(enumValue.toString().replace("\"", ""))) {
      throw new IllegalArgumentException(
          String.format(
              "%s enum value is only supported in Gemini Developer API mode, not in Gemini"
                  + " Enterprise Agent Platform mode.",
              enumValue));
    }
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode authConfigToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"apiKey"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"apiKey"},
          Common.getValueByPath(fromObject, new String[] {"apiKey"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"apiKeyConfig"}))) {
      throw new IllegalArgumentException(
          "apiKeyConfig parameter is only supported in Gemini Enterprise Agent Platform mode, not"
              + " in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"authType"}))) {
      throw new IllegalArgumentException(
          "authType parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(
        Common.getValueByPath(fromObject, new String[] {"googleServiceAccountConfig"}))) {
      throw new IllegalArgumentException(
          "googleServiceAccountConfig parameter is only supported in Gemini Enterprise Agent"
              + " Platform mode, not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"httpBasicAuthConfig"}))) {
      throw new IllegalArgumentException(
          "httpBasicAuthConfig parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"oauthConfig"}))) {
      throw new IllegalArgumentException(
          "oauthConfig parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"oidcConfig"}))) {
      throw new IllegalArgumentException(
          "oidcConfig parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode contentToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"parts"}) != null) {
      ArrayNode keyArray = (ArrayNode) Common.getValueByPath(fromObject, new String[] {"parts"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(partToMldev(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"parts"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"role"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"role"},
          Common.getValueByPath(fromObject, new String[] {"role"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode contentToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"parts"}) != null) {
      ArrayNode keyArray = (ArrayNode) Common.getValueByPath(fromObject, new String[] {"parts"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(partToVertex(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"parts"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"role"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"role"},
          Common.getValueByPath(fromObject, new String[] {"role"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode functionCallToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"id"}) != null) {
      Common.setValueByPathInternal(
          toObject, new String[] {"id"}, Common.getValueByPath(fromObject, new String[] {"id"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"args"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"args"},
          Common.getValueByPath(fromObject, new String[] {"args"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"partialArgs"}))) {
      throw new IllegalArgumentException(
          "partialArgs parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"willContinue"}))) {
      throw new IllegalArgumentException(
          "willContinue parameter is only supported in Gemini Enterprise Agent Platform mode, not"
              + " in Gemini Developer API mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode generationConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"modelSelectionConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"modelConfig"},
          Common.getValueByPath(fromObject, new String[] {"modelSelectionConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseJsonSchema"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseJsonSchema"},
          Transformers.tJsonSchema(
              Common.getValueByPath(fromObject, new String[] {"responseJsonSchema"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audioTimestamp"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audioTimestamp"},
          Common.getValueByPath(fromObject, new String[] {"audioTimestamp"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"candidateCount"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"candidateCount"},
          Common.getValueByPath(fromObject, new String[] {"candidateCount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"enableAffectiveDialog"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"enableAffectiveDialog"},
          Common.getValueByPath(fromObject, new String[] {"enableAffectiveDialog"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"frequencyPenalty"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"frequencyPenalty"},
          Common.getValueByPath(fromObject, new String[] {"frequencyPenalty"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"logprobs"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"logprobs"},
          Common.getValueByPath(fromObject, new String[] {"logprobs"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"maxOutputTokens"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"maxOutputTokens"},
          Common.getValueByPath(fromObject, new String[] {"maxOutputTokens"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"mediaResolution"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mediaResolution"},
          Common.getValueByPath(fromObject, new String[] {"mediaResolution"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"presencePenalty"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"presencePenalty"},
          Common.getValueByPath(fromObject, new String[] {"presencePenalty"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseLogprobs"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseLogprobs"},
          Common.getValueByPath(fromObject, new String[] {"responseLogprobs"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseMimeType"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseMimeType"},
          Common.getValueByPath(fromObject, new String[] {"responseMimeType"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseModalities"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseModalities"},
          Common.getValueByPath(fromObject, new String[] {"responseModalities"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseSchema"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseSchema"},
          Common.getValueByPath(fromObject, new String[] {"responseSchema"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"routingConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"routingConfig"},
          Common.getValueByPath(fromObject, new String[] {"routingConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"seed"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"seed"},
          Common.getValueByPath(fromObject, new String[] {"seed"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"speechConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"speechConfig"},
          speechConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"speechConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"stopSequences"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"stopSequences"},
          Common.getValueByPath(fromObject, new String[] {"stopSequences"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"temperature"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"temperature"},
          Common.getValueByPath(fromObject, new String[] {"temperature"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"thinkingConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"thinkingConfig"},
          Common.getValueByPath(fromObject, new String[] {"thinkingConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"topK"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"topK"},
          Common.getValueByPath(fromObject, new String[] {"topK"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"topP"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"topP"},
          Common.getValueByPath(fromObject, new String[] {"topP"}));
    }

    if (!Common.isZero(
        Common.getValueByPath(fromObject, new String[] {"enableEnhancedCivicAnswers"}))) {
      throw new IllegalArgumentException(
          "enableEnhancedCivicAnswers parameter is only supported in Gemini Developer API mode, not"
              + " in Gemini Enterprise Agent Platform mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseFormat"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseFormat"},
          Common.getValueByPath(fromObject, new String[] {"responseFormat"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"translationConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"translationConfig"},
          Common.getValueByPath(fromObject, new String[] {"translationConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audioTranscriptionConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audioTranscriptionConfig"},
          Common.getValueByPath(fromObject, new String[] {"audioTranscriptionConfig"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode googleMapsToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"authConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"authConfig"},
          authConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"authConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"enableWidget"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"enableWidget"},
          Common.getValueByPath(fromObject, new String[] {"enableWidget"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"groundingTypes"}))) {
      throw new IllegalArgumentException(
          "groundingTypes parameter is only supported in Gemini Enterprise Agent Platform mode, not"
              + " in Gemini Developer API mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode googleSearchToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"searchTypes"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"searchTypes"},
          Common.getValueByPath(fromObject, new String[] {"searchTypes"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"blockingConfidence"}))) {
      throw new IllegalArgumentException(
          "blockingConfidence parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"excludeDomains"}))) {
      throw new IllegalArgumentException(
          "excludeDomains parameter is only supported in Gemini Enterprise Agent Platform mode, not"
              + " in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"timeRangeFilter"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"timeRangeFilter"},
          Common.getValueByPath(fromObject, new String[] {"timeRangeFilter"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveClientContentToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"turns"}) != null) {
      ArrayNode keyArray = (ArrayNode) Common.getValueByPath(fromObject, new String[] {"turns"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(contentToMldev(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"turns"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"turnComplete"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"turnComplete"},
          Common.getValueByPath(fromObject, new String[] {"turnComplete"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveClientContentToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"turns"}) != null) {
      ArrayNode keyArray = (ArrayNode) Common.getValueByPath(fromObject, new String[] {"turns"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(contentToVertex(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"turns"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"turnComplete"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"turnComplete"},
          Common.getValueByPath(fromObject, new String[] {"turnComplete"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveClientContextUpdateToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"systemInstruction"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"systemInstruction"},
          contentToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tContent(
                      Common.getValueByPath(fromObject, new String[] {"systemInstruction"}))),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tools"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tools"},
          liveClientContextUpdateToolsToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"tools"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveClientContextUpdateToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"systemInstruction"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"systemInstruction"},
          contentToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tContent(
                      Common.getValueByPath(fromObject, new String[] {"systemInstruction"}))),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tools"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tools"},
          liveClientContextUpdateToolsToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"tools"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveClientContextUpdateToolsToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"tools"}) != null) {
      ArrayNode keyArray =
          (ArrayNode)
              Transformers.tTools(Common.getValueByPath(fromObject, new String[] {"tools"}));
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(
            toolToMldev(JsonSerializable.toJsonNodeInternal(Transformers.tTool(item)), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"tools"}, result);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveClientContextUpdateToolsToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"tools"}) != null) {
      ArrayNode keyArray =
          (ArrayNode)
              Transformers.tTools(Common.getValueByPath(fromObject, new String[] {"tools"}));
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(
            toolToVertex(JsonSerializable.toJsonNodeInternal(Transformers.tTool(item)), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"tools"}, result);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveClientMessageToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"setup"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"setup"},
          liveClientSetupToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"setup"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"clientContent"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"clientContent"},
          liveClientContentToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"clientContent"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"realtimeInput"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"realtimeInput"},
          Common.getValueByPath(fromObject, new String[] {"realtimeInput"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"realtimeInputParameters"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"realtime_input"},
          liveSendRealtimeInputParametersToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"realtimeInputParameters"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolResponse"},
          Common.getValueByPath(fromObject, new String[] {"toolResponse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"contextUpdate"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"contextUpdate"},
          liveClientContextUpdateToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"contextUpdate"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveClientMessageToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"setup"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"setup"},
          liveClientSetupToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"setup"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"clientContent"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"clientContent"},
          liveClientContentToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"clientContent"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"realtimeInput"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"realtimeInput"},
          liveClientRealtimeInputToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"realtimeInput"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"realtimeInputParameters"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"realtime_input"},
          liveSendRealtimeInputParametersToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"realtimeInputParameters"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolResponse"},
          Common.getValueByPath(fromObject, new String[] {"toolResponse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"contextUpdate"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"contextUpdate"},
          liveClientContextUpdateToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"contextUpdate"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveClientRealtimeInputToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"mediaChunks"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mediaChunks"},
          Common.getValueByPath(fromObject, new String[] {"mediaChunks"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audio"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audio"},
          Common.getValueByPath(fromObject, new String[] {"audio"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"audioStreamEnd"}))) {
      throw new IllegalArgumentException(
          "audioStreamEnd parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"video"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"video"},
          Common.getValueByPath(fromObject, new String[] {"video"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"text"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"text"},
          Common.getValueByPath(fromObject, new String[] {"text"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"activityStart"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"activityStart"},
          Common.getValueByPath(fromObject, new String[] {"activityStart"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"activityEnd"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"activityEnd"},
          Common.getValueByPath(fromObject, new String[] {"activityEnd"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveClientSetupToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"model"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"model"},
          Common.getValueByPath(fromObject, new String[] {"model"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"generationConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"generationConfig"},
          Common.getValueByPath(fromObject, new String[] {"generationConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"systemInstruction"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"systemInstruction"},
          contentToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tContent(
                      Common.getValueByPath(fromObject, new String[] {"systemInstruction"}))),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tools"}) != null) {
      ArrayNode keyArray =
          (ArrayNode)
              Transformers.tTools(Common.getValueByPath(fromObject, new String[] {"tools"}));
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(
            toolToMldev(JsonSerializable.toJsonNodeInternal(Transformers.tTool(item)), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"tools"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"realtimeInputConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"realtimeInputConfig"},
          Common.getValueByPath(fromObject, new String[] {"realtimeInputConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"sessionResumption"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"sessionResumption"},
          sessionResumptionConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"sessionResumption"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"contextWindowCompression"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"contextWindowCompression"},
          Common.getValueByPath(fromObject, new String[] {"contextWindowCompression"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inputAudioTranscription"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"inputAudioTranscription"},
          Common.getValueByPath(fromObject, new String[] {"inputAudioTranscription"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"outputAudioTranscription"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"outputAudioTranscription"},
          Common.getValueByPath(fromObject, new String[] {"outputAudioTranscription"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"proactivity"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"proactivity"},
          Common.getValueByPath(fromObject, new String[] {"proactivity"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"explicitVadSignal"}))) {
      throw new IllegalArgumentException(
          "explicitVadSignal parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"avatarConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"avatarConfig"},
          Common.getValueByPath(fromObject, new String[] {"avatarConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"safetySettings"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"safetySettings"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(safetySettingToMldev(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"safetySettings"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"historyConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"historyConfig"},
          Common.getValueByPath(fromObject, new String[] {"historyConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"labels"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"labels"},
          Common.getValueByPath(fromObject, new String[] {"labels"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveClientSetupToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"model"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"model"},
          Common.getValueByPath(fromObject, new String[] {"model"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"generationConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"generationConfig"},
          generationConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"generationConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"systemInstruction"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"systemInstruction"},
          contentToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tContent(
                      Common.getValueByPath(fromObject, new String[] {"systemInstruction"}))),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tools"}) != null) {
      ArrayNode keyArray =
          (ArrayNode)
              Transformers.tTools(Common.getValueByPath(fromObject, new String[] {"tools"}));
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(
            toolToVertex(JsonSerializable.toJsonNodeInternal(Transformers.tTool(item)), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"tools"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"realtimeInputConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"realtimeInputConfig"},
          Common.getValueByPath(fromObject, new String[] {"realtimeInputConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"sessionResumption"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"sessionResumption"},
          Common.getValueByPath(fromObject, new String[] {"sessionResumption"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"contextWindowCompression"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"contextWindowCompression"},
          Common.getValueByPath(fromObject, new String[] {"contextWindowCompression"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inputAudioTranscription"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"inputAudioTranscription"},
          Common.getValueByPath(fromObject, new String[] {"inputAudioTranscription"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"outputAudioTranscription"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"outputAudioTranscription"},
          Common.getValueByPath(fromObject, new String[] {"outputAudioTranscription"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"proactivity"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"proactivity"},
          Common.getValueByPath(fromObject, new String[] {"proactivity"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"explicitVadSignal"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"explicitVadSignal"},
          Common.getValueByPath(fromObject, new String[] {"explicitVadSignal"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"avatarConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"avatarConfig"},
          Common.getValueByPath(fromObject, new String[] {"avatarConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"safetySettings"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"safetySettings"},
          Common.getValueByPath(fromObject, new String[] {"safetySettings"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"historyConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"historyConfig"},
          Common.getValueByPath(fromObject, new String[] {"historyConfig"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"labels"}))) {
      throw new IllegalArgumentException(
          "labels parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveConnectConfigToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"responseModalities"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "responseModalities"},
          Common.getValueByPath(fromObject, new String[] {"responseModalities"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"temperature"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "temperature"},
          Common.getValueByPath(fromObject, new String[] {"temperature"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"topP"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "topP"},
          Common.getValueByPath(fromObject, new String[] {"topP"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"topK"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "topK"},
          Common.getValueByPath(fromObject, new String[] {"topK"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"maxOutputTokens"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "maxOutputTokens"},
          Common.getValueByPath(fromObject, new String[] {"maxOutputTokens"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"mediaResolution"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "mediaResolution"},
          Common.getValueByPath(fromObject, new String[] {"mediaResolution"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"seed"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "seed"},
          Common.getValueByPath(fromObject, new String[] {"seed"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"speechConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "speechConfig"},
          Transformers.tLiveSpeechConfig(
              Common.getValueByPath(fromObject, new String[] {"speechConfig"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"thinkingConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "thinkingConfig"},
          Common.getValueByPath(fromObject, new String[] {"thinkingConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"enableAffectiveDialog"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "enableAffectiveDialog"},
          Common.getValueByPath(fromObject, new String[] {"enableAffectiveDialog"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"systemInstruction"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "systemInstruction"},
          contentToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tContent(
                      Common.getValueByPath(fromObject, new String[] {"systemInstruction"}))),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tools"}) != null) {
      ArrayNode keyArray =
          (ArrayNode)
              Transformers.tTools(Common.getValueByPath(fromObject, new String[] {"tools"}));
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(
            toolToMldev(JsonSerializable.toJsonNodeInternal(Transformers.tTool(item)), toObject));
      }
      Common.setValueByPathInternal(parentObject, new String[] {"setup", "tools"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"sessionResumption"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "sessionResumption"},
          sessionResumptionConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"sessionResumption"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inputAudioTranscription"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "inputAudioTranscription"},
          Common.getValueByPath(fromObject, new String[] {"inputAudioTranscription"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"outputAudioTranscription"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "outputAudioTranscription"},
          Common.getValueByPath(fromObject, new String[] {"outputAudioTranscription"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"realtimeInputConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "realtimeInputConfig"},
          Common.getValueByPath(fromObject, new String[] {"realtimeInputConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"contextWindowCompression"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "contextWindowCompression"},
          Common.getValueByPath(fromObject, new String[] {"contextWindowCompression"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"proactivity"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "proactivity"},
          Common.getValueByPath(fromObject, new String[] {"proactivity"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"explicitVadSignal"}))) {
      throw new IllegalArgumentException(
          "explicitVadSignal parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"avatarConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "avatarConfig"},
          Common.getValueByPath(fromObject, new String[] {"avatarConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"safetySettings"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"safetySettings"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(safetySettingToMldev(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(parentObject, new String[] {"setup", "safetySettings"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"translationConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "translationConfig"},
          Common.getValueByPath(fromObject, new String[] {"translationConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"labels"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "labels"},
          Common.getValueByPath(fromObject, new String[] {"labels"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveConnectConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"responseModalities"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "responseModalities"},
          Common.getValueByPath(fromObject, new String[] {"responseModalities"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"temperature"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "temperature"},
          Common.getValueByPath(fromObject, new String[] {"temperature"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"topP"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "topP"},
          Common.getValueByPath(fromObject, new String[] {"topP"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"topK"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "topK"},
          Common.getValueByPath(fromObject, new String[] {"topK"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"maxOutputTokens"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "maxOutputTokens"},
          Common.getValueByPath(fromObject, new String[] {"maxOutputTokens"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"mediaResolution"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "mediaResolution"},
          Common.getValueByPath(fromObject, new String[] {"mediaResolution"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"seed"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "seed"},
          Common.getValueByPath(fromObject, new String[] {"seed"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"speechConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "speechConfig"},
          speechConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tLiveSpeechConfig(
                      Common.getValueByPath(fromObject, new String[] {"speechConfig"}))),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"thinkingConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "thinkingConfig"},
          Common.getValueByPath(fromObject, new String[] {"thinkingConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"enableAffectiveDialog"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "enableAffectiveDialog"},
          Common.getValueByPath(fromObject, new String[] {"enableAffectiveDialog"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"systemInstruction"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "systemInstruction"},
          contentToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tContent(
                      Common.getValueByPath(fromObject, new String[] {"systemInstruction"}))),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tools"}) != null) {
      ArrayNode keyArray =
          (ArrayNode)
              Transformers.tTools(Common.getValueByPath(fromObject, new String[] {"tools"}));
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(
            toolToVertex(JsonSerializable.toJsonNodeInternal(Transformers.tTool(item)), toObject));
      }
      Common.setValueByPathInternal(parentObject, new String[] {"setup", "tools"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"sessionResumption"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "sessionResumption"},
          Common.getValueByPath(fromObject, new String[] {"sessionResumption"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inputAudioTranscription"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "inputAudioTranscription"},
          Common.getValueByPath(fromObject, new String[] {"inputAudioTranscription"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"outputAudioTranscription"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "outputAudioTranscription"},
          Common.getValueByPath(fromObject, new String[] {"outputAudioTranscription"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"realtimeInputConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "realtimeInputConfig"},
          Common.getValueByPath(fromObject, new String[] {"realtimeInputConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"contextWindowCompression"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "contextWindowCompression"},
          Common.getValueByPath(fromObject, new String[] {"contextWindowCompression"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"proactivity"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "proactivity"},
          Common.getValueByPath(fromObject, new String[] {"proactivity"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"explicitVadSignal"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "explicitVadSignal"},
          Common.getValueByPath(fromObject, new String[] {"explicitVadSignal"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"avatarConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "avatarConfig"},
          Common.getValueByPath(fromObject, new String[] {"avatarConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"safetySettings"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "safetySettings"},
          Common.getValueByPath(fromObject, new String[] {"safetySettings"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"translationConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "generationConfig", "translationConfig"},
          Common.getValueByPath(fromObject, new String[] {"translationConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"labels"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"setup", "labels"},
          Common.getValueByPath(fromObject, new String[] {"labels"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveConnectParametersToMldev(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"model"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"setup", "model"},
          Transformers.tModel(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"model"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"config"},
          liveConnectConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveConnectParametersToVertex(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"model"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"setup", "model"},
          Transformers.tModel(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"model"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"config"},
          liveConnectConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveSendRealtimeInputParametersToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"media"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mediaChunks"},
          Transformers.tBlobs(Common.getValueByPath(fromObject, new String[] {"media"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audio"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audio"},
          Transformers.tAudioBlob(Common.getValueByPath(fromObject, new String[] {"audio"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audioStreamEnd"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audioStreamEnd"},
          Common.getValueByPath(fromObject, new String[] {"audioStreamEnd"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"video"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"video"},
          Transformers.tImageBlob(Common.getValueByPath(fromObject, new String[] {"video"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"text"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"text"},
          Common.getValueByPath(fromObject, new String[] {"text"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"activityStart"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"activityStart"},
          Common.getValueByPath(fromObject, new String[] {"activityStart"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"activityEnd"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"activityEnd"},
          Common.getValueByPath(fromObject, new String[] {"activityEnd"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveSendRealtimeInputParametersToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"media"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mediaChunks"},
          Transformers.tBlobs(Common.getValueByPath(fromObject, new String[] {"media"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audio"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audio"},
          Transformers.tAudioBlob(Common.getValueByPath(fromObject, new String[] {"audio"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audioStreamEnd"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audioStreamEnd"},
          Common.getValueByPath(fromObject, new String[] {"audioStreamEnd"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"video"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"video"},
          Transformers.tImageBlob(Common.getValueByPath(fromObject, new String[] {"video"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"text"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"text"},
          Common.getValueByPath(fromObject, new String[] {"text"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"activityStart"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"activityStart"},
          Common.getValueByPath(fromObject, new String[] {"activityStart"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"activityEnd"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"activityEnd"},
          Common.getValueByPath(fromObject, new String[] {"activityEnd"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveServerMessageFromMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"setupComplete"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"setupComplete"},
          Common.getValueByPath(fromObject, new String[] {"setupComplete"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"serverContent"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"serverContent"},
          Common.getValueByPath(fromObject, new String[] {"serverContent"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolCall"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolCall"},
          Common.getValueByPath(fromObject, new String[] {"toolCall"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolCallCancellation"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolCallCancellation"},
          Common.getValueByPath(fromObject, new String[] {"toolCallCancellation"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"usageMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"usageMetadata"},
          Common.getValueByPath(fromObject, new String[] {"usageMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"goAway"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"goAway"},
          Common.getValueByPath(fromObject, new String[] {"goAway"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"sessionResumptionUpdate"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"sessionResumptionUpdate"},
          Common.getValueByPath(fromObject, new String[] {"sessionResumptionUpdate"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"voiceActivityDetectionSignal"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"voiceActivityDetectionSignal"},
          Common.getValueByPath(fromObject, new String[] {"voiceActivityDetectionSignal"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"voiceActivity"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"voiceActivity"},
          voiceActivityFromMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"voiceActivity"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode liveServerMessageFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"setupComplete"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"setupComplete"},
          Common.getValueByPath(fromObject, new String[] {"setupComplete"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"serverContent"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"serverContent"},
          Common.getValueByPath(fromObject, new String[] {"serverContent"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolCall"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolCall"},
          Common.getValueByPath(fromObject, new String[] {"toolCall"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolCallCancellation"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolCallCancellation"},
          Common.getValueByPath(fromObject, new String[] {"toolCallCancellation"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"usageMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"usageMetadata"},
          usageMetadataFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"usageMetadata"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"goAway"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"goAway"},
          Common.getValueByPath(fromObject, new String[] {"goAway"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"sessionResumptionUpdate"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"sessionResumptionUpdate"},
          Common.getValueByPath(fromObject, new String[] {"sessionResumptionUpdate"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"voiceActivityDetectionSignal"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"voiceActivityDetectionSignal"},
          Common.getValueByPath(fromObject, new String[] {"voiceActivityDetectionSignal"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"voiceActivity"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"voiceActivity"},
          voiceActivityFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"voiceActivity"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode mcpServerToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"name"}))) {
      throw new IllegalArgumentException(
          "name parameter is only supported in Gemini Developer API mode, not in Gemini Enterprise"
              + " Agent Platform mode.");
    }

    if (!Common.isZero(
        Common.getValueByPath(fromObject, new String[] {"streamableHttpTransport"}))) {
      throw new IllegalArgumentException(
          "streamableHttpTransport parameter is only supported in Gemini Developer API mode, not in"
              + " Gemini Enterprise Agent Platform mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode multiSpeakerVoiceConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"speakerVoiceConfigs"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"speakerVoiceConfigs"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(speakerVoiceConfigToVertex(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"speakerVoiceConfigs"}, result);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode partToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"mediaResolution"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mediaResolution"},
          Common.getValueByPath(fromObject, new String[] {"mediaResolution"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"codeExecutionResult"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"codeExecutionResult"},
          Common.getValueByPath(fromObject, new String[] {"codeExecutionResult"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"executableCode"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"executableCode"},
          Common.getValueByPath(fromObject, new String[] {"executableCode"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"fileData"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"fileData"},
          Common.getValueByPath(fromObject, new String[] {"fileData"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"functionCall"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"functionCall"},
          functionCallToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"functionCall"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"functionResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"functionResponse"},
          Common.getValueByPath(fromObject, new String[] {"functionResponse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inlineData"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"inlineData"},
          Common.getValueByPath(fromObject, new String[] {"inlineData"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"text"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"text"},
          Common.getValueByPath(fromObject, new String[] {"text"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"thought"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"thought"},
          Common.getValueByPath(fromObject, new String[] {"thought"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"thoughtSignature"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"thoughtSignature"},
          Common.getValueByPath(fromObject, new String[] {"thoughtSignature"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"videoMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"videoMetadata"},
          Common.getValueByPath(fromObject, new String[] {"videoMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolCall"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolCall"},
          Common.getValueByPath(fromObject, new String[] {"toolCall"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolResponse"},
          Common.getValueByPath(fromObject, new String[] {"toolResponse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"partMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"partMetadata"},
          Common.getValueByPath(fromObject, new String[] {"partMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audioTranscription"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audioTranscription"},
          Common.getValueByPath(fromObject, new String[] {"audioTranscription"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"mediaProcessing"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mediaProcessing"},
          Common.getValueByPath(fromObject, new String[] {"mediaProcessing"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"speechMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"speechMetadata"},
          Common.getValueByPath(fromObject, new String[] {"speechMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"documentMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"documentMetadata"},
          Common.getValueByPath(fromObject, new String[] {"documentMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"spreadsheetMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"spreadsheetMetadata"},
          Common.getValueByPath(fromObject, new String[] {"spreadsheetMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audioMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audioMetadata"},
          Common.getValueByPath(fromObject, new String[] {"audioMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"imageMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"imageMetadata"},
          Common.getValueByPath(fromObject, new String[] {"imageMetadata"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode partToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"mediaResolution"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mediaResolution"},
          Common.getValueByPath(fromObject, new String[] {"mediaResolution"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"codeExecutionResult"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"codeExecutionResult"},
          Common.getValueByPath(fromObject, new String[] {"codeExecutionResult"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"executableCode"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"executableCode"},
          Common.getValueByPath(fromObject, new String[] {"executableCode"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"fileData"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"fileData"},
          Common.getValueByPath(fromObject, new String[] {"fileData"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"functionCall"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"functionCall"},
          Common.getValueByPath(fromObject, new String[] {"functionCall"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"functionResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"functionResponse"},
          Common.getValueByPath(fromObject, new String[] {"functionResponse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inlineData"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"inlineData"},
          Common.getValueByPath(fromObject, new String[] {"inlineData"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"text"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"text"},
          Common.getValueByPath(fromObject, new String[] {"text"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"thought"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"thought"},
          Common.getValueByPath(fromObject, new String[] {"thought"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"thoughtSignature"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"thoughtSignature"},
          Common.getValueByPath(fromObject, new String[] {"thoughtSignature"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"videoMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"videoMetadata"},
          Common.getValueByPath(fromObject, new String[] {"videoMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolCall"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolCall"},
          toolCallToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"toolCall"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolResponse"},
          toolResponseToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"toolResponse"})),
              toObject));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"partMetadata"}))) {
      throw new IllegalArgumentException(
          "partMetadata parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"audioTranscription"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audioTranscription"},
          Common.getValueByPath(fromObject, new String[] {"audioTranscription"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"mediaProcessing"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mediaProcessing"},
          Common.getValueByPath(fromObject, new String[] {"mediaProcessing"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"speechMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"speechMetadata"},
          Common.getValueByPath(fromObject, new String[] {"speechMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"documentMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"documentMetadata"},
          Common.getValueByPath(fromObject, new String[] {"documentMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"spreadsheetMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"spreadsheetMetadata"},
          Common.getValueByPath(fromObject, new String[] {"spreadsheetMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audioMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audioMetadata"},
          Common.getValueByPath(fromObject, new String[] {"audioMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"imageMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"imageMetadata"},
          Common.getValueByPath(fromObject, new String[] {"imageMetadata"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode replicatedVoiceConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"mimeType"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mimeType"},
          Common.getValueByPath(fromObject, new String[] {"mimeType"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"voiceSampleAudio"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"voiceSampleAudio"},
          Common.getValueByPath(fromObject, new String[] {"voiceSampleAudio"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"consentAudio"}))) {
      throw new IllegalArgumentException(
          "consentAudio parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"voiceConsentSignature"}))) {
      throw new IllegalArgumentException(
          "voiceConsentSignature parameter is only supported in Gemini Developer API mode, not in"
              + " Gemini Enterprise Agent Platform mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode safetySettingToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"category"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"category"},
          Common.getValueByPath(fromObject, new String[] {"category"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"method"}))) {
      throw new IllegalArgumentException(
          "method parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"threshold"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"threshold"},
          Common.getValueByPath(fromObject, new String[] {"threshold"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode sessionResumptionConfigToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"handle"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"handle"},
          Common.getValueByPath(fromObject, new String[] {"handle"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"transparent"}))) {
      throw new IllegalArgumentException(
          "transparent parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode speakerVoiceConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"speaker"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"speaker"},
          Common.getValueByPath(fromObject, new String[] {"speaker"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"voiceConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"voiceConfig"},
          voiceConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"voiceConfig"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode speechConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"voiceConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"voiceConfig"},
          voiceConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"voiceConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"languageCode"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"languageCode"},
          Common.getValueByPath(fromObject, new String[] {"languageCode"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"multiSpeakerVoiceConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"multiSpeakerVoiceConfig"},
          multiSpeakerVoiceConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"multiSpeakerVoiceConfig"})),
              toObject));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"textNormalization"}))) {
      throw new IllegalArgumentException(
          "textNormalization parameter is only supported in Gemini Developer API mode, not in"
              + " Gemini Enterprise Agent Platform mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode toolCallToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"id"}) != null) {
      Common.setValueByPathInternal(
          toObject, new String[] {"id"}, Common.getValueByPath(fromObject, new String[] {"id"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolType"}) != null) {
      toolTypeVertexEnumValidate(Common.getValueByPath(fromObject, new String[] {"toolType"}));
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolType"},
          Common.getValueByPath(fromObject, new String[] {"toolType"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"args"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"args"},
          Common.getValueByPath(fromObject, new String[] {"args"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"toolName"}))) {
      throw new IllegalArgumentException(
          "toolName parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode toolResponseToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"id"}) != null) {
      Common.setValueByPathInternal(
          toObject, new String[] {"id"}, Common.getValueByPath(fromObject, new String[] {"id"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolType"}) != null) {
      toolTypeVertexEnumValidate(Common.getValueByPath(fromObject, new String[] {"toolType"}));
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolType"},
          Common.getValueByPath(fromObject, new String[] {"toolType"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"response"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"response"},
          Common.getValueByPath(fromObject, new String[] {"response"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode toolToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"retrieval"}))) {
      throw new IllegalArgumentException(
          "retrieval parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"computerUse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"computerUse"},
          Common.getValueByPath(fromObject, new String[] {"computerUse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"fileSearch"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"fileSearch"},
          Common.getValueByPath(fromObject, new String[] {"fileSearch"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"googleSearch"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"googleSearch"},
          googleSearchToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"googleSearch"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"googleMaps"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"googleMaps"},
          googleMapsToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"googleMaps"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"codeExecution"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"codeExecution"},
          Common.getValueByPath(fromObject, new String[] {"codeExecution"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"enterpriseWebSearch"}))) {
      throw new IllegalArgumentException(
          "enterpriseWebSearch parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"functionDeclarations"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"functionDeclarations"},
          Common.getValueByPath(fromObject, new String[] {"functionDeclarations"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"googleSearchRetrieval"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"googleSearchRetrieval"},
          Common.getValueByPath(fromObject, new String[] {"googleSearchRetrieval"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"parallelAiSearch"}))) {
      throw new IllegalArgumentException(
          "parallelAiSearch parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"urlContext"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"urlContext"},
          Common.getValueByPath(fromObject, new String[] {"urlContext"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"mcpServers"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mcpServers"},
          Common.getValueByPath(fromObject, new String[] {"mcpServers"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"exaAiSearch"}))) {
      throw new IllegalArgumentException(
          "exaAiSearch parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode toolToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"retrieval"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"retrieval"},
          Common.getValueByPath(fromObject, new String[] {"retrieval"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"computerUse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"computerUse"},
          Common.getValueByPath(fromObject, new String[] {"computerUse"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"fileSearch"}))) {
      throw new IllegalArgumentException(
          "fileSearch parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"googleSearch"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"googleSearch"},
          Common.getValueByPath(fromObject, new String[] {"googleSearch"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"googleMaps"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"googleMaps"},
          Common.getValueByPath(fromObject, new String[] {"googleMaps"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"codeExecution"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"codeExecution"},
          Common.getValueByPath(fromObject, new String[] {"codeExecution"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"enterpriseWebSearch"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"enterpriseWebSearch"},
          Common.getValueByPath(fromObject, new String[] {"enterpriseWebSearch"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"functionDeclarations"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"functionDeclarations"},
          Common.getValueByPath(fromObject, new String[] {"functionDeclarations"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"googleSearchRetrieval"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"googleSearchRetrieval"},
          Common.getValueByPath(fromObject, new String[] {"googleSearchRetrieval"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"parallelAiSearch"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"parallelAiSearch"},
          Common.getValueByPath(fromObject, new String[] {"parallelAiSearch"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"urlContext"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"urlContext"},
          Common.getValueByPath(fromObject, new String[] {"urlContext"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"mcpServers"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"mcpServers"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(mcpServerToVertex(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"mcpServers"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"exaAiSearch"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"exaAiSearch"},
          Common.getValueByPath(fromObject, new String[] {"exaAiSearch"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode usageMetadataFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"promptTokenCount"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"promptTokenCount"},
          Common.getValueByPath(fromObject, new String[] {"promptTokenCount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"cachedContentTokenCount"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"cachedContentTokenCount"},
          Common.getValueByPath(fromObject, new String[] {"cachedContentTokenCount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"candidatesTokenCount"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseTokenCount"},
          Common.getValueByPath(fromObject, new String[] {"candidatesTokenCount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolUsePromptTokenCount"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolUsePromptTokenCount"},
          Common.getValueByPath(fromObject, new String[] {"toolUsePromptTokenCount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"thoughtsTokenCount"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"thoughtsTokenCount"},
          Common.getValueByPath(fromObject, new String[] {"thoughtsTokenCount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"totalTokenCount"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"totalTokenCount"},
          Common.getValueByPath(fromObject, new String[] {"totalTokenCount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"promptTokensDetails"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"promptTokensDetails"},
          Common.getValueByPath(fromObject, new String[] {"promptTokensDetails"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"cacheTokensDetails"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"cacheTokensDetails"},
          Common.getValueByPath(fromObject, new String[] {"cacheTokensDetails"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"candidatesTokensDetails"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseTokensDetails"},
          Common.getValueByPath(fromObject, new String[] {"candidatesTokensDetails"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolUsePromptTokensDetails"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"toolUsePromptTokensDetails"},
          Common.getValueByPath(fromObject, new String[] {"toolUsePromptTokensDetails"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"trafficType"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"trafficType"},
          Common.getValueByPath(fromObject, new String[] {"trafficType"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode voiceActivityFromMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"type"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"voiceActivityType"},
          Common.getValueByPath(fromObject, new String[] {"type"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audioOffset"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audioOffset"},
          Common.getValueByPath(fromObject, new String[] {"audioOffset"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode voiceActivityFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"type"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"voiceActivityType"},
          Common.getValueByPath(fromObject, new String[] {"type"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audioOffset"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audioOffset"},
          Common.getValueByPath(fromObject, new String[] {"audioOffset"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode voiceConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"replicatedVoiceConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"replicatedVoiceConfig"},
          replicatedVoiceConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"replicatedVoiceConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"prebuiltVoiceConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"prebuiltVoiceConfig"},
          Common.getValueByPath(fromObject, new String[] {"prebuiltVoiceConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"voice"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"voice"},
          Common.getValueByPath(fromObject, new String[] {"voice"}));
    }

    return toObject;
  }
}
