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

package com.google.genai.gaos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
import com.google.genai.gaos.models.decisions.DecisionInstructionContent;
import com.google.genai.gaos.models.decisions.Input;
import com.google.genai.gaos.models.decisions.NoulAnswer;
import com.google.genai.gaos.models.decisions.NoulCriteria;
import com.google.genai.gaos.models.decisions.NoulQuestion;
import com.google.genai.gaos.models.decisions.NoulQuestionInstructions;
import com.google.genai.gaos.models.decisions.PromptFeedback;
import com.google.genai.gaos.models.decisions.Question;
import com.google.genai.gaos.models.decisions.ScoreAnswer;
import com.google.genai.gaos.models.decisions.ScoreQuestion;
import com.google.genai.gaos.models.decisions.ScoreQuestionInstructions;
import com.google.genai.gaos.models.decisions.UnknownAnswer;
import com.google.genai.gaos.models.decisions.UnknownDecisionInputContent;
import com.google.genai.gaos.models.decisions.UnknownDecisionInstructionContent;
import com.google.genai.gaos.models.decisions.UnknownQuestion;
import com.google.genai.gaos.models.errors.GaosApiException;
import com.google.genai.gaos.models.interactions.Annotation;
import com.google.genai.gaos.models.interactions.AudioContent;
import com.google.genai.gaos.models.interactions.AudioContentMimeType;
import com.google.genai.gaos.models.interactions.AudioProcessing;
import com.google.genai.gaos.models.interactions.AudioProcessingEnum;
import com.google.genai.gaos.models.interactions.DocumentContent;
import com.google.genai.gaos.models.interactions.DocumentContentMimeType;
import com.google.genai.gaos.models.interactions.DocumentMediaProcessing;
import com.google.genai.gaos.models.interactions.DocumentProcessing;
import com.google.genai.gaos.models.interactions.DocumentProcessingEnum;
import com.google.genai.gaos.models.interactions.DocumentStaticMediaProcessing;
import com.google.genai.gaos.models.interactions.FileCitation;
import com.google.genai.gaos.models.interactions.ImageContent;
import com.google.genai.gaos.models.interactions.ImageContentMimeType;
import com.google.genai.gaos.models.interactions.MediaProcessing;
import com.google.genai.gaos.models.interactions.MediaResolution;
import com.google.genai.gaos.models.interactions.ModalityTokens;
import com.google.genai.gaos.models.interactions.PageProcessingOptions;
import com.google.genai.gaos.models.interactions.PageProcessingOptionsContentLayer;
import com.google.genai.gaos.models.interactions.Processing;
import com.google.genai.gaos.models.interactions.ProcessingEnum;
import com.google.genai.gaos.models.interactions.ResponseModality;
import com.google.genai.gaos.models.interactions.SpreadsheetProcessingOptions;
import com.google.genai.gaos.models.interactions.SpreadsheetProcessingOptionsContentLayer;
import com.google.genai.gaos.models.interactions.StaticMediaProcessing;
import com.google.genai.gaos.models.interactions.StaticMediaProcessingContentLayer;
import com.google.genai.gaos.models.interactions.TextContent;
import com.google.genai.gaos.models.interactions.URLCitation;
import com.google.genai.gaos.models.interactions.VideoContent;
import com.google.genai.gaos.models.interactions.VideoContentMimeType;
import com.google.genai.gaos.utils.JSON;
import com.google.genai.types.ClientOptions;
import com.google.genai.types.HttpOptions;
import com.google.genai.types.HttpRetryOptions;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import org.junit.jupiter.api.Test;

public final class DecisionsTest {

  private static final MediaType JSON_MEDIA_TYPE = MediaType.get("application/json");

  private static Client makeClient(Interceptor fake) {
    return makeClient(fake, null);
  }

