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

package com.google.genai.examples;

import com.google.common.collect.ImmutableMap;
import com.google.genai.Client;
import com.google.genai.gaos.models.decisions.Answer;
import com.google.genai.gaos.models.decisions.BlockReason;
import com.google.genai.gaos.models.decisions.ChoiceAnswer;
import com.google.genai.gaos.models.decisions.ChoiceQuestion;
import com.google.genai.gaos.models.decisions.ChoiceQuestionInstructions;
import com.google.genai.gaos.models.decisions.CreateDecisionRequest;
import com.google.genai.gaos.models.decisions.CreateDecisionResponse;
import com.google.genai.gaos.models.decisions.DecisionInputContent;
import com.google.genai.gaos.models.decisions.Input;
import com.google.genai.gaos.models.decisions.NoulAnswer;
import com.google.genai.gaos.models.decisions.NoulCriteria;
import com.google.genai.gaos.models.decisions.NoulQuestion;
import com.google.genai.gaos.models.decisions.NoulQuestionInstructions;
import com.google.genai.gaos.models.decisions.Question;
import com.google.genai.gaos.models.decisions.ScoreAnswer;
import com.google.genai.gaos.models.decisions.ScoreQuestion;
import com.google.genai.gaos.models.decisions.ScoreQuestionInstructions;
import com.google.genai.gaos.models.decisions.UnknownAnswer;
import com.google.genai.gaos.models.interactions.CreateModelInteraction;
import com.google.genai.gaos.models.interactions.Interaction;
import com.google.genai.gaos.models.interactions.InteractionsInput;
import com.google.genai.gaos.models.interactions.ModalityTokens;
import com.google.genai.gaos.models.interactions.Model;
import com.google.genai.gaos.models.interactions.ResponseModality;
import com.google.genai.gaos.models.interactions.TextContent;
import com.google.genai.gaos.models.operations.CreateInteractionRequest;
import com.google.genai.gaos.models.operations.CreateInteractionRequestBody;
import com.google.genai.gaos.utils.Globals;
import com.google.genai.gaos.utils.SerializedBody;
import com.google.genai.gaos.utils.Utils;
import com.google.genai.gaos.utils.transport.HttpBody;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * GraalVM native-image smoke verification entrypoint.
 *
 * <p>Always runs offline reflection round-trips across core SDK types, the Decisions API, and the
 * Interactions API. When API credentials are configured in the environment, also runs a live {@code
 * generateContent} request to verify HTTP, TLS, and authentication reflection.
 */
public final class NativeImageSmoke {

  public static void main(String[] args) throws Exception {
    verifyCoreTypesOffline();
    verifyDecisionsOffline();
    verifyInteractionsOffline();
    verifyLiveGenerateContentIfConfigured(args);
    System.out.println("NATIVE_IMAGE_SMOKE_PASSED");
  }

  private static void verifyCoreTypesOffline() {
    GenerateContentConfig config =
        GenerateContentConfig.builder()
            .temperature(0.2f)
            .systemInstruction(Content.fromParts(Part.fromText("Be concise.")))
            .build();
    String configJson = config.toJson();
    GenerateContentConfig roundTripped = GenerateContentConfig.fromJson(configJson);
    if (!roundTripped.temperature().isPresent() || !roundTripped.systemInstruction().isPresent()) {
      throw new IllegalStateException("Core GenerateContentConfig round-trip failed.");
    }

    String responseJson =
        "{\"candidates\":[{\"content\":{\"role\":\"model\",\"parts\":[{\"text\":\"ok\"}]},"
            + "\"finishReason\":\"STOP\"}]}";
    GenerateContentResponse response = GenerateContentResponse.fromJson(responseJson);
    if (!Objects.equals(response.text(), "ok")) {
      throw new IllegalStateException("Core GenerateContentResponse round-trip failed.");
    }
  }

