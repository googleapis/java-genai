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
import com.google.common.collect.ImmutableMap;
import com.google.genai.Common.BuiltRequest;
import com.google.genai.errors.GenAiIOException;
import com.google.genai.types.BatchJob;
import com.google.genai.types.BatchJobSource;
import com.google.genai.types.CancelBatchJobConfig;
import com.google.genai.types.CancelBatchJobParameters;
import com.google.genai.types.CreateBatchJobConfig;
import com.google.genai.types.CreateBatchJobParameters;
import com.google.genai.types.CreateEmbeddingsBatchJobConfig;
import com.google.genai.types.CreateEmbeddingsBatchJobParameters;
import com.google.genai.types.DeleteBatchJobConfig;
import com.google.genai.types.DeleteBatchJobParameters;
import com.google.genai.types.DeleteResourceJob;
import com.google.genai.types.EmbeddingsBatchJobSource;
import com.google.genai.types.GetBatchJobConfig;
import com.google.genai.types.GetBatchJobParameters;
import com.google.genai.types.HttpOptions;
import com.google.genai.types.HttpResponse;
import com.google.genai.types.ListBatchJobsConfig;
import com.google.genai.types.ListBatchJobsParameters;
import com.google.genai.types.ListBatchJobsResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import okhttp3.Headers;
import okhttp3.ResponseBody;

/**
 * Provides methods for managing the batch jobs. Instantiating this class is not required. After
 * instantiating a {@link Client}, access methods through `client.batches.methodName(...)` directly.
 */
public final class Batches {

  final ApiClient apiClient;