  private static Client makeClient(Interceptor fake, ScheduledExecutorService scheduler) {
    Client.Builder builder =
        Client.builder()
            .apiKey("test-key")
            .vertexAI(false)
            .httpOptions(
                HttpOptions.builder()
                    .apiVersion("v1beta")
                    .retryOptions(HttpRetryOptions.builder().attempts(1).build())
                    .build())
            .clientOptions(
                ClientOptions.builder()
                    .customHttpClient(new OkHttpClient.Builder().addInterceptor(fake).build())
                    .build());
    if (scheduler != null) {
      builder.asyncRetryScheduler(scheduler);
    }
    return builder.build();
  }

  private static Interceptor respondingInterceptor(
      final int statusCode,
      final String responseJson,
      final AtomicReference<Request> capturedRequest,
      final AtomicReference<String> capturedBody) {
    return new Interceptor() {
      @Override
      public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        capturedRequest.set(request);
        if (request.body() != null) {
          Buffer buffer = new Buffer();
          request.body().writeTo(buffer);
          capturedBody.set(buffer.readUtf8());
        }
        return new Response.Builder()
            .request(request)
            .protocol(Protocol.HTTP_1_1)
            .code(statusCode)
            .message(statusCode == 200 ? "OK" : "Error")
            .header("Content-Type", "application/json")
            .body(ResponseBody.create(responseJson, JSON_MEDIA_TYPE))
            .build();
      }
    };
  }

  private static CreateDecisionRequest sampleRequest() {
    TextContent textBlock =
        TextContent.builder()
            .text("Customer asks for a refund after double billing.")
            .annotations(
                Arrays.<Annotation>asList(
                    URLCitation.builder()
                        .title("Billing Policy")
                        .url("https://example.com/policy")
                        .build(),
                    FileCitation.builder().fileName("billing-policy.pdf").pageNumber(2).build()))
            .build();
    ImageContent imageBlock =
        ImageContent.builder()
            .mimeType(ImageContentMimeType.IMAGE_PNG)
            .resolution(MediaResolution.HIGH)
            .uri("https://example.com/receipt.png")
            .build();
    AudioContent audioBlock =
        AudioContent.builder()
            .mimeType(AudioContentMimeType.AUDIO_WAV)
            .processing(AudioProcessing.of(AudioProcessingEnum.STATIC))
            .uri("https://example.com/call.wav")
            .build();
    VideoContent videoBlock =
        VideoContent.builder()
            .mimeType(VideoContentMimeType.VIDEO_MP4)
            .processing(
                Processing.of(
                    MediaProcessing.of(
                        StaticMediaProcessing.builder()
                            .contentLayers(
                                Collections.singletonList(StaticMediaProcessingContentLayer.FRAMES))
                            .build())))
            .uri("https://example.com/clip.mp4")
            .build();
    DocumentContent documentBlock =
        DocumentContent.builder()
            .mimeType(DocumentContentMimeType.APPLICATION_PDF)
            .processing(
                DocumentProcessing.of(
                    DocumentMediaProcessing.of(
                        DocumentStaticMediaProcessing.builder()
                            .pageOptions(
                                PageProcessingOptions.builder()
                                    .contentLayers(
                                        Collections.singletonList(
                                            PageProcessingOptionsContentLayer.PAGE_TEXT))
                                    .build())
                            .spreadsheetOptions(
                                SpreadsheetProcessingOptions.builder()
                                    .contentLayers(
                                        Collections.singletonList(
                                            SpreadsheetProcessingOptionsContentLayer.DATA))
                                    .build())
                            .build())))
            .uri("https://example.com/invoice.pdf")
            .build();

    Map<String, Question> questions = new LinkedHashMap<String, Question>();
    questions.put(
        "needs_refund",
        NoulQuestion.builder()
            .instructions(
                NoulQuestionInstructions.of(
                    (DecisionInstructionContent)
                        TextContent.builder().text("Does this need a refund?").build()))
            .criteria(
                NoulCriteria.builder()
                    .trueDescription("Customer was billed twice.")
                    .falseDescription("Single valid charge.")
                    .build())
            .build());
    questions.put(
        "route",
        ChoiceQuestion.builder()
            .instructions(
                ChoiceQuestionInstructions.of(
                    Collections.<DecisionInstructionContent>singletonList(
                        TextContent.builder().text("Route this ticket.").build())))
            .criteria(ImmutableMap.of("billing", "Billing team", "support", "Support team"))
            .build());
    questions.put(
        "urgency",
        ScoreQuestion.builder()
            .instructions(ScoreQuestionInstructions.of("Rate urgency from 0 to 2."))
            .criteria(Arrays.asList("Low", "Medium", "High"))
            .build());

    return CreateDecisionRequest.builder()
        .model("models/gemini-decision-1")
        .input(
            Input.of(
                Arrays.<DecisionInputContent>asList(
                    textBlock, imageBlock, audioBlock, videoBlock, documentBlock)))
        .questions(questions)
        .build();
  }

  private static String sampleAnswersResponseJson() {
    return "{"
        + "\"answers\":{"
        + "\"needs_refund\":{\"type\":\"noul\",\"noul\":0.97,\"confidence\":0.97},"
        + "\"route\":{\"type\":\"choice\",\"choice\":\"billing\","
        + "\"probabilities\":{\"billing\":0.95,\"support\":0.05},\"confidence\":0.95},"
        + "\"urgency\":{\"type\":\"score\",\"score\":1.8,"
        + "\"legend\":{\"0\":\"Low\",\"1\":\"Medium\",\"2\":\"High\"},"
        + "\"probabilities\":{\"0\":0.05,\"1\":0.10,\"2\":0.85},\"confidence\":0.85}"
        + "},"
        + "\"usage\":{"
        + "\"total_input_tokens\":42,\"total_output_tokens\":0,\"total_tokens\":42,"
        + "\"input_tokens_by_modality\":["
        + "{\"modality\":\"text\",\"tokens\":40},"
        + "{\"modality\":\"image\",\"tokens\":2}"
        + "]}"
        + "}";
  }

  @Test
  public void testCreateDecisionSync_allQuestionAndAnswerTypes() throws Exception {
    AtomicReference<Request> capturedRequest = new AtomicReference<Request>();
    AtomicReference<String> capturedBody = new AtomicReference<String>();
    Client client =
        makeClient(
            respondingInterceptor(200, sampleAnswersResponseJson(), capturedRequest, capturedBody));

    try {
      com.google.genai.gaos.models.operations.CreateDecisionResponse opResponse =
          client.decisions.create().body(sampleRequest()).call();

      assertEquals(200, opResponse.statusCode());
      assertNotNull(capturedRequest.get());
      assertEquals("POST", capturedRequest.get().method());
      assertEquals("/v1beta/decisions", capturedRequest.get().url().encodedPath());

      ObjectMapper mapper = JSON.getMapper();
      JsonNode sentJson = mapper.readTree(capturedBody.get());
      assertEquals("models/gemini-decision-1", sentJson.get("model").asText());
      JsonNode inputNode = sentJson.get("input");
      assertEquals(5, inputNode.size());
      assertEquals("text", inputNode.get(0).get("type").asText());
      assertEquals("image", inputNode.get(1).get("type").asText());
      assertEquals("high", inputNode.get(1).get("resolution").asText());
      assertEquals("audio", inputNode.get(2).get("type").asText());
      assertEquals("video", inputNode.get(3).get("type").asText());
      assertEquals("document", inputNode.get(4).get("type").asText());
      assertEquals("noul", sentJson.get("questions").get("needs_refund").get("type").asText());
      assertEquals("choice", sentJson.get("questions").get("route").get("type").asText());
      assertEquals("score", sentJson.get("questions").get("urgency").get("type").asText());

      CreateDecisionResponse response = opResponse.createDecisionResponse().get();
      Map<String, Answer> answers = response.answers().get();
      assertEquals(3, answers.size());

      NoulAnswer noul = assertInstanceOf(NoulAnswer.class, answers.get("needs_refund"));
      assertEquals(0.97, noul.noul().get(), 1e-6);
      assertEquals(0.97, noul.confidence().get(), 1e-6);

      ChoiceAnswer choice = assertInstanceOf(ChoiceAnswer.class, answers.get("route"));
      assertEquals("billing", choice.choice().get());
      assertEquals(0.95, choice.probabilities().get().get("billing"), 1e-6);

      ScoreAnswer score = assertInstanceOf(ScoreAnswer.class, answers.get("urgency"));
      assertEquals(1.8, score.score().get(), 1e-6);
      assertEquals("High", score.legend().get().get("2"));
      assertEquals(42L, response.usage().get().totalTokens().get().longValue());
      List<ModalityTokens> inputTokensByModality =
          response.usage().get().inputTokensByModality().get();
      assertEquals(2, inputTokensByModality.size());
      assertEquals(ResponseModality.TEXT, inputTokensByModality.get(0).modality().get());
      assertEquals(40, inputTokensByModality.get(0).tokens().get().intValue());
      assertEquals(ResponseModality.IMAGE, inputTokensByModality.get(1).modality().get());
      assertEquals(2, inputTokensByModality.get(1).tokens().get().intValue());
    } finally {
      client.close();
    }
  }

  @Test
  public void testCreateDecisionSync_promptFeedbackBlocked() {
    AtomicReference<Request> capturedRequest = new AtomicReference<Request>();
    AtomicReference<String> capturedBody = new AtomicReference<String>();
    String blockedJson =
        "{\"prompt_feedback\":{\"block_reason\":\"safety\","
            + "\"block_reason_message\":\"Blocked by safety policy\"}}";
    Client client =
        makeClient(respondingInterceptor(200, blockedJson, capturedRequest, capturedBody));

    try {
      CreateDecisionRequest request =
          CreateDecisionRequest.builder()
              .model("models/gemini-decision-1")
              .input(Input.of("plain text input"))
              .questions(
                  Collections.<String, Question>singletonMap(
                      "q1",
                      NoulQuestion.builder()
                          .instructions(NoulQuestionInstructions.of("Is this safe?"))
                          .build()))
              .build();

      com.google.genai.gaos.models.operations.CreateDecisionResponse opResponse =
          client.decisions.create(request);
      assertEquals("/v1beta/decisions", capturedRequest.get().url().encodedPath());
      assertNotNull(capturedBody.get());
      CreateDecisionResponse response = opResponse.createDecisionResponse().get();
      PromptFeedback feedback = response.promptFeedback().get();
      assertEquals(BlockReason.SAFETY, feedback.blockReason().get());
      assertEquals("Blocked by safety policy", feedback.blockReasonMessage().get());
    } finally {
      client.close();
    }
  }

  @Test
  public void testCreateDecisionAsync_succeeds() throws Exception {
    AtomicReference<Request> capturedRequest = new AtomicReference<Request>();
    AtomicReference<String> capturedBody = new AtomicReference<String>();
    ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    Client client =
        makeClient(
            respondingInterceptor(200, sampleAnswersResponseJson(), capturedRequest, capturedBody),
            scheduler);

    try {
      com.google.genai.gaos.models.operations.async.CreateDecisionResponse opResponse =
          client.async.decisions.create().apiVersion("v1alpha").body(sampleRequest()).call().get();
      assertEquals(200, opResponse.statusCode());
      CreateDecisionResponse response = opResponse.createDecisionResponse().get();
      assertEquals(3, response.answers().get().size());
      assertEquals("/v1alpha/decisions", capturedRequest.get().url().encodedPath());
    } finally {
      client.close();
      scheduler.shutdownNow();
    }
  }

  @Test
  public void testCreateDecision_apiErrorThrowsGaosApiException() {
    AtomicReference<Request> capturedRequest = new AtomicReference<Request>();
    AtomicReference<String> capturedBody = new AtomicReference<String>();
    Client client =
        makeClient(
            respondingInterceptor(
                400,
                "{\"error\":{\"message\":\"invalid request\"}}",
                capturedRequest,
                capturedBody));

    try {
      GaosApiException thrown =
          assertThrows(GaosApiException.class, () -> client.decisions.create(sampleRequest()));
      assertEquals(400, thrown.code());
      assertEquals("/v1beta/decisions", capturedRequest.get().url().encodedPath());
      assertNotNull(capturedBody.get());
    } finally {
      client.close();
    }
  }

  @Test
  public void testDecisionModels_jsonRoundTripAndUnknownFallbacks() throws Exception {
    ObjectMapper mapper = JSON.getMapper();

    String serializedRequest = mapper.writeValueAsString(sampleRequest());
    CreateDecisionRequest deserializedRequest =
        mapper.readValue(serializedRequest, CreateDecisionRequest.class);
    assertEquals("models/gemini-decision-1", deserializedRequest.model().get());
    assertEquals(5, deserializedRequest.input().get().arrayOfDecisionInputContent().get().size());
    assertTrue(deserializedRequest.questions().get().get("needs_refund") instanceof NoulQuestion);
    assertTrue(deserializedRequest.questions().get().get("route") instanceof ChoiceQuestion);
    assertTrue(deserializedRequest.questions().get().get("urgency") instanceof ScoreQuestion);

    // Also verify enum-form processing wrappers round-trip cleanly.
    VideoContent enumVideo =
        VideoContent.builder()
            .mimeType(VideoContentMimeType.VIDEO_MP4)
            .processing(Processing.of(ProcessingEnum.STATIC))
            .build();
    DocumentContent enumDocument =
        DocumentContent.builder()
            .mimeType(DocumentContentMimeType.APPLICATION_PDF)
            .processing(DocumentProcessing.of(DocumentProcessingEnum.STATIC))
            .build();
    assertEquals(
        ProcessingEnum.STATIC,
        mapper
            .readValue(mapper.writeValueAsString(enumVideo), VideoContent.class)
            .processing()
            .get()
            .processingEnum()
            .get());
    assertEquals(
        DocumentProcessingEnum.STATIC,
        mapper
            .readValue(mapper.writeValueAsString(enumDocument), DocumentContent.class)
            .processing()
            .get()
            .documentProcessingEnum()
            .get());

    String unknownJson =
        "{"
            + "\"model\":\"models/gemini-decision-1\","
            + "\"input\":{\"type\":\"future_input\",\"foo\":1},"
            + "\"questions\":{"
            + "\"unknown_q\":{\"type\":\"future_question\",\"bar\":2},"
            + "\"noul_unknown_instr\":{\"type\":\"noul\","
            + "\"instructions\":{\"type\":\"future_instruction\",\"baz\":3}}"
            + "}"
            + "}";
    CreateDecisionRequest withUnknowns = mapper.readValue(unknownJson, CreateDecisionRequest.class);
    assertInstanceOf(
        UnknownDecisionInputContent.class, withUnknowns.input().get().decisionInputContent().get());
    assertInstanceOf(UnknownQuestion.class, withUnknowns.questions().get().get("unknown_q"));
    NoulQuestion noulUnknownInstr =
        assertInstanceOf(
            NoulQuestion.class, withUnknowns.questions().get().get("noul_unknown_instr"));
    assertInstanceOf(
        UnknownDecisionInstructionContent.class,
        noulUnknownInstr.instructions().get().decisionInstructionContent().get());

    String unknownAnswerJson = "{\"answers\":{\"q1\":{\"type\":\"future_answer\",\"value\":42}}}";
    CreateDecisionResponse withUnknownAnswer =
        mapper.readValue(unknownAnswerJson, CreateDecisionResponse.class);
    assertInstanceOf(UnknownAnswer.class, withUnknownAnswer.answers().get().get("q1"));
  }
}
