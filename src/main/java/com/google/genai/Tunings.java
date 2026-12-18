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
import com.google.genai.Common.BuiltRequest;
import com.google.genai.errors.GenAiIOException;
import com.google.genai.types.CancelTuningJobConfig;
import com.google.genai.types.CancelTuningJobParameters;
import com.google.genai.types.CancelTuningJobResponse;
import com.google.genai.types.CreateTuningJobConfig;
import com.google.genai.types.CreateTuningJobParametersPrivate;
import com.google.genai.types.GetTuningJobConfig;
import com.google.genai.types.GetTuningJobParameters;
import com.google.genai.types.HttpOptions;
import com.google.genai.types.HttpResponse;
import com.google.genai.types.JobState;
import com.google.genai.types.ListTuningJobsConfig;
import com.google.genai.types.ListTuningJobsParameters;
import com.google.genai.types.ListTuningJobsResponse;
import com.google.genai.types.PreTunedModel;
import com.google.genai.types.TuningDataset;
import com.google.genai.types.TuningJob;
import com.google.genai.types.TuningOperation;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import okhttp3.Headers;
import okhttp3.ResponseBody;

public final class Tunings {

  final ApiClient apiClient;

  public Tunings(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode cancelTuningJobParametersToMldev(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode cancelTuningJobParametersToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode cancelTuningJobResponseFromMldev(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"sdkHttpResponse"},
          Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode cancelTuningJobResponseFromVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"sdkHttpResponse"},
          Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createTuningJobConfigToMldev(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"validationDataset"}))) {
      throw new IllegalArgumentException(
          "validationDataset parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"tunedModelDisplayName"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"displayName"},
          Common.getValueByPath(fromObject, new String[] {"tunedModelDisplayName"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"description"}))) {
      throw new IllegalArgumentException(
          "description parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"epochCount"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"tuningTask", "hyperparameters", "epochCount"},
          Common.getValueByPath(fromObject, new String[] {"epochCount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tuningTask", "hyperparameters", "learningRateMultiplier"},
          Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}));
    }

    if (!Common.isZero(
        Common.getValueByPath(fromObject, new String[] {"exportLastCheckpointOnly"}))) {
      throw new IllegalArgumentException(
          "exportLastCheckpointOnly parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    if (!Common.isZero(
        Common.getValueByPath(fromObject, new String[] {"preTunedModelCheckpointId"}))) {
      throw new IllegalArgumentException(
          "preTunedModelCheckpointId parameter is only supported in Gemini Enterprise Agent"
              + " Platform mode, not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"adapterSize"}))) {
      throw new IllegalArgumentException(
          "adapterSize parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"tuningMode"}))) {
      throw new IllegalArgumentException(
          "tuningMode parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"customBaseModel"}))) {
      throw new IllegalArgumentException(
          "customBaseModel parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"batchSize"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"tuningTask", "hyperparameters", "batchSize"},
          Common.getValueByPath(fromObject, new String[] {"batchSize"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"learningRate"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"tuningTask", "hyperparameters", "learningRate"},
          Common.getValueByPath(fromObject, new String[] {"learningRate"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"evaluationConfig"}))) {
      throw new IllegalArgumentException(
          "evaluationConfig parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"labels"}))) {
      throw new IllegalArgumentException(
          "labels parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"beta"}))) {
      throw new IllegalArgumentException(
          "beta parameter is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"baseTeacherModel"}))) {
      throw new IllegalArgumentException(
          "baseTeacherModel parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (!Common.isZero(
        Common.getValueByPath(fromObject, new String[] {"tunedTeacherModelSource"}))) {
      throw new IllegalArgumentException(
          "tunedTeacherModelSource parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    if (!Common.isZero(
        Common.getValueByPath(fromObject, new String[] {"sftLossWeightMultiplier"}))) {
      throw new IllegalArgumentException(
          "sftLossWeightMultiplier parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"outputUri"}))) {
      throw new IllegalArgumentException(
          "outputUri parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"encryptionSpec"}))) {
      throw new IllegalArgumentException(
          "encryptionSpec parameter is only supported in Gemini Enterprise Agent Platform mode, not"
              + " in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"rewardConfig"}))) {
      throw new IllegalArgumentException(
          "rewardConfig parameter is only supported in Gemini Enterprise Agent Platform mode, not"
              + " in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"compositeRewardConfig"}))) {
      throw new IllegalArgumentException(
          "compositeRewardConfig parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"samplesPerPrompt"}))) {
      throw new IllegalArgumentException(
          "samplesPerPrompt parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"evaluateInterval"}))) {
      throw new IllegalArgumentException(
          "evaluateInterval parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"checkpointInterval"}))) {
      throw new IllegalArgumentException(
          "checkpointInterval parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"maxOutputTokens"}))) {
      throw new IllegalArgumentException(
          "maxOutputTokens parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"thinkingLevel"}))) {
      throw new IllegalArgumentException(
          "thinkingLevel parameter is only supported in Gemini Enterprise Agent Platform mode, not"
              + " in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"validationDatasetUri"}))) {
      throw new IllegalArgumentException(
          "validationDatasetUri parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createTuningJobConfigToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    JsonNode discriminatorValidationDataset =
        (JsonNode) Common.getValueByPath(rootObject, new String[] {"config", "method"});
    String discriminatorValueValidationDataset =
        discriminatorValidationDataset == null
            ? "SUPERVISED_FINE_TUNING"
            : discriminatorValidationDataset.asText();
    if (discriminatorValueValidationDataset.equals("SUPERVISED_FINE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"validationDataset"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"supervisedTuningSpec"},
            tuningValidationDatasetToVertex(
                JsonSerializable.toJsonNodeInternal(
                    Common.getValueByPath(fromObject, new String[] {"validationDataset"})),
                toObject,
                rootObject));
      }
    } else if (discriminatorValueValidationDataset.equals("PREFERENCE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"validationDataset"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"preferenceOptimizationSpec"},
            tuningValidationDatasetToVertex(
                JsonSerializable.toJsonNodeInternal(
                    Common.getValueByPath(fromObject, new String[] {"validationDataset"})),
                toObject,
                rootObject));
      }
    } else if (discriminatorValueValidationDataset.equals("DISTILLATION")) {
      if (Common.getValueByPath(fromObject, new String[] {"validationDataset"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"distillationSpec"},
            tuningValidationDatasetToVertex(
                JsonSerializable.toJsonNodeInternal(
                    Common.getValueByPath(fromObject, new String[] {"validationDataset"})),
                toObject,
                rootObject));
      }
    } else if (discriminatorValueValidationDataset.equals("REINFORCEMENT_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"validationDataset"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"reinforcementTuningSpec"},
            tuningValidationDatasetToVertex(
                JsonSerializable.toJsonNodeInternal(
                    Common.getValueByPath(fromObject, new String[] {"validationDataset"})),
                toObject,
                rootObject));
      }
    }
    if (Common.getValueByPath(fromObject, new String[] {"tunedModelDisplayName"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"tunedModelDisplayName"},
          Common.getValueByPath(fromObject, new String[] {"tunedModelDisplayName"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"description"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"description"},
          Common.getValueByPath(fromObject, new String[] {"description"}));
    }

    JsonNode discriminatorEpochCount =
        (JsonNode) Common.getValueByPath(rootObject, new String[] {"config", "method"});
    String discriminatorValueEpochCount =
        discriminatorEpochCount == null
            ? "SUPERVISED_FINE_TUNING"
            : discriminatorEpochCount.asText();
    if (discriminatorValueEpochCount.equals("SUPERVISED_FINE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"epochCount"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"supervisedTuningSpec", "hyperParameters", "epochCount"},
            Common.getValueByPath(fromObject, new String[] {"epochCount"}));
      }
    } else if (discriminatorValueEpochCount.equals("PREFERENCE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"epochCount"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"preferenceOptimizationSpec", "hyperParameters", "epochCount"},
            Common.getValueByPath(fromObject, new String[] {"epochCount"}));
      }
    } else if (discriminatorValueEpochCount.equals("DISTILLATION")) {
      if (Common.getValueByPath(fromObject, new String[] {"epochCount"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"distillationSpec", "hyperParameters", "epochCount"},
            Common.getValueByPath(fromObject, new String[] {"epochCount"}));
      }
    } else if (discriminatorValueEpochCount.equals("REINFORCEMENT_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"epochCount"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"reinforcementTuningSpec", "hyperParameters", "epochCount"},
            Common.getValueByPath(fromObject, new String[] {"epochCount"}));
      }
    }

    JsonNode discriminatorLearningRateMultiplier =
        (JsonNode) Common.getValueByPath(rootObject, new String[] {"config", "method"});
    String discriminatorValueLearningRateMultiplier =
        discriminatorLearningRateMultiplier == null
            ? "SUPERVISED_FINE_TUNING"
            : discriminatorLearningRateMultiplier.asText();
    if (discriminatorValueLearningRateMultiplier.equals("SUPERVISED_FINE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"supervisedTuningSpec", "hyperParameters", "learningRateMultiplier"},
            Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}));
      }
    } else if (discriminatorValueLearningRateMultiplier.equals("PREFERENCE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {
              "preferenceOptimizationSpec", "hyperParameters", "learningRateMultiplier"
            },
            Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}));
      }
    } else if (discriminatorValueLearningRateMultiplier.equals("DISTILLATION")) {
      if (Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"distillationSpec", "hyperParameters", "learningRateMultiplier"},
            Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}));
      }
    } else if (discriminatorValueLearningRateMultiplier.equals("REINFORCEMENT_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"reinforcementTuningSpec", "hyperParameters", "learningRateMultiplier"},
            Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}));
      }
    }

    JsonNode discriminatorExportLastCheckpointOnly =
        (JsonNode) Common.getValueByPath(rootObject, new String[] {"config", "method"});
    String discriminatorValueExportLastCheckpointOnly =
        discriminatorExportLastCheckpointOnly == null
            ? "SUPERVISED_FINE_TUNING"
            : discriminatorExportLastCheckpointOnly.asText();
    if (discriminatorValueExportLastCheckpointOnly.equals("SUPERVISED_FINE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"exportLastCheckpointOnly"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"supervisedTuningSpec", "exportLastCheckpointOnly"},
            Common.getValueByPath(fromObject, new String[] {"exportLastCheckpointOnly"}));
      }
    } else if (discriminatorValueExportLastCheckpointOnly.equals("PREFERENCE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"exportLastCheckpointOnly"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"preferenceOptimizationSpec", "exportLastCheckpointOnly"},
            Common.getValueByPath(fromObject, new String[] {"exportLastCheckpointOnly"}));
      }
    } else if (discriminatorValueExportLastCheckpointOnly.equals("DISTILLATION")) {
      if (Common.getValueByPath(fromObject, new String[] {"exportLastCheckpointOnly"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"distillationSpec", "exportLastCheckpointOnly"},
            Common.getValueByPath(fromObject, new String[] {"exportLastCheckpointOnly"}));
      }
    }

    JsonNode discriminatorAdapterSize =
        (JsonNode) Common.getValueByPath(rootObject, new String[] {"config", "method"});
    String discriminatorValueAdapterSize =
        discriminatorAdapterSize == null
            ? "SUPERVISED_FINE_TUNING"
            : discriminatorAdapterSize.asText();
    if (discriminatorValueAdapterSize.equals("SUPERVISED_FINE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"adapterSize"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"supervisedTuningSpec", "hyperParameters", "adapterSize"},
            Common.getValueByPath(fromObject, new String[] {"adapterSize"}));
      }
    } else if (discriminatorValueAdapterSize.equals("PREFERENCE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"adapterSize"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"preferenceOptimizationSpec", "hyperParameters", "adapterSize"},
            Common.getValueByPath(fromObject, new String[] {"adapterSize"}));
      }
    } else if (discriminatorValueAdapterSize.equals("DISTILLATION")) {
      if (Common.getValueByPath(fromObject, new String[] {"adapterSize"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"distillationSpec", "hyperParameters", "adapterSize"},
            Common.getValueByPath(fromObject, new String[] {"adapterSize"}));
      }
    } else if (discriminatorValueAdapterSize.equals("REINFORCEMENT_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"adapterSize"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"reinforcementTuningSpec", "hyperParameters", "adapterSize"},
            Common.getValueByPath(fromObject, new String[] {"adapterSize"}));
      }
    }

    JsonNode discriminatorTuningMode =
        (JsonNode) Common.getValueByPath(rootObject, new String[] {"config", "method"});
    String discriminatorValueTuningMode =
        discriminatorTuningMode == null
            ? "SUPERVISED_FINE_TUNING"
            : discriminatorTuningMode.asText();
    if (discriminatorValueTuningMode.equals("SUPERVISED_FINE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"tuningMode"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"supervisedTuningSpec", "tuningMode"},
            Common.getValueByPath(fromObject, new String[] {"tuningMode"}));
      }
    } else if (discriminatorValueTuningMode.equals("DISTILLATION")) {
      if (Common.getValueByPath(fromObject, new String[] {"tuningMode"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"distillationSpec", "tuningMode"},
            Common.getValueByPath(fromObject, new String[] {"tuningMode"}));
      }
    }
    if (Common.getValueByPath(fromObject, new String[] {"customBaseModel"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"customBaseModel"},
          Common.getValueByPath(fromObject, new String[] {"customBaseModel"}));
    }

    JsonNode discriminatorBatchSize =
        (JsonNode) Common.getValueByPath(rootObject, new String[] {"config", "method"});
    String discriminatorValueBatchSize =
        discriminatorBatchSize == null ? "SUPERVISED_FINE_TUNING" : discriminatorBatchSize.asText();
    if (discriminatorValueBatchSize.equals("SUPERVISED_FINE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"batchSize"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"supervisedTuningSpec", "hyperParameters", "batchSize"},
            Common.getValueByPath(fromObject, new String[] {"batchSize"}));
      }
    } else if (discriminatorValueBatchSize.equals("DISTILLATION")) {
      if (Common.getValueByPath(fromObject, new String[] {"batchSize"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"distillationSpec", "hyperParameters", "batchSize"},
            Common.getValueByPath(fromObject, new String[] {"batchSize"}));
      }
    } else if (discriminatorValueBatchSize.equals("REINFORCEMENT_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"batchSize"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"reinforcementTuningSpec", "hyperParameters", "batchSize"},
            Common.getValueByPath(fromObject, new String[] {"batchSize"}));
      }
    }

    JsonNode discriminatorLearningRate =
        (JsonNode) Common.getValueByPath(rootObject, new String[] {"config", "method"});
    String discriminatorValueLearningRate =
        discriminatorLearningRate == null
            ? "SUPERVISED_FINE_TUNING"
            : discriminatorLearningRate.asText();
    if (discriminatorValueLearningRate.equals("SUPERVISED_FINE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"learningRate"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"supervisedTuningSpec", "hyperParameters", "learningRate"},
            Common.getValueByPath(fromObject, new String[] {"learningRate"}));
      }
    } else if (discriminatorValueLearningRate.equals("DISTILLATION")) {
      if (Common.getValueByPath(fromObject, new String[] {"learningRate"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"distillationSpec", "hyperParameters", "learningRate"},
            Common.getValueByPath(fromObject, new String[] {"learningRate"}));
      }
    }

    JsonNode discriminatorEvaluationConfig =
        (JsonNode) Common.getValueByPath(rootObject, new String[] {"config", "method"});
    String discriminatorValueEvaluationConfig =
        discriminatorEvaluationConfig == null
            ? "SUPERVISED_FINE_TUNING"
            : discriminatorEvaluationConfig.asText();
    if (discriminatorValueEvaluationConfig.equals("SUPERVISED_FINE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"evaluationConfig"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"supervisedTuningSpec", "evaluationConfig"},
            evaluationConfigToVertex(
                JsonSerializable.toJsonNodeInternal(
                    Common.getValueByPath(fromObject, new String[] {"evaluationConfig"})),
                toObject,
                rootObject));
      }
    } else if (discriminatorValueEvaluationConfig.equals("PREFERENCE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"evaluationConfig"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"preferenceOptimizationSpec", "evaluationConfig"},
            evaluationConfigToVertex(
                JsonSerializable.toJsonNodeInternal(
                    Common.getValueByPath(fromObject, new String[] {"evaluationConfig"})),
                toObject,
                rootObject));
      }
    } else if (discriminatorValueEvaluationConfig.equals("DISTILLATION")) {
      if (Common.getValueByPath(fromObject, new String[] {"evaluationConfig"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"distillationSpec", "evaluationConfig"},
            evaluationConfigToVertex(
                JsonSerializable.toJsonNodeInternal(
                    Common.getValueByPath(fromObject, new String[] {"evaluationConfig"})),
                toObject,
                rootObject));
      }
    }
    if (Common.getValueByPath(fromObject, new String[] {"labels"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"labels"},
          Common.getValueByPath(fromObject, new String[] {"labels"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"beta"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"preferenceOptimizationSpec", "hyperParameters", "beta"},
          Common.getValueByPath(fromObject, new String[] {"beta"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"baseTeacherModel"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"distillationSpec", "baseTeacherModel"},
          Common.getValueByPath(fromObject, new String[] {"baseTeacherModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tunedTeacherModelSource"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"distillationSpec", "tunedTeacherModelSource"},
          Common.getValueByPath(fromObject, new String[] {"tunedTeacherModelSource"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"sftLossWeightMultiplier"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"distillationSpec", "hyperParameters", "sftLossWeightMultiplier"},
          Common.getValueByPath(fromObject, new String[] {"sftLossWeightMultiplier"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"outputUri"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"outputUri"},
          Common.getValueByPath(fromObject, new String[] {"outputUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"encryptionSpec"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"encryptionSpec"},
          Common.getValueByPath(fromObject, new String[] {"encryptionSpec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"rewardConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"reinforcementTuningSpec", "singleRewardConfig"},
          Common.getValueByPath(fromObject, new String[] {"rewardConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"compositeRewardConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"reinforcementTuningSpec", "compositeRewardConfig"},
          Common.getValueByPath(fromObject, new String[] {"compositeRewardConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"samplesPerPrompt"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"reinforcementTuningSpec", "hyperParameters", "samplesPerPrompt"},
          Common.getValueByPath(fromObject, new String[] {"samplesPerPrompt"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"evaluateInterval"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"reinforcementTuningSpec", "hyperParameters", "evaluateInterval"},
          Common.getValueByPath(fromObject, new String[] {"evaluateInterval"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"checkpointInterval"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"reinforcementTuningSpec", "hyperParameters", "checkpointInterval"},
          Common.getValueByPath(fromObject, new String[] {"checkpointInterval"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"maxOutputTokens"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"reinforcementTuningSpec", "hyperParameters", "maxOutputTokens"},
          Common.getValueByPath(fromObject, new String[] {"maxOutputTokens"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"thinkingLevel"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"reinforcementTuningSpec", "hyperParameters", "thinkingLevel"},
          Common.getValueByPath(fromObject, new String[] {"thinkingLevel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"validationDatasetUri"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"reinforcementTuningSpec", "validationDatasetUri"},
          Common.getValueByPath(fromObject, new String[] {"validationDatasetUri"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createTuningJobParametersPrivateToMldev(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"baseModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"baseModel"},
          Common.getValueByPath(fromObject, new String[] {"baseModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"preTunedModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"preTunedModel"},
          Common.getValueByPath(fromObject, new String[] {"preTunedModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"trainingDataset"}) != null) {
      JsonNode unused =
          tuningDatasetToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"trainingDataset"})),
              toObject,
              rootObject);
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          createTuningJobConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject,
              rootObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createTuningJobParametersPrivateToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"baseModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"baseModel"},
          Common.getValueByPath(fromObject, new String[] {"baseModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"preTunedModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"preTunedModel"},
          Common.getValueByPath(fromObject, new String[] {"preTunedModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"trainingDataset"}) != null) {
      JsonNode unused =
          tuningDatasetToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"trainingDataset"})),
              toObject,
              rootObject);
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          createTuningJobConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject,
              rootObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode distillationHyperParametersFromVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"adapterSize"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"adapterSize"},
          Common.getValueByPath(fromObject, new String[] {"adapterSize"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"epochCount"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"epochCount"},
          Common.getValueByPath(fromObject, new String[] {"epochCount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"learningRateMultiplier"},
          Common.getValueByPath(fromObject, new String[] {"learningRateMultiplier"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"generationConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"generationConfig"},
          generationConfigFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"generationConfig"})),
              toObject,
              rootObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"learningRate"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"learningRate"},
          Common.getValueByPath(fromObject, new String[] {"learningRate"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"batchSize"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"batchSize"},
          Common.getValueByPath(fromObject, new String[] {"batchSize"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode distillationSamplingSpecFromVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"baseTeacherModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"baseTeacherModel"},
          Common.getValueByPath(fromObject, new String[] {"baseTeacherModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tunedTeacherModelSource"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tunedTeacherModelSource"},
          Common.getValueByPath(fromObject, new String[] {"tunedTeacherModelSource"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"validationDatasetUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"validationDatasetUri"},
          Common.getValueByPath(fromObject, new String[] {"validationDatasetUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"promptDatasetUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"promptDatasetUri"},
          Common.getValueByPath(fromObject, new String[] {"promptDatasetUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"hyperparameters"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"hyperparameters"},
          distillationHyperParametersFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"hyperparameters"})),
              toObject,
              rootObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode distillationSpecFromVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"promptDatasetUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"promptDatasetUri"},
          Common.getValueByPath(fromObject, new String[] {"promptDatasetUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"baseTeacherModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"baseTeacherModel"},
          Common.getValueByPath(fromObject, new String[] {"baseTeacherModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"hyperParameters"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"hyperParameters"},
          distillationHyperParametersFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"hyperParameters"})),
              toObject,
              rootObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"pipelineRootDirectory"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"pipelineRootDirectory"},
          Common.getValueByPath(fromObject, new String[] {"pipelineRootDirectory"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"studentModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"studentModel"},
          Common.getValueByPath(fromObject, new String[] {"studentModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"trainingDatasetUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"trainingDatasetUri"},
          Common.getValueByPath(fromObject, new String[] {"trainingDatasetUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tunedTeacherModelSource"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tunedTeacherModelSource"},
          Common.getValueByPath(fromObject, new String[] {"tunedTeacherModelSource"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"validationDatasetUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"validationDatasetUri"},
          Common.getValueByPath(fromObject, new String[] {"validationDatasetUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tuningMode"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tuningMode"},
          Common.getValueByPath(fromObject, new String[] {"tuningMode"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode evaluationConfigFromVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"metrics"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"metrics"},
          Transformers.tMetrics(Common.getValueByPath(fromObject, new String[] {"metrics"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"outputConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"outputConfig"},
          Common.getValueByPath(fromObject, new String[] {"outputConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"autoraterConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"autoraterConfig"},
          Common.getValueByPath(fromObject, new String[] {"autoraterConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inferenceGenerationConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"inferenceGenerationConfig"},
          generationConfigFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"inferenceGenerationConfig"})),
              toObject,
              rootObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode evaluationConfigToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"metrics"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"metrics"},
          Transformers.tMetrics(Common.getValueByPath(fromObject, new String[] {"metrics"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"outputConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"outputConfig"},
          Common.getValueByPath(fromObject, new String[] {"outputConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"autoraterConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"autoraterConfig"},
          Common.getValueByPath(fromObject, new String[] {"autoraterConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inferenceGenerationConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"inferenceGenerationConfig"},
          generationConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"inferenceGenerationConfig"})),
              toObject,
              rootObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode generationConfigFromVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"modelConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"modelSelectionConfig"},
          Common.getValueByPath(fromObject, new String[] {"modelConfig"}));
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
          Common.getValueByPath(fromObject, new String[] {"speechConfig"}));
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
  ObjectNode generationConfigToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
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
              toObject,
              rootObject));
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
  ObjectNode getTuningJobParametersToMldev(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode getTuningJobParametersToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode listTuningJobsConfigToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"pageSize"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"_query", "pageSize"},
          Common.getValueByPath(fromObject, new String[] {"pageSize"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"pageToken"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"_query", "pageToken"},
          Common.getValueByPath(fromObject, new String[] {"pageToken"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"filter"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"_query", "filter"},
          Common.getValueByPath(fromObject, new String[] {"filter"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode listTuningJobsParametersToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          listTuningJobsConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject,
              rootObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode listTuningJobsResponseFromVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"sdkHttpResponse"},
          Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"nextPageToken"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"nextPageToken"},
          Common.getValueByPath(fromObject, new String[] {"nextPageToken"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tuningJobs"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"tuningJobs"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(
            tuningJobFromVertex(JsonSerializable.toJsonNodeInternal(item), toObject, rootObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"tuningJobs"}, result);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode multiSpeakerVoiceConfigToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"speakerVoiceConfigs"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"speakerVoiceConfigs"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(
            speakerVoiceConfigToVertex(
                JsonSerializable.toJsonNodeInternal(item), toObject, rootObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"speakerVoiceConfigs"}, result);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode replicatedVoiceConfigToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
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
  ObjectNode speakerVoiceConfigToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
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
              toObject,
              rootObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode speechConfigToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"voiceConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"voiceConfig"},
          voiceConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"voiceConfig"})),
              toObject,
              rootObject));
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
              toObject,
              rootObject));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"textNormalization"}))) {
      throw new IllegalArgumentException(
          "textNormalization parameter is only supported in Gemini Developer API mode, not in"
              + " Gemini Enterprise Agent Platform mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode tunedModelFromMldev(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"model"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"endpoint"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode tuningDatasetToMldev(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"gcsUri"}))) {
      throw new IllegalArgumentException(
          "gcsUri parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"vertexDatasetResource"}))) {
      throw new IllegalArgumentException(
          "vertexDatasetResource parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"examples"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"examples", "examples"},
          Common.getValueByPath(fromObject, new String[] {"examples"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode tuningDatasetToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    JsonNode discriminatorGcsUri =
        (JsonNode) Common.getValueByPath(rootObject, new String[] {"config", "method"});
    String discriminatorValueGcsUri =
        discriminatorGcsUri == null ? "SUPERVISED_FINE_TUNING" : discriminatorGcsUri.asText();
    if (discriminatorValueGcsUri.equals("SUPERVISED_FINE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"gcsUri"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"supervisedTuningSpec", "trainingDatasetUri"},
            Common.getValueByPath(fromObject, new String[] {"gcsUri"}));
      }
    } else if (discriminatorValueGcsUri.equals("PREFERENCE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"gcsUri"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"preferenceOptimizationSpec", "trainingDatasetUri"},
            Common.getValueByPath(fromObject, new String[] {"gcsUri"}));
      }
    } else if (discriminatorValueGcsUri.equals("DISTILLATION")) {
      if (Common.getValueByPath(fromObject, new String[] {"gcsUri"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"distillationSpec", "promptDatasetUri"},
            Common.getValueByPath(fromObject, new String[] {"gcsUri"}));
      }
    } else if (discriminatorValueGcsUri.equals("REINFORCEMENT_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"gcsUri"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"reinforcementTuningSpec", "trainingDatasetUri"},
            Common.getValueByPath(fromObject, new String[] {"gcsUri"}));
      }
    }

    JsonNode discriminatorVertexDatasetResource =
        (JsonNode) Common.getValueByPath(rootObject, new String[] {"config", "method"});
    String discriminatorValueVertexDatasetResource =
        discriminatorVertexDatasetResource == null
            ? "SUPERVISED_FINE_TUNING"
            : discriminatorVertexDatasetResource.asText();
    if (discriminatorValueVertexDatasetResource.equals("SUPERVISED_FINE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"vertexDatasetResource"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"supervisedTuningSpec", "trainingDatasetUri"},
            Common.getValueByPath(fromObject, new String[] {"vertexDatasetResource"}));
      }
    } else if (discriminatorValueVertexDatasetResource.equals("PREFERENCE_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"vertexDatasetResource"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"preferenceOptimizationSpec", "trainingDatasetUri"},
            Common.getValueByPath(fromObject, new String[] {"vertexDatasetResource"}));
      }
    } else if (discriminatorValueVertexDatasetResource.equals("DISTILLATION")) {
      if (Common.getValueByPath(fromObject, new String[] {"vertexDatasetResource"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"distillationSpec", "promptDatasetUri"},
            Common.getValueByPath(fromObject, new String[] {"vertexDatasetResource"}));
      }
    } else if (discriminatorValueVertexDatasetResource.equals("REINFORCEMENT_TUNING")) {
      if (Common.getValueByPath(fromObject, new String[] {"vertexDatasetResource"}) != null) {
        Common.setValueByPathInternal(
            parentObject,
            new String[] {"reinforcementTuningSpec", "trainingDatasetUri"},
            Common.getValueByPath(fromObject, new String[] {"vertexDatasetResource"}));
      }
    }
    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"examples"}))) {
      throw new IllegalArgumentException(
          "examples parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode tuningJobFromMldev(JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"sdkHttpResponse"},
          Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"state"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"state"},
          Transformers.tTuningJobStatus(Common.getValueByPath(fromObject, new String[] {"state"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"createTime"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"createTime"},
          Common.getValueByPath(fromObject, new String[] {"createTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tuningTask", "startTime"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"startTime"},
          Common.getValueByPath(fromObject, new String[] {"tuningTask", "startTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tuningTask", "completeTime"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"endTime"},
          Common.getValueByPath(fromObject, new String[] {"tuningTask", "completeTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"updateTime"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"updateTime"},
          Common.getValueByPath(fromObject, new String[] {"updateTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"description"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"description"},
          Common.getValueByPath(fromObject, new String[] {"description"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"baseModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"baseModel"},
          Common.getValueByPath(fromObject, new String[] {"baseModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"_self"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tunedModel"},
          tunedModelFromMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"_self"})),
              toObject,
              rootObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode tuningJobFromVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"sdkHttpResponse"},
          Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"state"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"state"},
          Transformers.tTuningJobStatus(Common.getValueByPath(fromObject, new String[] {"state"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"createTime"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"createTime"},
          Common.getValueByPath(fromObject, new String[] {"createTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"startTime"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"startTime"},
          Common.getValueByPath(fromObject, new String[] {"startTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"endTime"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"endTime"},
          Common.getValueByPath(fromObject, new String[] {"endTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"updateTime"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"updateTime"},
          Common.getValueByPath(fromObject, new String[] {"updateTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"error"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"error"},
          Common.getValueByPath(fromObject, new String[] {"error"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"description"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"description"},
          Common.getValueByPath(fromObject, new String[] {"description"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"baseModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"baseModel"},
          Common.getValueByPath(fromObject, new String[] {"baseModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tunedModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tunedModel"},
          Common.getValueByPath(fromObject, new String[] {"tunedModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"preTunedModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"preTunedModel"},
          Common.getValueByPath(fromObject, new String[] {"preTunedModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"supervisedTuningSpec"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"supervisedTuningSpec"},
          Common.getValueByPath(fromObject, new String[] {"supervisedTuningSpec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"preferenceOptimizationSpec"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"preferenceOptimizationSpec"},
          Common.getValueByPath(fromObject, new String[] {"preferenceOptimizationSpec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"distillationSpec"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"distillationSpec"},
          distillationSpecFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"distillationSpec"})),
              toObject,
              rootObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"reinforcementTuningSpec"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"reinforcementTuningSpec"},
          Common.getValueByPath(fromObject, new String[] {"reinforcementTuningSpec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tuningDataStats"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tuningDataStats"},
          Common.getValueByPath(fromObject, new String[] {"tuningDataStats"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"encryptionSpec"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"encryptionSpec"},
          Common.getValueByPath(fromObject, new String[] {"encryptionSpec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"partnerModelTuningSpec"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"partnerModelTuningSpec"},
          Common.getValueByPath(fromObject, new String[] {"partnerModelTuningSpec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"evaluationConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"evaluationConfig"},
          evaluationConfigFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"evaluationConfig"})),
              toObject,
              rootObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"customBaseModel"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"customBaseModel"},
          Common.getValueByPath(fromObject, new String[] {"customBaseModel"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"evaluateDatasetRuns"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"evaluateDatasetRuns"},
          Common.getValueByPath(fromObject, new String[] {"evaluateDatasetRuns"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"experiment"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"experiment"},
          Common.getValueByPath(fromObject, new String[] {"experiment"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"fullFineTuningSpec"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"fullFineTuningSpec"},
          Common.getValueByPath(fromObject, new String[] {"fullFineTuningSpec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"labels"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"labels"},
          Common.getValueByPath(fromObject, new String[] {"labels"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"outputUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"outputUri"},
          Common.getValueByPath(fromObject, new String[] {"outputUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"pipelineJob"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"pipelineJob"},
          Common.getValueByPath(fromObject, new String[] {"pipelineJob"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"serviceAccount"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"serviceAccount"},
          Common.getValueByPath(fromObject, new String[] {"serviceAccount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tunedModelDisplayName"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tunedModelDisplayName"},
          Common.getValueByPath(fromObject, new String[] {"tunedModelDisplayName"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tuningJobState"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tuningJobState"},
          Common.getValueByPath(fromObject, new String[] {"tuningJobState"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"veoTuningSpec"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"veoTuningSpec"},
          Common.getValueByPath(fromObject, new String[] {"veoTuningSpec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tuningJobMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tuningJobMetadata"},
          Common.getValueByPath(fromObject, new String[] {"tuningJobMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"veoLoraTuningSpec"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"veoLoraTuningSpec"},
          Common.getValueByPath(fromObject, new String[] {"veoLoraTuningSpec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"distillationSamplingSpec"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"distillationSamplingSpec"},
          distillationSamplingSpecFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"distillationSamplingSpec"})),
              toObject,
              rootObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"gcsMetricsUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"gcsMetricsUri"},
          Common.getValueByPath(fromObject, new String[] {"gcsMetricsUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"omniLoraTuningSpec"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"omniLoraTuningSpec"},
          Common.getValueByPath(fromObject, new String[] {"omniLoraTuningSpec"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode tuningOperationFromMldev(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"sdkHttpResponse"},
          Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"metadata"},
          Common.getValueByPath(fromObject, new String[] {"metadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"done"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"done"},
          Common.getValueByPath(fromObject, new String[] {"done"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"error"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"error"},
          Common.getValueByPath(fromObject, new String[] {"error"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode tuningValidationDatasetToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"gcsUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"validationDatasetUri"},
          Common.getValueByPath(fromObject, new String[] {"gcsUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"vertexDatasetResource"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"validationDatasetUri"},
          Common.getValueByPath(fromObject, new String[] {"vertexDatasetResource"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode voiceConfigToVertex(
      JsonNode fromObject, ObjectNode parentObject, JsonNode rootObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"replicatedVoiceConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"replicatedVoiceConfig"},
          replicatedVoiceConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"replicatedVoiceConfig"})),
              toObject,
              rootObject));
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

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateGet(String name, GetTuningJobConfig config) {

    GetTuningJobParameters.Builder parameterBuilder = GetTuningJobParameters.builder();

    if (!Common.isZero(name)) {
      parameterBuilder.name(name);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = getTuningJobParametersToVertex(parameterNode, null, parameterNode);
      path = Common.formatMap("{name}", body.get("_url"));
    } else {
      body = getTuningJobParametersToMldev(parameterNode, null, parameterNode);
      if (body.get("_url") != null) {
        path = Common.formatMap("{name}", body.get("_url"));
      } else {
        path = "{name}";
      }
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  TuningJob processResponseForPrivateGet(
      ApiResponse response, GetTuningJobConfig config, JsonNode parameterNode) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = tuningJobFromVertex(responseNode, null, parameterNode);
    }

    if (!this.apiClient.vertexAI()) {
      responseNode = tuningJobFromMldev(responseNode, null, parameterNode);
    }

    TuningJob sdkResponse = JsonSerializable.fromJsonNode(responseNode, TuningJob.class);
    Headers responseHeaders = response.getHeaders();
    if (responseHeaders == null) {
      return sdkResponse;
    }
    Map<String, String> headers = new HashMap<>();
    for (String headerName : responseHeaders.names()) {
      headers.put(headerName, responseHeaders.get(headerName));
    }
    return sdkResponse.toBuilder().sdkHttpResponse(HttpResponse.builder().headers(headers)).build();
  }

  TuningJob privateGet(String name, GetTuningJobConfig config) {
    GetTuningJobParameters.Builder parameterBuilder = GetTuningJobParameters.builder();

    if (!Common.isZero(name)) {
      parameterBuilder.name(name);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());
    BuiltRequest builtRequest = buildRequestForPrivateGet(name, config);

    try (ApiResponse response =
        this.apiClient.request(
            "get", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateGet(response, config, parameterNode);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateList(ListTuningJobsConfig config) {

    ListTuningJobsParameters.Builder parameterBuilder = ListTuningJobsParameters.builder();

    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = listTuningJobsParametersToVertex(parameterNode, null, parameterNode);
      path = Common.formatMap("tuningJobs", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  ListTuningJobsResponse processResponseForPrivateList(
      ApiResponse response, ListTuningJobsConfig config, JsonNode parameterNode) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = listTuningJobsResponseFromVertex(responseNode, null, parameterNode);
    }

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    ListTuningJobsResponse sdkResponse =
        JsonSerializable.fromJsonNode(responseNode, ListTuningJobsResponse.class);
    Headers responseHeaders = response.getHeaders();
    if (responseHeaders == null) {
      return sdkResponse;
    }
    Map<String, String> headers = new HashMap<>();
    for (String headerName : responseHeaders.names()) {
      headers.put(headerName, responseHeaders.get(headerName));
    }
    return sdkResponse.toBuilder().sdkHttpResponse(HttpResponse.builder().headers(headers)).build();
  }

  ListTuningJobsResponse privateList(ListTuningJobsConfig config) {
    ListTuningJobsParameters.Builder parameterBuilder = ListTuningJobsParameters.builder();

    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());
    BuiltRequest builtRequest = buildRequestForPrivateList(config);

    try (ApiResponse response =
        this.apiClient.request(
            "get", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateList(response, config, parameterNode);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForCancel(String name, CancelTuningJobConfig config) {

    CancelTuningJobParameters.Builder parameterBuilder = CancelTuningJobParameters.builder();

    if (!Common.isZero(name)) {
      parameterBuilder.name(name);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = cancelTuningJobParametersToVertex(parameterNode, null, parameterNode);
      path = Common.formatMap("{name}:cancel", body.get("_url"));
    } else {
      body = cancelTuningJobParametersToMldev(parameterNode, null, parameterNode);
      if (body.get("_url") != null) {
        path = Common.formatMap("{name}:cancel", body.get("_url"));
      } else {
        path = "{name}:cancel";
      }
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  CancelTuningJobResponse processResponseForCancel(
      ApiResponse response, CancelTuningJobConfig config, JsonNode parameterNode) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = cancelTuningJobResponseFromVertex(responseNode, null, parameterNode);
    }

    if (!this.apiClient.vertexAI()) {
      responseNode = cancelTuningJobResponseFromMldev(responseNode, null, parameterNode);
    }

    CancelTuningJobResponse sdkResponse =
        JsonSerializable.fromJsonNode(responseNode, CancelTuningJobResponse.class);
    Headers responseHeaders = response.getHeaders();
    if (responseHeaders == null) {
      return sdkResponse;
    }
    Map<String, String> headers = new HashMap<>();
    for (String headerName : responseHeaders.names()) {
      headers.put(headerName, responseHeaders.get(headerName));
    }
    return sdkResponse.toBuilder().sdkHttpResponse(HttpResponse.builder().headers(headers)).build();
  }

  /**
   * Cancels a tuning job resource.
   *
   * @param name The resource name of the tuning job. For Gemini platform , this is the full
   *     resource name. For Gemini API, this is `tunedModels/{id}`.
   * @param config A {@link CancelTuningJobConfig} for configuring the cancel request.
   */
  public CancelTuningJobResponse cancel(String name, CancelTuningJobConfig config) {
    CancelTuningJobParameters.Builder parameterBuilder = CancelTuningJobParameters.builder();

    if (!Common.isZero(name)) {
      parameterBuilder.name(name);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());
    BuiltRequest builtRequest = buildRequestForCancel(name, config);

    try (ApiResponse response =
        this.apiClient.request(
            "post", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForCancel(response, config, parameterNode);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateTune(
      String baseModel,
      PreTunedModel preTunedModel,
      TuningDataset trainingDataset,
      CreateTuningJobConfig config) {

    CreateTuningJobParametersPrivate.Builder parameterBuilder =
        CreateTuningJobParametersPrivate.builder();

    if (!Common.isZero(baseModel)) {
      parameterBuilder.baseModel(baseModel);
    }
    if (!Common.isZero(preTunedModel)) {
      parameterBuilder.preTunedModel(preTunedModel);
    }
    if (!Common.isZero(trainingDataset)) {
      parameterBuilder.trainingDataset(trainingDataset);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = createTuningJobParametersPrivateToVertex(parameterNode, null, parameterNode);
      path = Common.formatMap("tuningJobs", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  TuningJob processResponseForPrivateTune(
      ApiResponse response, CreateTuningJobConfig config, JsonNode parameterNode) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = tuningJobFromVertex(responseNode, null, parameterNode);
    }

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    TuningJob sdkResponse = JsonSerializable.fromJsonNode(responseNode, TuningJob.class);
    Headers responseHeaders = response.getHeaders();
    if (responseHeaders == null) {
      return sdkResponse;
    }
    Map<String, String> headers = new HashMap<>();
    for (String headerName : responseHeaders.names()) {
      headers.put(headerName, responseHeaders.get(headerName));
    }
    return sdkResponse.toBuilder().sdkHttpResponse(HttpResponse.builder().headers(headers)).build();
  }

  TuningJob privateTune(
      String baseModel,
      PreTunedModel preTunedModel,
      TuningDataset trainingDataset,
      CreateTuningJobConfig config) {
    CreateTuningJobParametersPrivate.Builder parameterBuilder =
        CreateTuningJobParametersPrivate.builder();

    if (!Common.isZero(baseModel)) {
      parameterBuilder.baseModel(baseModel);
    }
    if (!Common.isZero(preTunedModel)) {
      parameterBuilder.preTunedModel(preTunedModel);
    }
    if (!Common.isZero(trainingDataset)) {
      parameterBuilder.trainingDataset(trainingDataset);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());
    BuiltRequest builtRequest =
        buildRequestForPrivateTune(baseModel, preTunedModel, trainingDataset, config);

    try (ApiResponse response =
        this.apiClient.request(
            "post", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateTune(response, config, parameterNode);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateTuneMldev(
      String baseModel,
      PreTunedModel preTunedModel,
      TuningDataset trainingDataset,
      CreateTuningJobConfig config) {

    CreateTuningJobParametersPrivate.Builder parameterBuilder =
        CreateTuningJobParametersPrivate.builder();

    if (!Common.isZero(baseModel)) {
      parameterBuilder.baseModel(baseModel);
    }
    if (!Common.isZero(preTunedModel)) {
      parameterBuilder.preTunedModel(preTunedModel);
    }
    if (!Common.isZero(trainingDataset)) {
      parameterBuilder.trainingDataset(trainingDataset);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Developer API mode, not in Gemini Enterprise"
              + " Agent Platform mode.");
    } else {
      body = createTuningJobParametersPrivateToMldev(parameterNode, null, parameterNode);
      if (body.get("_url") != null) {
        path = Common.formatMap("tunedModels", body.get("_url"));
      } else {
        path = "tunedModels";
      }
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  TuningOperation processResponseForPrivateTuneMldev(
      ApiResponse response, CreateTuningJobConfig config, JsonNode parameterNode) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Developer API mode, not in Gemini Enterprise"
              + " Agent Platform mode.");
    }

    if (!this.apiClient.vertexAI()) {
      responseNode = tuningOperationFromMldev(responseNode, null, parameterNode);
    }

    TuningOperation sdkResponse =
        JsonSerializable.fromJsonNode(responseNode, TuningOperation.class);
    Headers responseHeaders = response.getHeaders();
    if (responseHeaders == null) {
      return sdkResponse;
    }
    Map<String, String> headers = new HashMap<>();
    for (String headerName : responseHeaders.names()) {
      headers.put(headerName, responseHeaders.get(headerName));
    }
    return sdkResponse.toBuilder().sdkHttpResponse(HttpResponse.builder().headers(headers)).build();
  }

  TuningOperation privateTuneMldev(
      String baseModel,
      PreTunedModel preTunedModel,
      TuningDataset trainingDataset,
      CreateTuningJobConfig config) {
    CreateTuningJobParametersPrivate.Builder parameterBuilder =
        CreateTuningJobParametersPrivate.builder();

    if (!Common.isZero(baseModel)) {
      parameterBuilder.baseModel(baseModel);
    }
    if (!Common.isZero(preTunedModel)) {
      parameterBuilder.preTunedModel(preTunedModel);
    }
    if (!Common.isZero(trainingDataset)) {
      parameterBuilder.trainingDataset(trainingDataset);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());
    BuiltRequest builtRequest =
        buildRequestForPrivateTuneMldev(baseModel, preTunedModel, trainingDataset, config);

    try (ApiResponse response =
        this.apiClient.request(
            "post", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateTuneMldev(response, config, parameterNode);
    }
  }

  /**
   * Makes an API request to list the available tuning jobs.
   *
   * @param config A {@link ListTuningJobsConfig} for configuring the list request.
   * @return A {@link Pager} object that contains the list of tuning jobs. The pager is an iterable
   *     and automatically queries the next page once the current page is exhausted.
   */
  @SuppressWarnings("PatternMatchingInstanceof")
  public Pager<TuningJob> list(ListTuningJobsConfig config) {
    if (config == null) {
      config = ListTuningJobsConfig.builder().build();
    }
    Function<JsonSerializable, Object> request =
        requestConfig -> {
          if (!(requestConfig instanceof ListTuningJobsConfig)) {
            throw new GenAiIOException(
                "Internal error: Pager expected ListTuningJobsConfig but received "
                    + requestConfig.getClass().getName());
          }
          return this.privateList((ListTuningJobsConfig) requestConfig);
        };
    return new Pager<>(
        Pager.PagedItem.TUNING_JOBS,
        request,
        (ObjectNode) JsonSerializable.toJsonNode(config),
        JsonSerializable.toJsonNode(privateList(config)));
  }

  /**
   * Makes an API request to get a tuning job.
   *
   * @param name The resource name of the tuning job.
   * @param config A {@link GetTuningJobConfig} for configuring the get request.
   * @return A {@link TuningJob} object.
   */
  public TuningJob get(String name, GetTuningJobConfig config) {
    return this.privateGet(name, config);
  }

  /**
   * Makes an API request to create a supervised fine-tuning job.
   *
   * <p>This method is experimental.
   *
   * @param baseModel The base model to tune.
   * @param trainingDataset The training dataset to use for tuning.
   * @param config A {@link CreateTuningJobConfig} for configuring the create request.
   * @return A {@link TuningJob} object.
   */
  public TuningJob tune(
      String baseModel, TuningDataset trainingDataset, CreateTuningJobConfig config) {
    if (this.apiClient.vertexAI()) {
      TuningJob tuningJob;
      if (baseModel.startsWith("projects/")) {
        PreTunedModel.Builder preTunedModelBuilder =
            PreTunedModel.builder().tunedModelName(baseModel);
        if (config != null && config.preTunedModelCheckpointId().isPresent()) {
          preTunedModelBuilder.checkpointId(config.preTunedModelCheckpointId().get());
        }
        tuningJob = this.privateTune(null, preTunedModelBuilder.build(), trainingDataset, config);
      } else {
        tuningJob = this.privateTune(baseModel, null, trainingDataset, config);
      }
      if (config != null && config.evaluationConfig().isPresent()) {
        tuningJob = tuningJob.toBuilder().evaluationConfig(config.evaluationConfig().get()).build();
      }
      return tuningJob;
    } else {
      TuningOperation operation = this.privateTuneMldev(baseModel, null, trainingDataset, config);
      String tunedModelName = "";
      if (operation.metadata().isPresent()
          && operation.metadata().get().containsKey("tunedModel")) {
        tunedModelName = (String) operation.metadata().get().get("tunedModel");
      } else {
        if (!operation.name().isPresent()) {
          throw new IllegalArgumentException("Operation name is required.");
        }
        tunedModelName = operation.name().get().split("/operations/")[0];
      }
      return TuningJob.builder()
          .name(tunedModelName)
          .state(JobState.Known.JOB_STATE_QUEUED)
          .build();
    }
  }
}