  private static void verifyDecisionsOffline() throws Exception {
    Map<String, Question> questions = new LinkedHashMap<>();
    questions.put(
        "q_choice",
        ChoiceQuestion.builder()
            .criteria(ImmutableMap.of("yes", "Matches", "no", "Does not match"))
            .instructions(ChoiceQuestionInstructions.of("Pick yes or no."))
            .build());
    questions.put(
        "q_noul",
        NoulQuestion.builder()
            .criteria(NoulCriteria.builder().trueDescription("Yes").falseDescription("No").build())
            .instructions(NoulQuestionInstructions.of("Is this relevant?"))
            .build());
    questions.put(
        "q_score",
        ScoreQuestion.builder()
            .criteria(Arrays.asList("Low", "High"))
            .instructions(ScoreQuestionInstructions.of("Score relevance."))
            .build());

    CreateDecisionRequest body =
        CreateDecisionRequest.builder()
            .model(Constants.GEMINI_MODEL_NAME)
            .input(
                Input.of(
                    Collections.<DecisionInputContent>singletonList(
                        TextContent.builder().text("hello world").build())))
            .questions(questions)
            .build();

    com.google.genai.gaos.models.operations.CreateDecisionRequest opReq =
        com.google.genai.gaos.models.operations.CreateDecisionRequest.builder()
            .apiVersion("v1beta")
            .body(body)
            .build();

    String url =
        Utils.generateURL(
            com.google.genai.gaos.models.operations.CreateDecisionRequest.class,
            "https://example.invalid",
            "/{api_version}/decisions",
            opReq,
            new Globals());
    if (!url.endsWith("/v1beta/decisions")) {
      throw new IllegalStateException("Unexpected Decisions URL: " + url);
    }

    SerializedBody serialized = Utils.serializeRequestBody(opReq, "body", "json", false);
    String requestJson = readUtf8(serialized.body());
    if (!requestJson.contains("\"type\":\"choice\"")
        || !requestJson.contains("\"type\":\"noul\"")
        || !requestJson.contains("\"type\":\"score\"")
        || !requestJson.contains("\"type\":\"text\"")) {
      throw new IllegalStateException("Unexpected Decisions request JSON: " + requestJson);
    }

    String responseJson =
        "{"
            + "\"id\":\"dec-smoke-1\","
            + "\"answers\":{"
            + "  \"q_choice\":{\"type\":\"choice\",\"choice\":\"yes\",\"confidence\":0.99},"
            + "  \"q_noul\":{\"type\":\"noul\",\"noul\":0.95,\"confidence\":0.95},"
            + "  \"q_score\":{\"type\":\"score\",\"score\":0.85,\"confidence\":0.85},"
            + "  \"q_unknown\":{\"type\":\"future_kind\",\"extra\":1}"
            + "},"
            + "\"prompt_feedback\":{\"block_reason\":\"safety\","
            + "\"block_reason_message\":\"blocked\"},"
            + "\"usage\":{\"total_input_tokens\":42,\"total_output_tokens\":0,"
            + "\"total_tokens\":42,"
            + "\"input_tokens_by_modality\":[{\"modality\":\"text\",\"tokens\":40}]}"
            + "}";
    CreateDecisionResponse response =
        Utils.mapper().readValue(responseJson, CreateDecisionResponse.class);
    Map<String, Answer> answers = response.answers().orElse(Collections.<String, Answer>emptyMap());
    if (!(answers.get("q_choice") instanceof ChoiceAnswer)
        || !(answers.get("q_noul") instanceof NoulAnswer)
        || !(answers.get("q_score") instanceof ScoreAnswer)
        || !(answers.get("q_unknown") instanceof UnknownAnswer)) {
      throw new IllegalStateException("Unexpected Decisions answers: " + answers);
    }
    if (!response.promptFeedback().isPresent()
        || !Objects.equals(
            response.promptFeedback().get().blockReason().orElse(null), BlockReason.SAFETY)) {
      throw new IllegalStateException("Unexpected Decisions prompt_feedback.");
    }
    List<ModalityTokens> modalityTokens =
        response
            .usage()
            .flatMap(u -> u.inputTokensByModality())
            .orElse(Collections.<ModalityTokens>emptyList());
    if (modalityTokens.size() != 1
        || !Objects.equals(modalityTokens.get(0).modality().orElse(null), ResponseModality.TEXT)
        || !Objects.equals(modalityTokens.get(0).tokens().orElse(null), 40)) {
      throw new IllegalStateException("Unexpected Decisions usage: " + response.usage());
    }
  }

  private static void verifyInteractionsOffline() throws Exception {
    CreateModelInteraction modelInteraction =
        CreateModelInteraction.builder()
            .model(Model.of(Constants.GEMINI_MODEL_NAME))
            .input(InteractionsInput.of("hello"))
            .build();
    CreateInteractionRequest opReq =
        CreateInteractionRequest.builder()
            .apiVersion("v1beta")
            .body(CreateInteractionRequestBody.of(modelInteraction))
            .build();
    String url =
        Utils.generateURL(
            CreateInteractionRequest.class,
            "https://example.invalid",
            "/{api_version}/interactions",
            opReq,
            new Globals());
    if (!url.endsWith("/v1beta/interactions")) {
      throw new IllegalStateException("Unexpected Interactions URL: " + url);
    }
    SerializedBody serialized = Utils.serializeRequestBody(opReq, "body", "json", false);
    String requestJson = readUtf8(serialized.body());
    if (!requestJson.contains("\"input\":\"hello\"")) {
      throw new IllegalStateException("Unexpected Interactions request JSON: " + requestJson);
    }

    String interactionJson =
        "{\"id\":\"int-smoke-1\",\"status\":\"completed\","
            + "\"outputs\":[{\"type\":\"text\",\"text\":\"hi\"}]}";
    Interaction interaction = Utils.mapper().readValue(interactionJson, Interaction.class);
    if (!Objects.equals(interaction.id().orElse(null), "int-smoke-1")) {
      throw new IllegalStateException("Unexpected Interaction ID: " + interaction.id());
    }
  }

  private static String readUtf8(HttpBody body) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] buf = new byte[1024];
    try (InputStream in = body.stream()) {
      int read;
      while ((read = in.read(buf)) != -1) {
        out.write(buf, 0, read);
      }
    }
    return new String(out.toByteArray(), StandardCharsets.UTF_8);
  }

  private static void verifyLiveGenerateContentIfConfigured(String[] args) {
    if (!hasLiveCredentials()) {
      System.out.println("Skipping live generateContent check (no API credentials configured).");
      return;
    }
    String modelId = args.length > 0 ? args[0] : Constants.GEMINI_MODEL_NAME;
    try (Client client = new Client()) {
      GenerateContentResponse response =
          client.models.generateContent(modelId, "Reply with the single word ok.", null);
      String text = response.text();
      if (text == null || text.trim().isEmpty()) {
        throw new IllegalStateException("Empty live generateContent response.");
      }
      System.out.println("Live generateContent succeeded: " + text.trim());
    }
  }

  private static boolean hasLiveCredentials() {
    List<String> keyVars = Arrays.asList("GOOGLE_API_KEY", "GEMINI_API_KEY");
    for (String varName : keyVars) {
      String value = System.getenv(varName);
      if (value != null && !value.trim().isEmpty()) {
        return true;
      }
    }
    return Boolean.parseBoolean(System.getenv("GOOGLE_GENAI_USE_VERTEXAI"))
        || Boolean.parseBoolean(System.getenv("GOOGLE_GENAI_USE_ENTERPRISE"));
  }

  private NativeImageSmoke() {}
}