  public Batches(ApiClient apiClient) {
    this.apiClient = apiClient;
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
  ObjectNode batchJobDestinationFromMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"responsesFile"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"fileName"},
          Common.getValueByPath(fromObject, new String[] {"responsesFile"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inlinedResponses", "inlinedResponses"})
        != null) {
      ArrayNode keyArray =
          (ArrayNode)
              Common.getValueByPath(
                  fromObject, new String[] {"inlinedResponses", "inlinedResponses"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(inlinedResponseFromMldev(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"inlinedResponses"}, result);
    }

    if (Common.getValueByPath(
            fromObject, new String[] {"inlinedEmbedContentResponses", "inlinedResponses"})
        != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"inlinedEmbedContentResponses"},
          Common.getValueByPath(
              fromObject, new String[] {"inlinedEmbedContentResponses", "inlinedResponses"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode batchJobDestinationFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"predictionsFormat"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"format"},
          Common.getValueByPath(fromObject, new String[] {"predictionsFormat"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"gcsDestination", "outputUriPrefix"})
        != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"gcsUri"},
          Common.getValueByPath(fromObject, new String[] {"gcsDestination", "outputUriPrefix"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"bigqueryDestination", "outputUri"})
        != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"bigqueryUri"},
          Common.getValueByPath(fromObject, new String[] {"bigqueryDestination", "outputUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"vertexMultimodalDatasetDestination"})
        != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"vertexDataset"},
          vertexMultimodalDatasetDestinationFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(
                      fromObject, new String[] {"vertexMultimodalDatasetDestination"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode batchJobDestinationToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"format"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"predictionsFormat"},
          Common.getValueByPath(fromObject, new String[] {"format"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"gcsUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"gcsDestination", "outputUriPrefix"},
          Common.getValueByPath(fromObject, new String[] {"gcsUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"bigqueryUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"bigqueryDestination", "outputUri"},
          Common.getValueByPath(fromObject, new String[] {"bigqueryUri"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"fileName"}))) {
      throw new IllegalArgumentException(
          "fileName parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"inlinedResponses"}))) {
      throw new IllegalArgumentException(
          "inlinedResponses parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    if (!Common.isZero(
        Common.getValueByPath(fromObject, new String[] {"inlinedEmbedContentResponses"}))) {
      throw new IllegalArgumentException(
          "inlinedEmbedContentResponses parameter is only supported in Gemini Developer API mode,"
              + " not in Gemini Enterprise Agent Platform mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"vertexDataset"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"vertexMultimodalDatasetDestination"},
          vertexMultimodalDatasetDestinationToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"vertexDataset"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode batchJobFromMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata", "displayName"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"displayName"},
          Common.getValueByPath(fromObject, new String[] {"metadata", "displayName"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata", "state"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"state"},
          Transformers.tJobState(
              Common.getValueByPath(fromObject, new String[] {"metadata", "state"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata", "createTime"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"createTime"},
          Common.getValueByPath(fromObject, new String[] {"metadata", "createTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata", "endTime"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"endTime"},
          Common.getValueByPath(fromObject, new String[] {"metadata", "endTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata", "updateTime"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"updateTime"},
          Common.getValueByPath(fromObject, new String[] {"metadata", "updateTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata", "model"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"model"},
          Common.getValueByPath(fromObject, new String[] {"metadata", "model"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata", "output"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"dest"},
          batchJobDestinationFromMldev(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tRecvBatchJobDestination(
                      Common.getValueByPath(fromObject, new String[] {"metadata", "output"}))),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode batchJobFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"displayName"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"displayName"},
          Common.getValueByPath(fromObject, new String[] {"displayName"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"state"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"state"},
          Transformers.tJobState(Common.getValueByPath(fromObject, new String[] {"state"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"error"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"error"},
          Common.getValueByPath(fromObject, new String[] {"error"}));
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

    if (Common.getValueByPath(fromObject, new String[] {"model"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"model"},
          Common.getValueByPath(fromObject, new String[] {"model"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inputConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"src"},
          batchJobSourceFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"inputConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"outputConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"dest"},
          batchJobDestinationFromVertex(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tRecvBatchJobDestination(
                      Common.getValueByPath(fromObject, new String[] {"outputConfig"}))),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"completionStats"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"completionStats"},
          Common.getValueByPath(fromObject, new String[] {"completionStats"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"outputInfo"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"outputInfo"},
          Common.getValueByPath(fromObject, new String[] {"outputInfo"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode batchJobSourceFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"instancesFormat"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"format"},
          Common.getValueByPath(fromObject, new String[] {"instancesFormat"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"gcsSource", "uris"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"gcsUri"},
          Common.getValueByPath(fromObject, new String[] {"gcsSource", "uris"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"bigquerySource", "inputUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"bigqueryUri"},
          Common.getValueByPath(fromObject, new String[] {"bigquerySource", "inputUri"}));
    }

    if (Common.getValueByPath(
            fromObject, new String[] {"vertexMultimodalDatasetSource", "datasetName"})
        != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"vertexDatasetName"},
          Common.getValueByPath(
              fromObject, new String[] {"vertexMultimodalDatasetSource", "datasetName"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode batchJobSourceToMldev(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"format"}))) {
      throw new IllegalArgumentException(
          "format parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"gcsUri"}))) {
      throw new IllegalArgumentException(
          "gcsUri parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"bigqueryUri"}))) {
      throw new IllegalArgumentException(
          "bigqueryUri parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"fileName"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"fileName"},
          Common.getValueByPath(fromObject, new String[] {"fileName"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inlinedRequests"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"inlinedRequests"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(
            inlinedRequestToMldev(apiClient, JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"requests", "requests"}, result);
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"vertexDatasetName"}))) {
      throw new IllegalArgumentException(
          "vertexDatasetName parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode batchJobSourceToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"format"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"instancesFormat"},
          Common.getValueByPath(fromObject, new String[] {"format"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"gcsUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"gcsSource", "uris"},
          Common.getValueByPath(fromObject, new String[] {"gcsUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"bigqueryUri"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"bigquerySource", "inputUri"},
          Common.getValueByPath(fromObject, new String[] {"bigqueryUri"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"fileName"}))) {
      throw new IllegalArgumentException(
          "fileName parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"inlinedRequests"}))) {
      throw new IllegalArgumentException(
          "inlinedRequests parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"vertexDatasetName"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"vertexMultimodalDatasetSource", "datasetName"},
          Common.getValueByPath(fromObject, new String[] {"vertexDatasetName"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode cancelBatchJobParametersToMldev(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "name"},
          Transformers.tBatchJobName(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"name"})));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode cancelBatchJobParametersToVertex(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "name"},
          Transformers.tBatchJobName(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"name"})));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode candidateFromMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"content"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"content"},
          Common.getValueByPath(fromObject, new String[] {"content"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"citationMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"citationMetadata"},
          citationMetadataFromMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"citationMetadata"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"finishMessage"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"finishMessage"},
          Common.getValueByPath(fromObject, new String[] {"finishMessage"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"tokenCount"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"tokenCount"},
          Common.getValueByPath(fromObject, new String[] {"tokenCount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"finishReason"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"finishReason"},
          Common.getValueByPath(fromObject, new String[] {"finishReason"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"groundingMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"groundingMetadata"},
          Common.getValueByPath(fromObject, new String[] {"groundingMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"avgLogprobs"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"avgLogprobs"},
          Common.getValueByPath(fromObject, new String[] {"avgLogprobs"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"index"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"index"},
          Common.getValueByPath(fromObject, new String[] {"index"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"logprobsResult"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"logprobsResult"},
          Common.getValueByPath(fromObject, new String[] {"logprobsResult"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"safetyRatings"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"safetyRatings"},
          Common.getValueByPath(fromObject, new String[] {"safetyRatings"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"urlContextMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"urlContextMetadata"},
          Common.getValueByPath(fromObject, new String[] {"urlContextMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"continuationToken"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"continuationToken"},
          Common.getValueByPath(fromObject, new String[] {"continuationToken"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode citationMetadataFromMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"citationSources"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"citations"},
          Common.getValueByPath(fromObject, new String[] {"citationSources"}));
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
  ObjectNode createBatchJobConfigToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"displayName"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"batch", "displayName"},
          Common.getValueByPath(fromObject, new String[] {"displayName"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"dest"}))) {
      throw new IllegalArgumentException(
          "dest parameter is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"webhookConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"batch", "webhookConfig"},
          Common.getValueByPath(fromObject, new String[] {"webhookConfig"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createBatchJobConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"displayName"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"displayName"},
          Common.getValueByPath(fromObject, new String[] {"displayName"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"dest"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"outputConfig"},
          batchJobDestinationToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tBatchJobDestination(
                      Common.getValueByPath(fromObject, new String[] {"dest"}))),
              toObject));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"webhookConfig"}))) {
      throw new IllegalArgumentException(
          "webhookConfig parameter is only supported in Gemini Developer API mode, not in Gemini"
              + " Enterprise Agent Platform mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createBatchJobParametersToMldev(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"model"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "model"},
          Transformers.tModel(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"model"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"src"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"batch", "inputConfig"},
          batchJobSourceToMldev(
              apiClient,
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tBatchJobSource(
                      Common.getValueByPath(fromObject, new String[] {"src"}))),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          createBatchJobConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createBatchJobParametersToVertex(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"model"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"model"},
          Transformers.tModel(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"model"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"src"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"inputConfig"},
          batchJobSourceToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tBatchJobSource(
                      Common.getValueByPath(fromObject, new String[] {"src"}))),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          createBatchJobConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createEmbeddingsBatchJobConfigToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"displayName"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"batch", "displayName"},
          Common.getValueByPath(fromObject, new String[] {"displayName"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createEmbeddingsBatchJobParametersToMldev(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"model"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "model"},
          Transformers.tModel(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"model"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"src"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"batch", "inputConfig"},
          embeddingsBatchJobSourceToMldev(
              apiClient,
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"src"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          createEmbeddingsBatchJobConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode deleteBatchJobParametersToMldev(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "name"},
          Transformers.tBatchJobName(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"name"})));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode deleteBatchJobParametersToVertex(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "name"},
          Transformers.tBatchJobName(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"name"})));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode deleteResourceJobFromMldev(JsonNode fromObject, ObjectNode parentObject) {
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
  ObjectNode deleteResourceJobFromVertex(JsonNode fromObject, ObjectNode parentObject) {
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
  ObjectNode embedContentBatchToMldev(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"contents"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"requests[]", "request", "content"},
          Transformers.tContentsForEmbed(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"contents"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_self"},
          embedContentConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject));
      Common.moveValueByPath(toObject, ImmutableMap.of("requests[].*", "requests[].request.*"));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode embedContentConfigToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"taskType"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"requests[]", "taskType"},
          Common.getValueByPath(fromObject, new String[] {"taskType"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"title"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"requests[]", "title"},
          Common.getValueByPath(fromObject, new String[] {"title"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"outputDimensionality"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"requests[]", "outputDimensionality"},
          Common.getValueByPath(fromObject, new String[] {"outputDimensionality"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"mimeType"}))) {
      throw new IllegalArgumentException(
          "mimeType parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"autoTruncate"}))) {
      throw new IllegalArgumentException(
          "autoTruncate parameter is only supported in Gemini Enterprise Agent Platform mode, not"
              + " in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"documentOcr"}))) {
      throw new IllegalArgumentException(
          "documentOcr parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"audioTrackExtraction"}))) {
      throw new IllegalArgumentException(
          "audioTrackExtraction parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode embeddingsBatchJobSourceToMldev(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"fileName"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"file_name"},
          Common.getValueByPath(fromObject, new String[] {"fileName"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"inlinedRequests"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"requests"},
          embedContentBatchToMldev(
              apiClient,
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"inlinedRequests"})),
              toObject));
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
  ObjectNode functionCallingConfigToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"allowedFunctionNames"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"allowedFunctionNames"},
          Common.getValueByPath(fromObject, new String[] {"allowedFunctionNames"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"mode"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mode"},
          Common.getValueByPath(fromObject, new String[] {"mode"}));
    }

    if (!Common.isZero(
        Common.getValueByPath(fromObject, new String[] {"streamFunctionCallArguments"}))) {
      throw new IllegalArgumentException(
          "streamFunctionCallArguments parameter is only supported in Gemini Enterprise Agent"
              + " Platform mode, not in Gemini Developer API mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode generateContentConfigToMldev(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"systemInstruction"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"systemInstruction"},
          contentToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Transformers.tContent(
                      Common.getValueByPath(fromObject, new String[] {"systemInstruction"}))),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"temperature"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"temperature"},
          Common.getValueByPath(fromObject, new String[] {"temperature"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"topP"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"topP"},
          Common.getValueByPath(fromObject, new String[] {"topP"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"topK"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"topK"},
          Common.getValueByPath(fromObject, new String[] {"topK"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"candidateCount"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"candidateCount"},
          Common.getValueByPath(fromObject, new String[] {"candidateCount"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"maxOutputTokens"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"maxOutputTokens"},
          Common.getValueByPath(fromObject, new String[] {"maxOutputTokens"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"stopSequences"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"stopSequences"},
          Common.getValueByPath(fromObject, new String[] {"stopSequences"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseLogprobs"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseLogprobs"},
          Common.getValueByPath(fromObject, new String[] {"responseLogprobs"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"logprobs"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"logprobs"},
          Common.getValueByPath(fromObject, new String[] {"logprobs"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"presencePenalty"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"presencePenalty"},
          Common.getValueByPath(fromObject, new String[] {"presencePenalty"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"frequencyPenalty"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"frequencyPenalty"},
          Common.getValueByPath(fromObject, new String[] {"frequencyPenalty"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"seed"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"seed"},
          Common.getValueByPath(fromObject, new String[] {"seed"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseMimeType"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseMimeType"},
          Common.getValueByPath(fromObject, new String[] {"responseMimeType"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseSchema"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseSchema"},
          Transformers.tSchema(Common.getValueByPath(fromObject, new String[] {"responseSchema"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseJsonSchema"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseJsonSchema"},
          Transformers.tJsonSchema(
              Common.getValueByPath(fromObject, new String[] {"responseJsonSchema"})));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"routingConfig"}))) {
      throw new IllegalArgumentException(
          "routingConfig parameter is only supported in Gemini Enterprise Agent Platform mode, not"
              + " in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"modelSelectionConfig"}))) {
      throw new IllegalArgumentException(
          "modelSelectionConfig parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"safetySettings"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"safetySettings"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(safetySettingToMldev(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(parentObject, new String[] {"safetySettings"}, result);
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
      Common.setValueByPathInternal(parentObject, new String[] {"tools"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"toolConfig"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"toolConfig"},
          toolConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"toolConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"labels"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"labels"},
          Common.getValueByPath(fromObject, new String[] {"labels"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"cachedContent"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"cachedContent"},
          Transformers.tCachedContentName(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"cachedContent"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseModalities"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseModalities"},
          Common.getValueByPath(fromObject, new String[] {"responseModalities"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"mediaResolution"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"mediaResolution"},
          Common.getValueByPath(fromObject, new String[] {"mediaResolution"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"speechConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"speechConfig"},
          Transformers.tSpeechConfig(
              Common.getValueByPath(fromObject, new String[] {"speechConfig"})));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"audioTimestamp"}))) {
      throw new IllegalArgumentException(
          "audioTimestamp parameter is only supported in Gemini Enterprise Agent Platform mode, not"
              + " in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"thinkingConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"thinkingConfig"},
          Common.getValueByPath(fromObject, new String[] {"thinkingConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"imageConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"imageConfig"},
          imageConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"imageConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"enableEnhancedCivicAnswers"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"enableEnhancedCivicAnswers"},
          Common.getValueByPath(fromObject, new String[] {"enableEnhancedCivicAnswers"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"modelArmorConfig"}))) {
      throw new IllegalArgumentException(
          "modelArmorConfig parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"serviceTier"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"serviceTier"},
          Common.getValueByPath(fromObject, new String[] {"serviceTier"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"audioTranscriptionConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"audioTranscriptionConfig"},
          Common.getValueByPath(fromObject, new String[] {"audioTranscriptionConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"continuationToken"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"continuationToken"},
          Common.getValueByPath(fromObject, new String[] {"continuationToken"}));
    }

    if (!Common.isZero(
        Common.getValueByPath(fromObject, new String[] {"generationOutputConfig"}))) {
      throw new IllegalArgumentException(
          "generationOutputConfig parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"store"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"store"},
          Common.getValueByPath(fromObject, new String[] {"store"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"cacheControl"}) != null) {
      Common.setValueByPathInternal(
          parentObject,
          new String[] {"cacheControl"},
          Common.getValueByPath(fromObject, new String[] {"cacheControl"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode generateContentResponseFromMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"sdkHttpResponse"},
          Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"candidates"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"candidates"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(candidateFromMldev(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"candidates"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"modelVersion"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"modelVersion"},
          Common.getValueByPath(fromObject, new String[] {"modelVersion"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"promptFeedback"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"promptFeedback"},
          Common.getValueByPath(fromObject, new String[] {"promptFeedback"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"responseId"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"responseId"},
          Common.getValueByPath(fromObject, new String[] {"responseId"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"usageMetadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"usageMetadata"},
          Common.getValueByPath(fromObject, new String[] {"usageMetadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"modelStatus"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"modelStatus"},
          Common.getValueByPath(fromObject, new String[] {"modelStatus"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode getBatchJobParametersToMldev(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "name"},
          Transformers.tBatchJobName(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"name"})));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode getBatchJobParametersToVertex(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"_url", "name"},
          Transformers.tBatchJobName(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"name"})));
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
  ObjectNode imageConfigToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"aspectRatio"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"aspectRatio"},
          Common.getValueByPath(fromObject, new String[] {"aspectRatio"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"imageSize"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"imageSize"},
          Common.getValueByPath(fromObject, new String[] {"imageSize"}));
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"personGeneration"}))) {
      throw new IllegalArgumentException(
          "personGeneration parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"prominentPeople"}))) {
      throw new IllegalArgumentException(
          "prominentPeople parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"outputMimeType"}))) {
      throw new IllegalArgumentException(
          "outputMimeType parameter is only supported in Gemini Enterprise Agent Platform mode, not"
              + " in Gemini Developer API mode.");
    }

    if (!Common.isZero(
        Common.getValueByPath(fromObject, new String[] {"outputCompressionQuality"}))) {
      throw new IllegalArgumentException(
          "outputCompressionQuality parameter is only supported in Gemini Enterprise Agent Platform"
              + " mode, not in Gemini Developer API mode.");
    }

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"imageOutputOptions"}))) {
      throw new IllegalArgumentException(
          "imageOutputOptions parameter is only supported in Gemini Enterprise Agent Platform mode,"
              + " not in Gemini Developer API mode.");
    }

    if (Common.getValueByPath(fromObject, new String[] {"background"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"background"},
          Common.getValueByPath(fromObject, new String[] {"background"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"task"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"task"},
          Common.getValueByPath(fromObject, new String[] {"task"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode inlinedRequestToMldev(
      ApiClient apiClient, JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"model"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"request", "model"},
          Transformers.tModel(
              this.apiClient, Common.getValueByPath(fromObject, new String[] {"model"})));
    }

    if (Common.getValueByPath(fromObject, new String[] {"contents"}) != null) {
      ArrayNode keyArray =
          (ArrayNode)
              Transformers.tContents(Common.getValueByPath(fromObject, new String[] {"contents"}));
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(contentToMldev(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"request", "contents"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"metadata"},
          Common.getValueByPath(fromObject, new String[] {"metadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"request", "generationConfig"},
          generateContentConfigToMldev(
              apiClient,
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              (ObjectNode)
                  Common.getValueByPath(
                      toObject,
                      new String[] {"request"},
                      (new ObjectMapper()).createObjectNode())));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode inlinedResponseFromMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"response"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"response"},
          generateContentResponseFromMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"response"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"metadata"},
          Common.getValueByPath(fromObject, new String[] {"metadata"}));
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
  ObjectNode listBatchJobsConfigToMldev(JsonNode fromObject, ObjectNode parentObject) {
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

    if (!Common.isZero(Common.getValueByPath(fromObject, new String[] {"filter"}))) {
      throw new IllegalArgumentException(
          "filter parameter is only supported in Gemini Enterprise Agent Platform mode, not in"
              + " Gemini Developer API mode.");
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode listBatchJobsConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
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
  ObjectNode listBatchJobsParametersToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          listBatchJobsConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode listBatchJobsParametersToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          listBatchJobsConfigToVertex(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode listBatchJobsResponseFromMldev(JsonNode fromObject, ObjectNode parentObject) {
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

    if (Common.getValueByPath(fromObject, new String[] {"operations"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"operations"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(batchJobFromMldev(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"batchJobs"}, result);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode listBatchJobsResponseFromVertex(JsonNode fromObject, ObjectNode parentObject) {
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

    if (Common.getValueByPath(fromObject, new String[] {"batchPredictionJobs"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"batchPredictionJobs"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(batchJobFromVertex(JsonSerializable.toJsonNodeInternal(item), toObject));
      }
      Common.setValueByPathInternal(toObject, new String[] {"batchJobs"}, result);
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
  ObjectNode toolConfigToMldev(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"retrievalConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"retrievalConfig"},
          Common.getValueByPath(fromObject, new String[] {"retrievalConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"functionCallingConfig"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"functionCallingConfig"},
          functionCallingConfigToMldev(
              JsonSerializable.toJsonNodeInternal(
                  Common.getValueByPath(fromObject, new String[] {"functionCallingConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"includeServerSideToolInvocations"})
        != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"includeServerSideToolInvocations"},
          Common.getValueByPath(fromObject, new String[] {"includeServerSideToolInvocations"}));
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
  ObjectNode vertexMultimodalDatasetDestinationFromVertex(
      JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"bigqueryDestination", "outputUri"})
        != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"bigqueryDestination"},
          Common.getValueByPath(fromObject, new String[] {"bigqueryDestination", "outputUri"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"displayName"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"displayName"},
          Common.getValueByPath(fromObject, new String[] {"displayName"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode vertexMultimodalDatasetDestinationToVertex(
      JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"bigqueryDestination"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"bigqueryDestination", "outputUri"},
          Common.getValueByPath(fromObject, new String[] {"bigqueryDestination"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"displayName"}) != null) {
      Common.setValueByPathInternal(
          toObject,
          new String[] {"displayName"},
          Common.getValueByPath(fromObject, new String[] {"displayName"}));
    }

    return toObject;
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateCreate(
      String model, BatchJobSource src, CreateBatchJobConfig config) {

    CreateBatchJobParameters.Builder parameterBuilder = CreateBatchJobParameters.builder();

    if (!Common.isZero(model)) {
      parameterBuilder.model(model);
    }
    if (!Common.isZero(src)) {
      parameterBuilder.src(src);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = createBatchJobParametersToVertex(this.apiClient, parameterNode, null);
      path = Common.formatMap("batchPredictionJobs", body.get("_url"));
    } else {
      body = createBatchJobParametersToMldev(this.apiClient, parameterNode, null);
      if (body.get("_url") != null) {
        path = Common.formatMap("{model}:batchGenerateContent", body.get("_url"));
      } else {
        path = "{model}:batchGenerateContent";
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
  BatchJob processResponseForPrivateCreate(ApiResponse response, CreateBatchJobConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = batchJobFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      responseNode = batchJobFromMldev(responseNode, null);
    }

    return JsonSerializable.fromJsonNode(responseNode, BatchJob.class);
  }

  BatchJob privateCreate(String model, BatchJobSource src, CreateBatchJobConfig config) {
    BuiltRequest builtRequest = buildRequestForPrivateCreate(model, src, config);

    try (ApiResponse response =
        this.apiClient.request(
            "post", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateCreate(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateCreateEmbeddings(
      String model, EmbeddingsBatchJobSource src, CreateEmbeddingsBatchJobConfig config) {

    CreateEmbeddingsBatchJobParameters.Builder parameterBuilder =
        CreateEmbeddingsBatchJobParameters.builder();

    if (!Common.isZero(model)) {
      parameterBuilder.model(model);
    }
    if (!Common.isZero(src)) {
      parameterBuilder.src(src);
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
      body = createEmbeddingsBatchJobParametersToMldev(this.apiClient, parameterNode, null);
      if (body.get("_url") != null) {
        path = Common.formatMap("{model}:asyncBatchEmbedContent", body.get("_url"));
      } else {
        path = "{model}:asyncBatchEmbedContent";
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
  BatchJob processResponseForPrivateCreateEmbeddings(
      ApiResponse response, CreateEmbeddingsBatchJobConfig config) {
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
      responseNode = batchJobFromMldev(responseNode, null);
    }

    return JsonSerializable.fromJsonNode(responseNode, BatchJob.class);
  }

  BatchJob privateCreateEmbeddings(
      String model, EmbeddingsBatchJobSource src, CreateEmbeddingsBatchJobConfig config) {
    BuiltRequest builtRequest = buildRequestForPrivateCreateEmbeddings(model, src, config);

    try (ApiResponse response =
        this.apiClient.request(
            "post", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateCreateEmbeddings(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForGet(String name, GetBatchJobConfig config) {

    GetBatchJobParameters.Builder parameterBuilder = GetBatchJobParameters.builder();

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
      body = getBatchJobParametersToVertex(this.apiClient, parameterNode, null);
      path = Common.formatMap("batchPredictionJobs/{name}", body.get("_url"));
    } else {
      body = getBatchJobParametersToMldev(this.apiClient, parameterNode, null);
      if (body.get("_url") != null) {
        path = Common.formatMap("batches/{name}", body.get("_url"));
      } else {
        path = "batches/{name}";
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
  BatchJob processResponseForGet(ApiResponse response, GetBatchJobConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = batchJobFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      responseNode = batchJobFromMldev(responseNode, null);
    }

    return JsonSerializable.fromJsonNode(responseNode, BatchJob.class);
  }

  /**
   * Gets a batch job resource.
   *
   * @param name A fully-qualified BatchJob resource name or ID. Example:
   *     "projects/.../locations/.../batchPredictionJobs/456" or "456" when project and location are
   *     initialized in the Gemini platform client. Or "batches/abc" using the Gemini Developer AI
   *     client.
   * @param config A {@link GetBatchJobConfig} for configuring the get request.
   * @return A {@link BatchJob} object that contains the info of the batch job.
   */
  public BatchJob get(String name, GetBatchJobConfig config) {
    BuiltRequest builtRequest = buildRequestForGet(name, config);

    try (ApiResponse response =
        this.apiClient.request(
            "get", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForGet(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForCancel(String name, CancelBatchJobConfig config) {

    CancelBatchJobParameters.Builder parameterBuilder = CancelBatchJobParameters.builder();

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
      body = cancelBatchJobParametersToVertex(this.apiClient, parameterNode, null);
      path = Common.formatMap("batchPredictionJobs/{name}:cancel", body.get("_url"));
    } else {
      body = cancelBatchJobParametersToMldev(this.apiClient, parameterNode, null);
      if (body.get("_url") != null) {
        path = Common.formatMap("batches/{name}:cancel", body.get("_url"));
      } else {
        path = "batches/{name}:cancel";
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

  /**
   * Cancels a batch job resource.
   *
   * @param name A fully-qualified BatchJob resource name or ID. Example:
   *     "projects/.../locations/.../batchPredictionJobs/456" or "456" when project and location are
   *     initialized in the Vertex AI client. Or "batches/abc" using the Gemini Developer AI client.
   * @param config A {@link CancelBatchJobConfig} for configuring the cancel request.
   */
  public void cancel(String name, CancelBatchJobConfig config) {
    BuiltRequest builtRequest = buildRequestForCancel(name, config);

    try (ApiResponse response =
        this.apiClient.request(
            "post", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return;
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateList(ListBatchJobsConfig config) {

    ListBatchJobsParameters.Builder parameterBuilder = ListBatchJobsParameters.builder();

    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = listBatchJobsParametersToVertex(parameterNode, null);
      path = Common.formatMap("batchPredictionJobs", body.get("_url"));
    } else {
      body = listBatchJobsParametersToMldev(parameterNode, null);
      if (body.get("_url") != null) {
        path = Common.formatMap("batches", body.get("_url"));
      } else {
        path = "batches";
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
  ListBatchJobsResponse processResponseForPrivateList(
      ApiResponse response, ListBatchJobsConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = listBatchJobsResponseFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      responseNode = listBatchJobsResponseFromMldev(responseNode, null);
    }

    ListBatchJobsResponse sdkResponse =
        JsonSerializable.fromJsonNode(responseNode, ListBatchJobsResponse.class);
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

  ListBatchJobsResponse privateList(ListBatchJobsConfig config) {
    BuiltRequest builtRequest = buildRequestForPrivateList(config);

    try (ApiResponse response =
        this.apiClient.request(
            "get", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateList(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForDelete(String name, DeleteBatchJobConfig config) {

    DeleteBatchJobParameters.Builder parameterBuilder = DeleteBatchJobParameters.builder();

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
      body = deleteBatchJobParametersToVertex(this.apiClient, parameterNode, null);
      path = Common.formatMap("batchPredictionJobs/{name}", body.get("_url"));
    } else {
      body = deleteBatchJobParametersToMldev(this.apiClient, parameterNode, null);
      if (body.get("_url") != null) {
        path = Common.formatMap("batches/{name}", body.get("_url"));
      } else {
        path = "batches/{name}";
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
  DeleteResourceJob processResponseForDelete(ApiResponse response, DeleteBatchJobConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = deleteResourceJobFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      responseNode = deleteResourceJobFromMldev(responseNode, null);
    }

    DeleteResourceJob sdkResponse =
        JsonSerializable.fromJsonNode(responseNode, DeleteResourceJob.class);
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
   * Deletes a batch job resource.
   *
   * @param name A fully-qualified BatchJob resource name or ID. Example:
   *     "projects/.../locations/.../batchPredictionJobs/456" or "456" when project and location are
   *     initialized in the Gemini platform client. Or "batches/abc" using the Gemini Developer AI
   *     client.
   * @param config A {@link DeleteBatchJobConfig} for configuring the delete request.
   */
  public DeleteResourceJob delete(String name, DeleteBatchJobConfig config) {
    BuiltRequest builtRequest = buildRequestForDelete(name, config);

    try (ApiResponse response =
        this.apiClient.request(
            "delete", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForDelete(response, config);
    }
  }

  /**
   * Makes an API request to list the available batch jobs.
   *
   * @param config A {@link ListBatchJobsConfig} for configuring the list request.
   * @return A {@link Pager} object that contains the list of batch jobs. The pager is an iterable
   *     and automatically queries the next page once the current page is exhausted.
   */
  @SuppressWarnings("PatternMatchingInstanceof")
  public Pager<BatchJob> list(ListBatchJobsConfig config) {
    if (config == null) {
      config = ListBatchJobsConfig.builder().build();
    }
    Function<JsonSerializable, Object> request =
        requestConfig -> {
          if (!(requestConfig instanceof ListBatchJobsConfig)) {
            throw new GenAiIOException(
                "Internal error: Pager expected ListBatchJobsConfig but received "
                    + requestConfig.getClass().getName());
          }
          return this.privateList((ListBatchJobsConfig) requestConfig);
        };
    return new Pager<>(
        Pager.PagedItem.BATCH_JOBS,
        request,
        (ObjectNode) JsonSerializable.toJsonNode(config),
        JsonSerializable.toJsonNode(privateList(config)));
  }

  /**
   * Makes an API request to create the batch job.
   *
   * @param model the name of the GenAI model to use for generation
   * @param src The {@link BatchJobSource} of the batch job.
   * @param config The configuration {@link CreateBatchJobConfig} for the batch job.
   * @return A BatchJob.
   */
  public BatchJob create(String model, BatchJobSource src, CreateBatchJobConfig config) {
    if (this.apiClient.vertexAI()) {
      int mldevSources = 0;
      if (src.inlinedRequests().isPresent()) {
        mldevSources++;
      }
      if (src.fileName().isPresent()) {
        mldevSources++;
      }
      int vertexSources = 0;
      if (src.gcsUri().isPresent()) {
        vertexSources++;
      }
      if (src.bigqueryUri().isPresent()) {
        vertexSources++;
      }
      if (src.vertexDatasetName().isPresent()) {
        vertexSources++;
      }
      if (mldevSources > 0 || vertexSources != 1) {
        throw new GenAiIOException(
            "Exactly one of `gcs_uri` or `bigquery_uri`, or `vertex_dataset_name` must be set,"
                + " other sources are not supported in Gemini Enterprise Agent Platform.");
      }
    } else {
      if (src.fileName().isPresent() && src.inlinedRequests().isPresent()) {
        throw new GenAiIOException("Only one of fileName and InlinedRequests can be set.");
      }
      if (!src.fileName().isPresent() && !src.inlinedRequests().isPresent()) {
        throw new GenAiIOException("one of fileName and InlinedRequests must be set.");
      }
    }
    return this.privateCreate(model, src, config);
  }

  /**
   * Makes an API request to create the batch embeddings job.
   *
   * <p>This method is experimental.
   *
   * @param model the name of the GenAI model to use for generation
   * @param src The {@link EmbeddingsBatchJobSource} of the batch job.
   * @param config The configuration {@link CreateEmbeddingsBatchJobConfig} for the batch job.
   * @return A BatchJob.
   */
  public BatchJob createEmbeddings(
      String model, EmbeddingsBatchJobSource src, CreateEmbeddingsBatchJobConfig config) {
    if (this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "Gemini Enterprise Agent Platform (previously known as Vertex AI) does not support"
              + " batches.createEmbeddings.");
    }
    return this.privateCreateEmbeddings(model, src, config);
  }
}
