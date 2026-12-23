# Changelog

## [2.13.0](https://github.com/googleapis/java-genai/compare/v2.12.0...v2.13.0) (2026-12-23)


### Features

* add prompt_cache_key support to v1beta Interactions API ([2750625](https://github.com/googleapis/java-genai/commit/2750625c389e171e7e512dd09ab44407a110323e))
* update discovery doc ([93f12e5](https://github.com/googleapis/java-genai/commit/93f12e5a8a3a970b8cf364a6f099ecc32c3e82d7))

## [2.12.0](https://github.com/googleapis/java-genai/compare/v2.11.0...v2.12.0) (2026-12-18)


### Features

* **interactions:** update sdk model enum ([e92e847](https://github.com/googleapis/java-genai/commit/e92e847866f5491fad3a22eb6384618f4bbed7d8))
* **interactions:** update sdk model enum ([996f1eb](https://github.com/googleapis/java-genai/commit/996f1ebf07297364a05b9d734566eca76a68d6bc))

## [2.11.0](https://github.com/googleapis/java-genai/compare/v2.10.0...v2.11.0) (2026-12-16)


### Features

* expose "auto" video processing mode in Interactions API SDKs ([1478e08](https://github.com/googleapis/java-genai/commit/1478e081f588b8409491889bfce9d402546fb4fa))


### Bug Fixes

* allow multiSpeakerVoiceConfig in Live API speechConfig ([546cb6f](https://github.com/googleapis/java-genai/commit/546cb6f7a9d6fd482a8caabbb293b854f098c3c6))


### Documentation

* Lead the README with the Interactions API ([89d5cbb](https://github.com/googleapis/java-genai/commit/89d5cbbd00ae2ec1e5105f5c2194cbca9666949d))
* update discovery doc ([ea37441](https://github.com/googleapis/java-genai/commit/ea37441dd1c3c9480288cc6af232c50967cc29e0))

## [2.10.0](https://github.com/googleapis/java-genai/compare/v2.9.0...v2.10.0) (2026-12-15)


### Features

* add MediaProcessing.AUTO enum value for video processing ([b8494cc](https://github.com/googleapis/java-genai/commit/b8494ccd48e85642ca968f81edde3bb70f27c236))
* **interactions:** update sdk model enum ([5fe06b3](https://github.com/googleapis/java-genai/commit/5fe06b3ce137ec0fe0bf57f26160433e272e2c1a))
* sync Speakeasy OpenAPI generator to v2.973.0 and regenerate SDKs ([ffb252e](https://github.com/googleapis/java-genai/commit/ffb252e11b4a88dfc49d9bbe8350b20ee951a301))


### Bug Fixes

* **interactions:** omit input-only cache_control from Interaction response models ([fe8c40b](https://github.com/googleapis/java-genai/commit/fe8c40b5114bda6030e96e6b8d4e133cf9319c91))
* **java:** mark agents, environments, triggers, and credentials client fields as @BetaApi ([66c6c21](https://github.com/googleapis/java-genai/commit/66c6c211ccf3cca1eb4b5666dd02a2a487d810cc))


### Documentation

* refresh discovery docstrings and Gemini platform support notes ([f06f371](https://github.com/googleapis/java-genai/commit/f06f3711abbc755371efb10e2e0801dd675b8e28))
* update Decisions API noul range and score confidence descriptions ([f3f3481](https://github.com/googleapis/java-genai/commit/f3f34812e99d678f9dfa3e54931fb7e760c195ba))
* use platform-neutral description for CreateDecisionRequest.model ([ea7d3df](https://github.com/googleapis/java-genai/commit/ea7d3df23d37f384241091f145ce6d845e2c3229))

## [2.9.0](https://github.com/googleapis/java-genai/compare/v2.8.0...v2.9.0) (2026-12-10)


### Features

* Add language_code to AudioTranscription and WordInfo ([0f83cc5](https://github.com/googleapis/java-genai/commit/0f83cc5ec8a296eca7ceca63a58f5d875369329e))
* expose `Agent.environment`, `Agent.environment_id`, and `AgentEnvironment` in the GenAI SDKs ([bdcbe13](https://github.com/googleapis/java-genai/commit/bdcbe1343357f323bf1223f73cb9337bde1dd19c))
* expose cache_control on GenerateContentConfig ([a955c64](https://github.com/googleapis/java-genai/commit/a955c64ab69a3429e13de759fc332fb7984fd05c))
* generate deterministic GraalVM native-image metadata for SDK models ([7f4baea](https://github.com/googleapis/java-genai/commit/7f4baeacd875d7098a8b91bb3c0c23ecf531d158))
* **interactions:** add request-level cache_control (mode = off) support ([2b36045](https://github.com/googleapis/java-genai/commit/2b3604575f8bb215ea9b8d97c3f704c5ad410185))
* update discovery doc ([8395847](https://github.com/googleapis/java-genai/commit/839584747e209ea85e7c4943dde231da39a92eff))


### Bug Fixes

* **sdk:** automatically redact sensitive fields in Python repr/str and Java toString ([b32addf](https://github.com/googleapis/java-genai/commit/b32addf7c5a26c8515419a76c8f97969dbb5d06c))
* validate URL path parameters in request routing ([745df17](https://github.com/googleapis/java-genai/commit/745df171a25c840733daf833eeada6e006e49946))


### Documentation

* update AutomaticActivityDetection.prefix_padding_ms docstring ([0e0b6c7](https://github.com/googleapis/java-genai/commit/0e0b6c7ebdbe31977557478efefca738a3917e44))

## [2.8.0](https://github.com/googleapis/java-genai/compare/v2.7.0...v2.8.0) (2026-12-08)


### Features

* Add `ImageConfig.background`, `ImageConfig.task` and `Part.image_metadata` ([4b4628c](https://github.com/googleapis/java-genai/commit/4b4628c424710975db0422eeea18d21c10784c91))
* Add image config, metadata, and citation fields to Interactions API ([8c3cca4](https://github.com/googleapis/java-genai/commit/8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877))
* **java:** add request-object overloads across GAOS SDK and deprecate positional overloads ([8f2f499](https://github.com/googleapis/java-genai/commit/8f2f499ec46ce6d25251a88c5fea4161de895f58))
* **java:** deprecate GAOS POJO positional constructors and hide future constructor shifts ([8d798ac](https://github.com/googleapis/java-genai/commit/8d798ace318b577104435b426129cc1427c9315e))
* retry HTTP 529 by default; 529 is raised as a server error, and 429 is still retried (this feature will be ready after Jan 15 2027) ([127b85c](https://github.com/googleapis/java-genai/commit/127b85ceb5cf9dcd5038fa44f43a756a3f90d22d))


### Bug Fixes

* Close the HTTP response before the reader in ResponseStream.close() ([c8d6803](https://github.com/googleapis/java-genai/commit/c8d6803f8ba982d1846f09624ee434f342c06973)), refs [#1372](https://github.com/googleapis/java-genai/issues/1372)
* expose service_tier on GenerateContentResponseUsageMetadata ([2144df9](https://github.com/googleapis/java-genai/commit/2144df9107b500e6dbd354f04c3bb28ab8ced8df))
* surface backend error messages in Java and Go Interactions SDK errors ([f7f7437](https://github.com/googleapis/java-genai/commit/f7f743765c267831a65f4e71e9b10076357f46c4))


### Documentation

* document index fields on StepStart, StepDelta, and StepStop ([bc2071a](https://github.com/googleapis/java-genai/commit/bc2071a71c84aea22879f70b57c934ced8c7a6d1))

## [2.7.0](https://github.com/googleapis/java-genai/compare/v2.6.0...v2.7.0) (2026-12-02)


### Features

* Add `stream_function_call_arguments` to `GenerationConfig` ([4621d29](https://github.com/googleapis/java-genai/commit/4621d29e4bf6f8bce140229c0a7caa4e34175eed))
* Add `SystemInputStep` to the Interactions API ([8898470](https://github.com/googleapis/java-genai/commit/889847043efa42556a9653f45ea0fded59efae2b))
* Add `text_normalization` to `SpeechConfig` (Gemini API). ([cd17328](https://github.com/googleapis/java-genai/commit/cd173282e8cd4f18253bfafdad56a2c73e324602))
* add Agent Templates (`client.agents.templates`) and `agents.update` to the GenAI SDKs ([9d72877](https://github.com/googleapis/java-genai/commit/9d72877dc67e9e164a854ab3573cfa6b80ec52af))
* add Client.isDefaultApiVersion() to detect unconfigured API version ([5edd2eb](https://github.com/googleapis/java-genai/commit/5edd2eb6c70993201c259f03fd330140552dd5b6))
* **environments:** expose CreateEnvironmentRequest.env on the gemini platform ([f512a02](https://github.com/googleapis/java-genai/commit/f512a02a414162fc143a416184aa347d04617b9b))
* support server-side tool invocations on Gemini Enterprise API ([f0889d2](https://github.com/googleapis/java-genai/commit/f0889d2f2c4d75891d126166ba8a2faba7896a70))


### Bug Fixes

* preserve Candidate.finishMessage in Gemini Developer API responses ([27ce7ff](https://github.com/googleapis/java-genai/commit/27ce7ff8f702f8b86b897ecdf341b4f90c6ae17a))
* update GraalVM native-image reflect-config and add Decisions API tests ([54490f7](https://github.com/googleapis/java-genai/commit/54490f71112e9c9b2e61584f1194d8fcd6cc01e4))


### Documentation

* describe Interactions API operations in plain words instead of RPC names ([8c6859d](https://github.com/googleapis/java-genai/commit/8c6859d6afe2741549659100aae5f144b9a927ce))
* update the new brand name ([c8eba8d](https://github.com/googleapis/java-genai/commit/c8eba8d58e3c973f67345c2eb31563b5c5a87f0c))

## [2.6.0](https://github.com/googleapis/java-genai/compare/v2.5.0...v2.6.0) (2026-11-18)


### Bug Fixes

* update sdk enum ([624da9a](https://github.com/googleapis/java-genai/commit/624da9ae3e104c22b17237b1d8c7f1620f23c207))

## [2.5.0](https://github.com/googleapis/java-genai/compare/v2.4.0...v2.5.0) (2026-11-18)


### Features

* Add a history parameter to Chats.create and AsyncChats.create ([a0c58aa](https://github.com/googleapis/java-genai/commit/a0c58aa5da1763ee6f65e5678a1512937c5e03cd))
* **environments:** introduce self-hosted BYOS mode, system_instruction, custom_config, and environment_key in SDKs and CLI ([cbcfc03](https://github.com/googleapis/java-genai/commit/cbcfc03c3a4e4227bcd2ff034e965a6c2b8cf8e2))
* **sdk:** Add tool retrieval and function result schemas in public SDK ([1893dbe](https://github.com/googleapis/java-genai/commit/1893dbe36a9f6786ea91c57391c178c357ff7bf3))


### Bug Fixes

* Chat history no longer reorders turns after an invalid model response, ([a0c58aa](https://github.com/googleapis/java-genai/commit/a0c58aa5da1763ee6f65e5678a1512937c5e03cd))
* **interactions:** preserve 3-arg Function constructor in Java SDK ([d19d94e](https://github.com/googleapis/java-genai/commit/d19d94e5b4a29072953a5935d36ce141467a4943))
* Override transitive commons-codec 1.11 with 1.18.0 ([367f859](https://github.com/googleapis/java-genai/commit/367f85994c3c634f740c345b0505b3c359d00621)), refs [#896](https://github.com/googleapis/java-genai/issues/896)


### Documentation

* note that the Live API and caches are not available on v1 ([e5dc84c](https://github.com/googleapis/java-genai/commit/e5dc84c4feb3e9b3b3981f90bbf70c74945ef5b7))

## [2.4.0](https://github.com/googleapis/java-genai/compare/v2.3.0...v2.4.0) (2026-11-16)


### Features

* Add tool search types to the Interactions SDKs ([7f3fb30](https://github.com/googleapis/java-genai/commit/7f3fb3067fc7ffea5e53dce2001115d979a4423c))
* **interactions:** expose static file processing options ([80058fb](https://github.com/googleapis/java-genai/commit/80058fb2628f9767221b35433aff585e2a98685e))
* support batch inputs and usage metadata for Gemini embedding models on Gemini Enterprise API ([748c819](https://github.com/googleapis/java-genai/commit/748c819bf14b4ec878ec06bbd604971b3faee4f3))


### Bug Fixes

* apply HttpOptions.timeout to each attempt instead of the whole operation ([0fc5993](https://github.com/googleapis/java-genai/commit/0fc5993032c3315bd4ae1cef24c45eb3e66bc9f3))
* forward UploadToFileSearchStoreConfig fields in the uploadToFileSearchStore start request ([ab9b8bb](https://github.com/googleapis/java-genai/commit/ab9b8bbda2cc3d456dc45640e017cb16790f5c0e)), refs [#821](https://github.com/googleapis/java-genai/issues/821)
* stop retry backoff after the last attempt or once the HTTP call is canceled ([5946bbc](https://github.com/googleapis/java-genai/commit/5946bbc182d8590c0d5976488eba3c87d91485f0))


### Documentation

* note that some models are not available on v1 ([b706580](https://github.com/googleapis/java-genai/commit/b706580ae297ea9508b149f30207772622e6653b))

## [2.3.0](https://github.com/googleapis/java-genai/compare/v2.2.0...v2.3.0) (2026-11-12)


### Features

* Add `XHIGH` and `xhigh` to `ThinkingLevel` across GenAI SDKs and CLI. ([f5f483e](https://github.com/googleapis/java-genai/commit/f5f483e4a2d110f9112b732195eb885c2605e809))
* Add missing enum values to FinishReason and ReinforcementTuningThinkingLevel ([db8f5b5](https://github.com/googleapis/java-genai/commit/db8f5b5002559246cbf87223dbc327aa1bee341c))
* **interactions:** add gemini-4-hydrogen to Model enum ([d9bbad7](https://github.com/googleapis/java-genai/commit/d9bbad7674c01de0d26fd1f4d72b22c417cb77d9))

## [2.2.0](https://github.com/googleapis/java-genai/compare/v2.1.0...v2.2.0) (2026-11-11)


### Features

* add the Decisions API (`client.decisions.create`) to the GenAI SDKs ([237e9a3](https://github.com/googleapis/java-genai/commit/237e9a307db588cbf40d4051fdc717970b6165be))
* **environments:** introduce self-hosted BYOS mode, system_instruction, custom_config, and environment_key in SDKs and CLI ([9470f2a](https://github.com/googleapis/java-genai/commit/9470f2a23f7c1caa3d748bf4c295b01a1a8be14e))

## [2.1.0](https://github.com/googleapis/java-genai/compare/v2.0.0...v2.1.0) (2026-11-10)


### Features

* add `gemini-omni-1.2-flash` and make it the `gemini-api video` default ([2df4536](https://github.com/googleapis/java-genai/commit/2df45362f3028a9fe7c8ffc6646b9c94317da410))
* Add `proactive_video` to `ProactivityConfig` for the Live API. ([fee1478](https://github.com/googleapis/java-genai/commit/fee1478f73231f80a99ed0ad3a44fd144382f9dd))
* add `xhigh` thinking level to Interactions ThinkingLevel ([bbae015](https://github.com/googleapis/java-genai/commit/bbae01598e4a7aa86b29d8569d5970b10aafca9a))
* add usage_metadata (including traffic_type) and truncated to EmbedContentResponse for Gemini Enterprise API ([d411dd6](https://github.com/googleapis/java-genai/commit/d411dd65092b8bd847adb2f6c106097fcdae38d3))
* **interactions:** add gemini-4-carbon and gemini-omni-1.2-flash to Model enum ([9c125d0](https://github.com/googleapis/java-genai/commit/9c125d06d0ef1faa4c55bad9ea75c193dec2a5f6))
* **live:** support base URL, API version and headers in LiveConnectConfig.httpOptions ([8fcc127](https://github.com/googleapis/java-genai/commit/8fcc12794cb986ec6bd7bb6e56472c0cabc5e0eb))


### Documentation

* update documentation links from ai.google.dev to aistudio.google.com. ([8d80f7e](https://github.com/googleapis/java-genai/commit/8d80f7ec6f68c08327661b5ee3635c26f5d87754))

## [2.0.0](https://github.com/googleapis/java-genai/compare/v1.80.0...v2.0.0) (2026-11-06)


### ⚠ BREAKING CHANGES

* **Default Gemini Developer API version is now `v1` (was `v1beta`)** ([88bc413](https://github.com/googleapis/java-genai/commit/88bc413b83d969a04f9677d1d6024b453eb90720))
  * Clients targeting the **Gemini Developer API** now default to API version `v1` instead of `v1beta`.
  * **No effect on Gemini Enterprise (Vertex AI) defaults:** Clients with `.vertexAI(true)` are **unaffected** by this default change and continue to default to `v1beta1`.
  * **Some models are not available on `v1`, notably:** the `gemini-flash-latest`, `gemini-flash-lite-latest` and `gemini-pro-latest` aliases, and some `-preview` models. They exist only on `v1beta`. To keep using them, use a specific stable model version, or switch back to `v1beta` as shown below.
  * **The Live API and context caching (`caches`) are not available on `v1`.** The Gemini Developer API serves them only on `v1beta`. To keep using them, switch back to `v1beta` as shown below.
  * **How to configure or restore the previous default via environment variable:** Set `GOOGLE_GENAI_API_VERSION` (works for both Gemini Developer API and Enterprise / Vertex AI clients when no version is set in code):
    ```bash
    # Restores the beta default ('v1beta' on Gemini Developer API, 'v1beta1' on Enterprise / Vertex AI)
    export GOOGLE_GENAI_API_VERSION=beta

    # Or set an explicit API version string on either platform (e.g. 'v1', 'v1beta', 'v1beta1')
    export GOOGLE_GENAI_API_VERSION=v1beta
    ```
  * **How to set the API version in code:** Pass `HttpOptions` when building the `Client` (takes precedence over `GOOGLE_GENAI_API_VERSION`):
    ```java
    import com.google.genai.Client;
    import com.google.genai.types.HttpOptions;

    Client client =
        Client.builder()
            .httpOptions(HttpOptions.builder().apiVersion("v1beta").build())
            .build();
    ```

* **interactions:** `CodeExecutionResultStep.result` changed from `String` to the `CodeExecutionResultStepResult` union ([e551d17](https://github.com/googleapis/java-genai/commit/e551d17cfbb37e9f38e73edbd65683497e83b73e))
  * The wire JSON for text-only results is unchanged, but Java code constructing or reading `CodeExecutionResultStep.result()` must now use `CodeExecutionResultStepResult`:
    * **Constructing:** Use `CodeExecutionResultStepResult.of("...")` (or `CodeExecutionResultStepResult.of(contentList)` for multimodal outputs).
    * **Reading:** Use `step.result().flatMap(CodeExecutionResultStepResult::string)` for a string result, or `step.result().flatMap(CodeExecutionResultStepResult::arrayOfContent)` for multimodal `List<Content>` output.

    

### Features

* Add `source_text` to `AudioTranscriptionConfig` and `SmartTranscriptionMode`. ([04a5b93](https://github.com/googleapis/java-genai/commit/04a5b93ed28ae10a3c0b4a2bf45d695ae6d11f90))
* Add MALFORMED_RESPONSE to FinishReason ([f96561b](https://github.com/googleapis/java-genai/commit/f96561b3a9cf814c9a65873573fe133d4a589745)), refs [#2937](https://github.com/googleapis/java-genai/issues/2937)
* **cli:** use gemini-3.5-transcribe as default model for transcribe command ([bc3779f](https://github.com/googleapis/java-genai/commit/bc3779fb69dc1946ee19b6a375253bde23c80db9))
* default Gemini API version to v1 instead of v1beta across SDKs ([88bc413](https://github.com/googleapis/java-genai/commit/88bc413b83d969a04f9677d1d6024b453eb90720))
* Disable GenerateVideos for Gemini API, update tests/READMEs ([30cb945](https://github.com/googleapis/java-genai/commit/30cb9455fe107147d24a5304bc9d7c24a0013771))
* **interactions:** add Office and OpenDocument MIME types ([e8448b2](https://github.com/googleapis/java-genai/commit/e8448b2de3b7f4929b2228b1d014d9385ded0c7a))
* **interactions:** support multimodal content in CodeExecutionResultStep.result ([e551d17](https://github.com/googleapis/java-genai/commit/e551d17cfbb37e9f38e73edbd65683497e83b73e))
* support GOOGLE_GENAI_API_VERSION environment variable across SDKs ([88bc413](https://github.com/googleapis/java-genai/commit/88bc413b83d969a04f9677d1d6024b453eb90720))
* update discovery doc ([9bd8ae3](https://github.com/googleapis/java-genai/commit/9bd8ae3fdb974845710493a1f38d5eeef4f993c5))


### Bug Fixes

* refresh the access token on every HTTP attempt so retries and queued async calls do not send an expired token ([eb3a674](https://github.com/googleapis/java-genai/commit/eb3a674362ed5a4e34948c174d728a88b87ca7a0))
* refresh the access token on every HTTP attempt so retries and queued async calls do not send an expired token ([673ef4c](https://github.com/googleapis/java-genai/commit/673ef4c5957cf465ae59ccc40b1e7ea101484d87))
* refresh the access token on every HTTP attempt so retries and queued async calls do not send an expired token ([7d4a83a](https://github.com/googleapis/java-genai/commit/7d4a83a36ff1134d1bbb7badeeed6bece98bbbb9))
* respect configured and default API version for Gemini API file uploads across SDKs ([22ad0a9](https://github.com/googleapis/java-genai/commit/22ad0a9bdac4c2627f395da7066f7b75ac9fe825))
* stop Vertex replay clients from fetching real OAuth tokens ([524d7c8](https://github.com/googleapis/java-genai/commit/524d7c8ca1ef0d8eb63efb11496f9b1a7499d489))


### Documentation

* clarify that ClientOptions.maxConnections and maxConnectionsPerHost only limit asynchronous requests ([e742930](https://github.com/googleapis/java-genai/commit/e742930fb116d4ea5849ed229f32d60c4d4ea648))
* update remaining documentation links from ai.google.dev to aistudio.google.com. ([17d87f4](https://github.com/googleapis/java-genai/commit/17d87f431f895120f3510bd03015438a6baabfd6))


### Miscellaneous Chores

* set version to 2.0.0 ([6f06afe](https://github.com/googleapis/java-genai/commit/6f06afec98f22106db6b43b7bed1c94c312d5a65))

## [1.80.0](https://github.com/googleapis/java-genai/compare/v1.79.0...v1.80.0) (2026-10-29)


### Features

* Add support for continuation_token and requires_continuation status ([79097b6](https://github.com/googleapis/java-genai/commit/79097b68a4c29dc671c919f902c8e0fae6b522fd))
* add video upscale task parameter ([ff129dd](https://github.com/googleapis/java-genai/commit/ff129dd99b219800cca357b4f2ed6c1070a2c038))
* **interactions:** add automaticContinuation to Interactions.create in the Java SDK ([5691ac2](https://github.com/googleapis/java-genai/commit/5691ac2db7b48e6e085475e8e76dbdccab740117))
* **interactions:** declare continuation_ids on Interaction ([9695964](https://github.com/googleapis/java-genai/commit/96959647db3da4916bf6f040a437868cc1ebd014))
* support video understanding in Gemini Developer API ([c6b8380](https://github.com/googleapis/java-genai/commit/c6b8380ba9d75ee625ec88e1f7ea1caaa2cd2479))


### Bug Fixes

* **interactions:** align SDK User-Agent and x-goog-api-client headers ([5a1389f](https://github.com/googleapis/java-genai/commit/5a1389f49b3e880b4e12690773de50097f9437ee))

## [1.79.0](https://github.com/googleapis/java-genai/compare/v1.78.0...v1.79.0) (2026-10-22)


### Features

* Add `store` to `GenerateContentConfig` (Gemini Developer API only) and `labels` to `LiveConnectConfig`. ([912b141](https://github.com/googleapis/java-genai/commit/912b141675a63e5b475af4d751bef85108b5639f))
* add base_voice to PromptedVoice in GAOS SDK ([9fbbc95](https://github.com/googleapis/java-genai/commit/9fbbc95f508304e524cb75f9a57044b7aac8357d))
* Add generation_output_config to GenerateContentConfig ([eabd2d1](https://github.com/googleapis/java-genai/commit/eabd2d18516ba0584986932fad433fd0fa1c08dd))
* Add Live API in-session context updates (`send_context_update`) and types across GenAI SDKs. ([89ef7e5](https://github.com/googleapis/java-genai/commit/89ef7e58d273fb42c02593e57ed60f98d2fe35c5))
* include AudioContent, DocumentContent, and VideoContent in FunctionResultSubContent ([ac14f74](https://github.com/googleapis/java-genai/commit/ac14f749d01a5bbc7959c1496d19a651d18869ac))
* **interactions:** populate output_text and output media helpers in the Java SDK ([1ca9c62](https://github.com/googleapis/java-genai/commit/1ca9c62a3e9bc6355dc5dd86c7deb7bdf0afc3d4))
* update discovery doc ([c00afaf](https://github.com/googleapis/java-genai/commit/c00afaf6b4b30e27ee82a8e04e548a0b8212d85c))


### Bug Fixes

* Create the LocalTokenizerLoader HTTP client lazily so GraalVM native builds succeed ([42dea8b](https://github.com/googleapis/java-genai/commit/42dea8bb60e427687a5bf5df77652421eb69d85b)), refs [#978](https://github.com/googleapis/java-genai/issues/978)
* **interactions:** sync InteractionSseEventInteractionStatus enum with InteractionStatus ([5584baa](https://github.com/googleapis/java-genai/commit/5584baa64180d34eea329e6ea219b56e55268e22))
* Support fractional-second durations (e.g. "1.5s") in Duration fields ([453c442](https://github.com/googleapis/java-genai/commit/453c44255fb46963914b8fdf9b2a44540f543aeb))
* **triggers:** fix agent triggers OpenAPI overlays, numeric fields, and SDK patches ([80b6d5e](https://github.com/googleapis/java-genai/commit/80b6d5e4756aeb5c2e486e43f9973146d74bf1d5))
* update Jackson to 2.18.11 ([2b42dd6](https://github.com/googleapis/java-genai/commit/2b42dd6c5e1ad22bc450d86c6547507d9b5dd8b3))


### Documentation

* Update unenforced JSON Schema keywords on Interactions schema fields. ([381cc56](https://github.com/googleapis/java-genai/commit/381cc569c5bd9bb43f1b27eef24c241c7cd1b354))

## [1.78.0](https://github.com/googleapis/java-genai/compare/v1.77.0...v1.78.0) (2026-10-14)


### Features

* **interactions:** add gemini-4-argon to Model enum ([e10046d](https://github.com/googleapis/java-genai/commit/e10046dbe7e5b40980bb611cd7264c11093a2dc1))


### Bug Fixes

* fix the grounding metadata merging for automatic continuation in generate content and generate content stream ([f2e7cee](https://github.com/googleapis/java-genai/commit/f2e7cee154efc79051f361e5692a065999e36c74))
* make continuation streams retry dropped hops, stop on prompt_feedback, and keep real errors in generate_content ([8858e04](https://github.com/googleapis/java-genai/commit/8858e04a37d6772f08ce10220034a5a3265bd69c))

## [1.77.0](https://github.com/googleapis/java-genai/compare/v1.76.0...v1.77.0) (2026-10-13)


### Features

* accumulate streaming continuation usage metadata and expose initialPromptTokenCount ([889612d](https://github.com/googleapis/java-genai/commit/889612db8cd1e7da649b7026c64c3a6ac2fa045f))
* Add `continuation_token` to the Interactions `interaction.status_update` event. ([ac7a064](https://github.com/googleapis/java-genai/commit/ac7a06496a6b5f22bb2065cae8359683cae65cc2))
* Add a CONTINUATION_REQUIRED Interaction status ([654bbe9](https://github.com/googleapis/java-genai/commit/654bbe9820c92f5ee76c7b05929ee29fa2b4214b))
* add automatic continuation to generateContent and chat sessions ([308a0bb](https://github.com/googleapis/java-genai/commit/308a0bb625fe1169351c44f006093b9105e5d15c))
* add billable token counts fields ([67f96d6](https://github.com/googleapis/java-genai/commit/67f96d6cc53cd53e9de2afff3bcee52513441bd3))
* Add startOffset/endOffset to Transcription and interimTranscriptTimestampEnabled to RealtimeInputConfig ([2347e26](https://github.com/googleapis/java-genai/commit/2347e267945652b473a9c04e3935000944a630b1))
* Add usage in InteractionStatusUpdate events ([05d8572](https://github.com/googleapis/java-genai/commit/05d8572654179777c273efc8a70f95a0bc1fb36a))
* **cli:** update Speakeasy generator to v2.948.0, bump CLI to v0.4.2, and apply CLI overlay fixes ([1f1a002](https://github.com/googleapis/java-genai/commit/1f1a002ab6a9bef4aba1c8de71bc6765f630802b))


### Bug Fixes

* clear intermediate CONTINUATION finishReason in streaming continuation ([72a2c84](https://github.com/googleapis/java-genai/commit/72a2c84fab5002ebd6613b87058af1e13fd78055))
* Raise default HTTP timeouts so long-running requests aren't killed client-side ([48f896e](https://github.com/googleapis/java-genai/commit/48f896e9596b00355e68887a30f32b98c7fbec9f))
* resume streaming generation from the latest checkpoint continuation token on mid-stream errors or cutoffs ([2207ec9](https://github.com/googleapis/java-genai/commit/2207ec9d267d9653b302ca32d597ce494acc5b6c))
* Update EnvironmentConfig.env schema to map keys to EnvVar or string. ([10b3414](https://github.com/googleapis/java-genai/commit/10b341481f7767ebe107c57614f3fc5e395f0379))

## [1.76.0](https://github.com/googleapis/java-genai/compare/v1.75.0...v1.76.0) (2026-10-07)


### Features

* add `lyria-3.5`, `gemini-omni-1.1-flash`, and `gemini-omni-flash-preview` to Interactions `Model` enum ([7b818f0](https://github.com/googleapis/java-genai/commit/7b818f0fca48b057b1a2ed08f6a025d1b2c3310b))
* Support `"allowlist": "disabled"` in environment network config. ([b351eca](https://github.com/googleapis/java-genai/commit/b351eca1e5931bb3bdafa9cc4f44901c8cf74138))
* support continuation_token in Interactions ([756e8fd](https://github.com/googleapis/java-genai/commit/756e8fd53f562077d27c7a078e0559be751c6761))
* update discovery doc ([d0214f5](https://github.com/googleapis/java-genai/commit/d0214f56f61b0d77b23eb24de5f197d818869766))


### Bug Fixes

* **gemini-api-cli:** remove unsupported 2.5 and 1.6 models from Interactions model options and CLI examples ([f149188](https://github.com/googleapis/java-genai/commit/f1491884a68648b9a646dab39ef46ffd97794429))


### Documentation

* update generated SDK docstring examples to use gemini-flash-latest ([882ec6d](https://github.com/googleapis/java-genai/commit/882ec6df22f1fe39cfcf91540e73f7750190c562))

## [1.75.0](https://github.com/googleapis/java-genai/compare/v1.74.0...v1.75.0) (2026-10-01)


### Features

* support continuation_token in GenerateContent ([818b356](https://github.com/googleapis/java-genai/commit/818b3563915cb7e9239433fcc990e3948974c1a0))

## [1.74.0](https://github.com/googleapis/java-genai/compare/v1.73.0...v1.74.0) (2026-09-30)


### Features

* add gcs_metrics_uri for exporting tuning job metrics. ([6a7eaee](https://github.com/googleapis/java-genai/commit/6a7eaee263d3d8ab6d8a8fbe4ce22584ef7e442e))
* Add Gemini 3.8 Flash TTS and Gemini 3.8 Flash Lite TTS models to SDKs ([f9196ae](https://github.com/googleapis/java-genai/commit/f9196aec861c89926ccf9549a40b80548e3cfced))
* include labels for LiveClientSetup ([a789c08](https://github.com/googleapis/java-genai/commit/a789c087db454e426fa135cb8a85bd6a2145efe9))


### Bug Fixes

* use `CreateAgentInteraction` for `Trigger.interaction` and `TriggerCreateParams.interaction` ([9a53e77](https://github.com/googleapis/java-genai/commit/9a53e77a46736af5f5c7b4e02cf951d1a55a713f))


### Documentation

* clarify Voice expire_time and store TTL behavior in GAOS SDK ([0e17254](https://github.com/googleapis/java-genai/commit/0e17254f19d30fc4b3136bc2348a77389bf38df3))
* **overlays:** describe `environment` and `path` on GetEnvironmentFiles and pin environment ID in `environments` get/delete examples ([4290342](https://github.com/googleapis/java-genai/commit/4290342077fa242d52634ebdc53059ce789ee988))

## [1.73.0](https://github.com/googleapis/java-genai/compare/v1.72.0...v1.73.0) (2026-09-23)


### Features

* add voice resources to java ([c44b05a](https://github.com/googleapis/java-genai/commit/c44b05a0009749092cbfd9a894df35a0e49d5571))
* expose SpeechMetadata, VoiceConfig.voice, and SpeechAnnotation in public GenAI SDKs ([c229a62](https://github.com/googleapis/java-genai/commit/c229a62034f1f195fa662fde617da1a1761b5950))
* support labels for Gemini API GenerateContent ([5984322](https://github.com/googleapis/java-genai/commit/598432286370ab6d0381886ccc175d52a5791d35))
* update discovery doc ([7af0777](https://github.com/googleapis/java-genai/commit/7af0777878476d8b84442583446c65d4c4ab1b57))

## [1.72.0](https://github.com/googleapis/java-genai/compare/v1.71.0...v1.72.0) (2026-09-17)


### Features

* Add credentials resource for java. ([5765829](https://github.com/googleapis/java-genai/commit/57658298ee9befd3104fb8d73eae05fe8c2d4c13))
* implement environments files upload and download in Java SDK ([6da6c06](https://github.com/googleapis/java-genai/commit/6da6c06d5ea25c0b14169332cc06de6d5b1f33cf))
* Support instance methods for automatic function calling in Google GenAI Java SDK. ([a372539](https://github.com/googleapis/java-genai/commit/a37253910516da0ccd4073f3ff677c8eb2224eff))


### Bug Fixes

* do not run functions once the automatic function calling budget is spent ([9da4d6c](https://github.com/googleapis/java-genai/commit/9da4d6cc8fb1d3ce55dc403b0e2e2283245aadce))


### Documentation

* update GenAI SDK README files to use gemini-flash-latest ([b3a1896](https://github.com/googleapis/java-genai/commit/b3a18963d7b6426fd21b760db9ef5dc3df1bddba))

## [1.71.0](https://github.com/googleapis/java-genai/compare/v1.70.0...v1.71.0) (2026-09-10)


### Bug Fixes

* **examples:** declare the explicit response type instead of `var` ([ffd4500](https://github.com/googleapis/java-genai/commit/ffd450012742de21d9212ec667a21fc21043a8a5))

## [1.70.0](https://github.com/googleapis/java-genai/compare/v1.69.0...v1.70.0) (2026-09-02)


### Features

* Add Gemini 3.8 Flash model to SDKs and update Flash model descriptions ([b5d21c9](https://github.com/googleapis/java-genai/commit/b5d21c90c3dd5e7b08c867ae48e4ae70d29b923f))

## [1.69.0](https://github.com/googleapis/java-genai/compare/v1.68.0...v1.69.0) (2026-08-31)


### Features

* Add translation_config SDK support for GEAP. ([2e42431](https://github.com/googleapis/java-genai/commit/2e42431e6028c44d62bd471c80ff30bb841cec66))


### Bug Fixes

* Disable retries on the GAOS SDK so they don't compound with the native RetryInterceptor in the underlying HTTP client ([4fabc42](https://github.com/googleapis/java-genai/commit/4fabc424a47f34e7c4e90e9475cfbd393f2dfe92))
* expose ProcessingCallStep and ProcessingResultStep in Interactions SDK ([cfcdef5](https://github.com/googleapis/java-genai/commit/cfcdef5d5baf9fad16abc590581ea2b5587073f5))
* Increase JVM process exit timeout in AutoCloseableExecutionTest. ([3d14716](https://github.com/googleapis/java-genai/commit/3d147165c86cc2b29a7d57c96144698637516f5c))


### Documentation

* Add README.md with example usage instructions in examples directory. ([bac272c](https://github.com/googleapis/java-genai/commit/bac272cfeea52b04e4737317163ddfbb0d103b85))

## [1.68.0](https://github.com/googleapis/java-genai/compare/v1.67.0...v1.68.0) (2026-08-25)


### Features

* Add AudioTranscriptionConfigMode ([3344fa1](https://github.com/googleapis/java-genai/commit/3344fa132e307d14b2078a8931096974db2c638c))
* **java:** Add environments + environment files support. ([4971b7d](https://github.com/googleapis/java-genai/commit/4971b7d849e7f672407e14810bbdd912d6062be6))
* **java:** regenerate Java GAOS SDK and support Java in OpenAPI generator ([ac14e4c](https://github.com/googleapis/java-genai/commit/ac14e4c0db2d95241085f43f848bb7e2227b1911))


### Bug Fixes

* update Java SDK examples and models for Gemini and Vertex AI ([4be6566](https://github.com/googleapis/java-genai/commit/4be65665a9a3b15258d1ca87e743e69dd96cb11e))

## [1.67.0](https://github.com/googleapis/java-genai/compare/v1.66.0...v1.67.0) (2026-08-20)


### Features

* Add `mode` enum (`VERBATIM`, `SMART`) to `AudioTranscriptionConfig` and `TranscriptionConfig`. ([97a948f](https://github.com/googleapis/java-genai/commit/97a948f1689aa415dfb090ddd3ea83374dac964d))
* Add enable_data_retention to ToolParallelAiSearch, Add step_count to ReinforcementTuningHyperParameters, Add BidiGenerateContentSetup ([5716305](https://github.com/googleapis/java-genai/commit/5716305543f07985b191b54882156a8385f35ea0))
* Add IDLE state to live connection status enum and mark REQUIRES_ACTION as deprecated. ([8259f12](https://github.com/googleapis/java-genai/commit/8259f12284375218b940a9ac71c9aaef09f92da5))
* Add interactions support for Java ([513953f](https://github.com/googleapis/java-genai/commit/513953fe71832d80b4738afd59cf541e56fd10d2))


### Bug Fixes

* [Interactions] Update Gaos errors to use the same error hierarchy as the rest of the SDK. ([9d1baeb](https://github.com/googleapis/java-genai/commit/9d1baebb0960b2f6d914298b6035291bf89b6649))

## [1.66.0](https://github.com/googleapis/java-genai/compare/v1.65.0...v1.66.0) (2026-08-12)


### Features

* Add interaction_status to LiveServerContent ([d3c90d3](https://github.com/googleapis/java-genai/commit/d3c90d3ea65daf595d72547fd9036d2d62d77be5))


### Bug Fixes

* report the API status on errors and align error messages to other SDKs ([9d22aaf](https://github.com/googleapis/java-genai/commit/9d22aaf0eb3609fb99e071a540cf756d44e47d4f))

## [1.65.0](https://github.com/googleapis/java-genai/compare/v1.64.0...v1.65.0) (2026-08-06)


### Features

* Add TOO_MANY_TOOL_CALLS to FinishReason enum. ([b18f934](https://github.com/googleapis/java-genai/commit/b18f9343815f4d4f756d757130c96b7bc65086d4))
* Support GoogleMaps Tool grounding_types places and routing ([d8d0613](https://github.com/googleapis/java-genai/commit/d8d061341d667e7983f12610003bf37955f004dc))


### Bug Fixes

* Add propertyOrdering auto-population for ResponseSchema and ResponseJsonSchema for Dotnet SDK ([ea41064](https://github.com/googleapis/java-genai/commit/ea41064675d8f83e0bc43e5b61a881299a02ee1d))


### Documentation

* Communicate on upcoming updates in the next major version ([f4fadad](https://github.com/googleapis/java-genai/commit/f4fadad8faa45642f1db6c9ae07cd3efb43e7a58))

## [1.64.0](https://github.com/googleapis/java-genai/compare/v1.63.0...v1.64.0) (2026-07-29)


### Features

* [GenerateContentConfig] Add GenerationConfig.audio_transcription_config and Part.audio_transcription. ([19c39fc](https://github.com/googleapis/java-genai/commit/19c39fc2f01ecca870e7ddc0940c6fc8ce2cbabd))
* Add flat `language_codes` field to `AudioTranscriptionConfig`. ([b0712f6](https://github.com/googleapis/java-genai/commit/b0712f63d8d91427e5c92c50162265757bff4b33))
* Allow api key + proj/location for enterprise mode ([f7b6408](https://github.com/googleapis/java-genai/commit/f7b6408fdf606ecc8464bcff04d18f6b0e419662))

## [1.63.0](https://github.com/googleapis/java-genai/compare/v1.62.0...v1.63.0) (2026-07-22)


### Features

* A new field `customVocabulary` is added to message `com.google.genai.types.AudioTranscriptionConfig` ([701d070](https://github.com/googleapis/java-genai/commit/701d0706a0d6ffea88ba1d9b88406970789ef1f9))


### Bug Fixes

* add deprecation warnings to Imagen generate_images, edit_images, generate_videos (if using prompt/text/image args), LiveConnectConfig.GenerationConfig which will be removed in the next major version ([fadd4ce](https://github.com/googleapis/java-genai/commit/fadd4ce9d5a9070d318f645b041041c993d6cc43))

## [1.62.0](https://github.com/googleapis/java-genai/compare/v1.61.0...v1.62.0) (2026-07-16)


### Features

* Add history config. ([d105c2a](https://github.com/googleapis/java-genai/commit/d105c2a65af238a2fdae572254270bc5816a08e9))
* Populate per-modality prompt token count in embedding responses for gemini-embedding-2 ([4893b4a](https://github.com/googleapis/java-genai/commit/4893b4a688c8d8f4c8be0a55bd67beda2718c33a))

## [1.61.0](https://github.com/googleapis/java-genai/compare/v1.60.0...v1.61.0) (2026-07-09)


### Features

* Add response_format and Translation_config in GenerationConfig ([e8471bf](https://github.com/googleapis/java-genai/commit/e8471bfa0ce73328e0c3beb748d7335657814547))
* Add Tool.exa_ai_search for Gemini Enterprise API ([e8471bf](https://github.com/googleapis/java-genai/commit/e8471bfa0ce73328e0c3beb748d7335657814547))
* voice consent signature types across all SDK languages. ([abcf4bb](https://github.com/googleapis/java-genai/commit/abcf4bb55883c6a7cb26c488c6a737c22aa40a71))

## [1.60.0](https://github.com/googleapis/java-genai/compare/v1.59.0...v1.60.0) (2026-06-24)


### Features

* Add ComputerUse.disabled_safety_policies ([d99c37a](https://github.com/googleapis/java-genai/commit/d99c37a2967f5f9e2ccd2e6b9e358c19b4ece9b2))


### Documentation

* fix typos across docstrings ([88f6e06](https://github.com/googleapis/java-genai/commit/88f6e069a97c2f6115e2e3f0cecbd8a393d026bb))

## [1.59.0](https://github.com/googleapis/java-genai/compare/v1.58.0...v1.59.0) (2026-06-17)


### Features

* Add audioOffset to VoiceActivity ([3d5a51b](https://github.com/googleapis/java-genai/commit/3d5a51bee396c927bbea43c1dbe3f1ef60ca4c19))
* Add interimInputTranscription to LiveServerContent ([3d5a51b](https://github.com/googleapis/java-genai/commit/3d5a51bee396c927bbea43c1dbe3f1ef60ca4c19))
* Add LanguageAuto, LanguageHints, and adaptationPhrases to AudioTranscriptionConfig ([3d5a51b](https://github.com/googleapis/java-genai/commit/3d5a51bee396c927bbea43c1dbe3f1ef60ca4c19))


### Documentation

* announce Automatic Function Calling (AFC) upcoming breaking change warning ([fb2a9b4](https://github.com/googleapis/java-genai/commit/fb2a9b48a68753e628fd46957c3c680f7c95db0e))
* Clarify Live API START/END_SENSITIVITY_HIGH/LOW defaults are different in Gemini Live and Gemini Enterprise Agent Platform Live API ([b2e8024](https://github.com/googleapis/java-genai/commit/b2e802463ca8df88383624e6024f9abb3e1584c7)), closes [#2555](https://github.com/googleapis/java-genai/issues/2555)
* Update to latest Gemini models in the examples ([ef1fa86](https://github.com/googleapis/java-genai/commit/ef1fa868d518019d24af3501021af37c73aa8f5f))

## [1.58.0](https://github.com/googleapis/java-genai/compare/v1.57.0...v1.58.0) (2026-06-10)


### Features

* Add custom OkHttpClient support in ClientOptions ([a6913fa](https://github.com/googleapis/java-genai/commit/a6913fa9c12abc594ed3103088a1dc30c9c93447))
* Add ServiceTier to UsageMetadata ([df1288b](https://github.com/googleapis/java-genai/commit/df1288b41fb885186781caa62321085034cac6eb))
* Improve performance of local tokenizer ([d065597](https://github.com/googleapis/java-genai/commit/d0655970a9381a57ba6e12a82c290fb8cae86130))

## [1.57.0](https://github.com/googleapis/java-genai/compare/v1.56.0...v1.57.0) (2026-06-04)


### Features

* Add Agent Platform MCP support to async generate_content ([0b20c55](https://github.com/googleapis/java-genai/commit/0b20c55216d5b701ecf1758ac47df8ada591c6f8))
* Add transcription language code. ([0d7fcfa](https://github.com/googleapis/java-genai/commit/0d7fcfacedd1612e049f4aeb02919c3460714dfb))
* Add TranslationConfig for live translation. ([ed7efcf](https://github.com/googleapis/java-genai/commit/ed7efcffdfc27fa00c4525848c675b097c415967))
* Support ReinforcementTuning in GenAI SDK including ValidateReward API method. ([05a7a3a](https://github.com/googleapis/java-genai/commit/05a7a3ac367ade7a3abd30c31de1767a0c191b18))


### Documentation

* A comment for field `enable_widget` in message `GoogleMaps` is changed ([c630c08](https://github.com/googleapis/java-genai/commit/c630c084a9411fa359a83fd80de77b1bb30b1db6))
* A comment for field `google_maps_widget_context_token` in message `GroundingMetadata` is changed ([c630c08](https://github.com/googleapis/java-genai/commit/c630c084a9411fa359a83fd80de77b1bb30b1db6))

## [1.56.0](https://github.com/googleapis/java-genai/compare/v1.55.0...v1.56.0) (2026-05-28)


### Features

* additional computer_use field support for vertex. ([94671df](https://github.com/googleapis/java-genai/commit/94671dfeafceba01e8892eb1a0dc550fd0ac8e61))
* Support Reinforcement Tuning in GenAI SDK ([c0248fb](https://github.com/googleapis/java-genai/commit/c0248fb0c957457f9bdedc2695dd8177eaa8a514))

## [1.55.0](https://github.com/googleapis/java-genai/compare/v1.54.0...v1.55.0) (2026-05-21)


### Features

* add `enable_prompt_injection_detection` for Computer Use feature for the Gemini API. ([1a496a7](https://github.com/googleapis/java-genai/commit/1a496a722d19cd2d981007f969a9e5361d667962))
* add new fields ([d4b0867](https://github.com/googleapis/java-genai/commit/d4b0867de323902cad5e8c7e4085a937f6c4aa25))

## [1.54.0](https://github.com/googleapis/java-genai/compare/v1.53.0...v1.54.0) (2026-05-20)


### ⚠ BREAKING CHANGES

* Remove the experimental Interactions module. This feature will be supported in the future.

### Features

* Add more details to the ApiResponse error message ([c429c2b](https://github.com/googleapis/java-genai/commit/c429c2b11538eee98cf3ace98c0d3c92145c001b))
* support Blocking FunctionCall in Live API in AgentPlatform (Vertex) ([0d1cc9c](https://github.com/googleapis/java-genai/commit/0d1cc9c39b3f9f7f7d722cbafdcd478c3492f7c7))


### Bug Fixes

* Missing jackson-module-kotlin in classpath ([0849b86](https://github.com/googleapis/java-genai/commit/0849b863ff42f91e5086c4b95fb2ad2b985a6cb2))
* request level timeout is ignored in favor of client level timeout ([c9464b5](https://github.com/googleapis/java-genai/commit/c9464b5fea4ad8f5cf50b682ecc6d79f8eb071c0))
* request URL is incorrectly rewritten when baseUrl is configured as a proxy address ([400776d](https://github.com/googleapis/java-genai/commit/400776d150a7e0e445ea361a8b50096a936071e1))


### Documentation

* Update the README ([beb39f7](https://github.com/googleapis/java-genai/commit/beb39f79194682e1ddd355219760adeedd4c0f1a))

## [1.53.0](https://github.com/googleapis/java-genai/compare/v1.52.0...v1.53.0) (2026-05-05)


### Features

* [Python] Multimodal file search ([b12cd29](https://github.com/googleapis/java-genai/commit/b12cd29933be12951f159052ec519480f6559fe3))
* Multimodal file search ([aaf0c40](https://github.com/googleapis/java-genai/commit/aaf0c40d15cc9c8a128d75c7fa71c6f9fb6ea480))

## [1.52.0](https://github.com/googleapis/java-genai/compare/v1.51.0...v1.52.0) (2026-04-30)


### Features

* [Interactions] Add FileCitation.{custom_metadata,media_id,page_number} ([a09716e](https://github.com/googleapis/java-genai/commit/a09716e170ff952c7587dc8a16c06852219c725e))
* Add `output_info` to `BatchJob` ([e337ba9](https://github.com/googleapis/java-genai/commit/e337ba96df0ce919fe90481c2324e7c5505a2101))
* Add ImageResizeMode for GenerateVideos ([e089fcb](https://github.com/googleapis/java-genai/commit/e089fcb3d99a03cc1ecb7786b8ef58966c25ac4d))
* Add new Gemini Deep Research agent models ([88d7019](https://github.com/googleapis/java-genai/commit/88d7019fee1be2445c070b3d2fdc23f891764fb0))
* Add Vertex Dataset input and output options for batch jobs ([612601d](https://github.com/googleapis/java-genai/commit/612601da1c5b26f7650bc148124cb568ee52af67))
* **interaction-api:** Add grounding tool usage breakdown to Interaction Usage. ([bc2f815](https://github.com/googleapis/java-genai/commit/bc2f815b8bd9a9a4f439ca2619fb9208fe3867bd))
* introduce enterprise and GOOGLE_GENAI_USE_ENTERPRISE ([97adcd9](https://github.com/googleapis/java-genai/commit/97adcd91cbe9b7c13ed6dfdf476d709b99804572))
* Replace the more ambiguous rate field with sample_rate. ([d762b6e](https://github.com/googleapis/java-genai/commit/d762b6e2fd91e11201dfc84d856fbd2a8e657951))


### Documentation

* replace Vertex AI with Gemini Enterprise Agent Platform ([84c1d43](https://github.com/googleapis/java-genai/commit/84c1d4328fd3827e26f5d1a2367435fa6ab12a35))
* update doc string to replace `Vertex AI` with `Gemini Enterprise Agent Platform`, update method error message to replace `Vertex AI` with `Gemini Enterprise Agent Platform (previously known as Vertex AI)`, update converter error message to replace `Vertex AI` with `Gemini Enterprise Agent Platform` ([c5aefa7](https://github.com/googleapis/java-genai/commit/c5aefa754b75330d018993866d798c3dec23a19a))
* update Gemini Enterprise Agent Platform home page url ([7b46a6f](https://github.com/googleapis/java-genai/commit/7b46a6fdd08a6a80dc2f2bfe8b194264fca2191f))

## [1.51.0](https://github.com/googleapis/java-genai/compare/v1.50.0...v1.51.0) (2026-04-16)


### Features

* Add gemini-3.1-flash-tts-preview model to options ([d9a5733](https://github.com/googleapis/java-genai/commit/d9a573332ebefdf385a088360bf3eb5cc889a5a2))


### Bug Fixes

* ResponseStream fails to parse error message and multi-line SSE data payloads ([3a1cb22](https://github.com/googleapis/java-genai/commit/3a1cb226bc31f5528a56a2d9fd62fcfe89ca77e1))


## [1.50.0](https://github.com/googleapis/java-genai/compare/v1.49.0...v1.50.0) (2026-04-14)


### Features

* [Experimental] Add interactions support. ([abc1ee4](https://github.com/googleapis/java-genai/commit/abc1ee4b47c1af5fe7da9f98ce64fe4c7e3fcec7))
* Add "eu" as a supported service location for Vertex AI platform. ([78e1bc1](https://github.com/googleapis/java-genai/commit/78e1bc19d154ba5dad4e4986a9d6e7f8a6c585b8))
* Add Live Avatar new fields ([8e8146a](https://github.com/googleapis/java-genai/commit/8e8146a3a8d6d37e8fe691a6f96e7fd2b055d988))
* Add webhook_config to batches.create() and models.generate_videos() ([ac0e49e](https://github.com/googleapis/java-genai/commit/ac0e49e187ecbda2b58d10e60161b3ab6fd24667))

### Bug Fixes

* fix broken javadoc by switching to dokka. ([4b76baf](https://github.com/googleapis/java-genai/commit/4b76baf1c1f6f8d802169fc138b90098c416bf42))
* internal workflow change ([b80b142](https://github.com/googleapis/java-genai/commit/b80b1425359952ad1db25a3b5e5606cf5e6c6b5e))

## [1.49.0](https://github.com/googleapis/java-genai/compare/v1.48.0...v1.49.0) (2026-04-14)


### Bug Fixes

* fix broken javadoc by switching to dokka. ([4b76baf](https://github.com/googleapis/java-genai/commit/4b76baf1c1f6f8d802169fc138b90098c416bf42))
* internal workflow change ([b80b142](https://github.com/googleapis/java-genai/commit/b80b1425359952ad1db25a3b5e5606cf5e6c6b5e))

## [1.48.0](https://github.com/googleapis/java-genai/compare/v1.47.0...v1.48.0) (2026-04-13)


### Features

* [Experimental] Add interactions support. ([abc1ee4](https://github.com/googleapis/java-genai/commit/abc1ee4b47c1af5fe7da9f98ce64fe4c7e3fcec7))
* Add "eu" as a supported service location for Vertex AI platform. ([78e1bc1](https://github.com/googleapis/java-genai/commit/78e1bc19d154ba5dad4e4986a9d6e7f8a6c585b8))
* Add Live Avatar new fields ([8e8146a](https://github.com/googleapis/java-genai/commit/8e8146a3a8d6d37e8fe691a6f96e7fd2b055d988))
* Add webhook_config to batches.create() and models.generate_videos() ([ac0e49e](https://github.com/googleapis/java-genai/commit/ac0e49e187ecbda2b58d10e60161b3ab6fd24667))

## [1.47.0](https://github.com/googleapis/java-genai/compare/v1.46.0...v1.47.0) (2026-04-08)


### Documentation

* Remove deprecated product recontext model samples from docstrings ([6f73c4a](https://github.com/googleapis/java-genai/commit/6f73c4a996f5ccdc1f2b73000c849cadcdeb8a62))

## [1.46.0](https://github.com/googleapis/java-genai/compare/v1.45.0...v1.46.0) (2026-04-01)


### Bug Fixes

* Fix service_tier enums. ([d4641e4](https://github.com/googleapis/java-genai/commit/d4641e422c4dff90fc6a62cdbbe3e0d634b64740))

## [1.45.0](https://github.com/googleapis/java-genai/compare/v1.44.0...v1.45.0) (2026-03-28)


### Features

* Add consent_audio and voice_consent_signature and AsyncSession.setup_complete ([959c01b](https://github.com/googleapis/java-genai/commit/959c01bb6ea75d4a498a6781f52d8741f3bade94))
* Add labels field to Veo configs ([86f235a](https://github.com/googleapis/java-genai/commit/86f235af5751234c433236b93c92dc1d05e479bc))
* Add model_status to GenerateContentResponse (Gemini API only) ([6c35249](https://github.com/googleapis/java-genai/commit/6c352493d503fb98e7738af3ea88ad7556b19a10))
* Add part_metadata in Part (Gemini API only) ([6c35249](https://github.com/googleapis/java-genai/commit/6c352493d503fb98e7738af3ea88ad7556b19a10))
* Add service tier to GenerateContent. ([5f61a16](https://github.com/googleapis/java-genai/commit/5f61a168d697588c2878461976cb31912cee9b3c))
* **genai:** add TURN_INCLUDES_AUDIO_ACTIVITY_AND_ALL_VIDEO to TurnCoverage ([dbc4c33](https://github.com/googleapis/java-genai/commit/dbc4c33887d8d66cca0e474fde5faa8e98e13802))
* support hyperparameters in distillation tuning ([fdedc74](https://github.com/googleapis/java-genai/commit/fdedc744dc3d447e94859c59379748286066353c))
* Support rendered_parts in GroundingSupport ([6c35249](https://github.com/googleapis/java-genai/commit/6c352493d503fb98e7738af3ea88ad7556b19a10))


### Bug Fixes

* support us region routing ([3296bfe](https://github.com/googleapis/java-genai/commit/3296bfe392dc685a499a3c1c8477b23674089d77))

## [1.44.0](https://github.com/googleapis/java-genai/compare/v1.43.0...v1.44.0) (2026-03-18)


### Features

* Support include_server_side_tool_invocations for genai. ([d92fdb1](https://github.com/googleapis/java-genai/commit/d92fdb167b1c06ae0dc3cbe8ad0c4c903a29f2ee))

## [1.43.0](https://github.com/googleapis/java-genai/compare/v1.42.0...v1.43.0) (2026-03-12)


### Features

* Add inference_generation_config to EvaluationConfig for Tuning ([c9632f0](https://github.com/googleapis/java-genai/commit/c9632f024d80f0ede17b6a4df423c33cd09c6fa9))
* Allow custom endpoints for authentication with Vertex AI in Java ([5b38728](https://github.com/googleapis/java-genai/commit/5b3872897a68d00f536b94bb11bb580c45e8cd55))
* enable language code for audio transcription config in Live API for Vertex AI ([fb034ff](https://github.com/googleapis/java-genai/commit/fb034ff044d3c73721f3253845ac5e2c00e8d262))

## [1.42.0](https://github.com/googleapis/java-genai/compare/v1.41.0...v1.42.0) (2026-03-04)


### Features

* Update data types from discovery doc. ([850d527](https://github.com/googleapis/java-genai/commit/850d527dd945a040c2aa9a50f82060c53fde4d64))


### Bug Fixes

* initialize comprehensive and curated history in constructor ([f74a426](https://github.com/googleapis/java-genai/commit/f74a426adcf282f726a49b38958c4df3982a2d0d))

## [1.41.0](https://github.com/googleapis/java-genai/compare/v1.40.0...v1.41.0) (2026-02-26)


### Features

* Add Image Grounding support to GoogleSearch tool ([0daefbc](https://github.com/googleapis/java-genai/commit/0daefbc3ea09a341162ff95b68bf7f2e25fa41ea))
* enable server side MCP and disable all other AFC when server side MCP is configured. ([498a2c4](https://github.com/googleapis/java-genai/commit/498a2c422dabb493d9b3b133b88156e5b44abae0))
* examples ([917aee0](https://github.com/googleapis/java-genai/commit/917aee09737fec695fdb4fb665e6aaebfcf0a2fc))
* initial integration ([917aee0](https://github.com/googleapis/java-genai/commit/917aee09737fec695fdb4fb665e6aaebfcf0a2fc))
* set up pom + fix test ([917aee0](https://github.com/googleapis/java-genai/commit/917aee09737fec695fdb4fb665e6aaebfcf0a2fc))


### Bug Fixes

* use `NonClosingDelegatingHttpClient` ([917aee0](https://github.com/googleapis/java-genai/commit/917aee09737fec695fdb4fb665e6aaebfcf0a2fc))


### Documentation

* explain how to run tests ([4f6a811](https://github.com/googleapis/java-genai/commit/4f6a8112e8513bed34a5d35a16f21459006944c3))

## [1.40.0](https://github.com/googleapis/java-genai/compare/v1.39.0...v1.40.0) (2026-02-19)


### Features

* Add `registerFiles` for Java. ([ce0b638](https://github.com/googleapis/java-genai/commit/ce0b6389330762ba649d25fc40d52b926232e7d1))
* Add UnifiedMetric support to Vertex Tuning evaluation config ([a28ebfc](https://github.com/googleapis/java-genai/commit/a28ebfc3ddff73b9c998015a0d6d78bb6171b2aa))
* Support multimodal embedding for Gemini Embedding 2.0 and support MaaS models in Models.embed_content() (Vertex AI API) ([23a7913](https://github.com/googleapis/java-genai/commit/23a7913309416b09e4d8fb39d704b5dc26aa22f1))

## [1.39.0](https://github.com/googleapis/java-genai/compare/v1.38.0...v1.39.0) (2026-02-07)


### Features

* Support encryption_spec in tuning job creation configuration for GenAI SDK ([7a4fb51](https://github.com/googleapis/java-genai/commit/7a4fb51127dd9cba8e32587866ae03608505b2bd))

## [1.38.0](https://github.com/googleapis/java-genai/compare/v1.37.0...v1.38.0) (2026-02-05)


### Features


### Bug Fixes

* 'No SLF4J providers were found' on examples ([97fa11f](https://github.com/googleapis/java-genai/commit/97fa11f7166b88b5d85dd6450ba345af7310b975))
* Make Apache HTTP Components an optional Maven dependency in GenAI. ([a01e464](https://github.com/googleapis/java-genai/commit/a01e464573d0e7eea093734fcaad2d824173b41c))
* Replace System .err & .out with correct (JUL) Logging in GenAI AsyncLive. ([1f756d6](https://github.com/googleapis/java-genai/commit/1f756d6a52b600f33793f898f30dd5cadaa52d23))

## [1.37.0](https://github.com/googleapis/java-genai/compare/v1.36.0...v1.37.0) (2026-01-30)


### Features

* Support distillation tuning ([cec1b88](https://github.com/googleapis/java-genai/commit/cec1b88ab5a8d5cb801f4db19ce73f3f01732c70))
* Support OSS Tuning in GenAI SDK ([868d8ed](https://github.com/googleapis/java-genai/commit/868d8edee6a449937ed8b74f909071d8496fc68f))


### Bug Fixes

* Add metadata in batch inlined response ([c80dd07](https://github.com/googleapis/java-genai/commit/c80dd070d9f23ec6463e7e704f003ffb4dba354c))

## [1.36.0](https://github.com/googleapis/java-genai/compare/v1.35.0...v1.36.0) (2026-01-22)


### Features

* Add ModelArmorConfig support for prompt and response sanitization via the Model Armor service ([9c77a8f](https://github.com/googleapis/java-genai/commit/9c77a8f05959b205e025c70eb794740ac2e1724b))

## [1.35.0](https://github.com/googleapis/java-genai/compare/v1.34.0...v1.35.0) (2026-01-14)


### Features

* voice activity support ([5ffcf2b](https://github.com/googleapis/java-genai/commit/5ffcf2b20c95bf7cd84070700383b105e849d7a3))

## [1.34.0](https://github.com/googleapis/java-genai/compare/v1.33.0...v1.34.0) (2026-01-08)


### Features

* Add gemini-3-pro-preview support for local tokenizer ([40480f4](https://github.com/googleapis/java-genai/commit/40480f4e784f076be787c0c3213918e88ffc4296))


### Documentation

* Update Virtual Try-On model id in samples and docstrings ([e349635](https://github.com/googleapis/java-genai/commit/e349635621abe4b27a88a30e2f7c1ad960851767))

## [1.33.0](https://github.com/googleapis/java-genai/compare/v1.32.0...v1.33.0) (2026-01-07)

**Note:** The artifacts for this version were not published to Maven. Please upgrade directly to version **1.34.0**.

## [1.32.0](https://github.com/googleapis/java-genai/compare/v1.31.0...v1.32.0) (2025-12-17)


### Features

* Add minimal and medium thinking levels. ([ecfadfe](https://github.com/googleapis/java-genai/commit/ecfadfe6717870d1ea403091863d16cec5fcff79))
* Add PersonGeneration to ImageConfig for Vertex Gempix ([d8a4c43](https://github.com/googleapis/java-genai/commit/d8a4c432e5024bd171cf4b791925a40b285d7793))
* Add ultra high resolution to the media resolution in Parts. ([7c9b7f6](https://github.com/googleapis/java-genai/commit/7c9b7f62275487183b7f5ded4db40af9a4422a67))
* support multi speaker for Vertex AI ([c50e47b](https://github.com/googleapis/java-genai/commit/c50e47bfba44d7bd979b37b7c4b024424c08c29a))

## [1.31.0](https://github.com/googleapis/java-genai/compare/v1.30.0...v1.31.0) (2025-12-11)


### Features

* Add enableEnhancedCivicAnswers feature in GenerateContentConfig ([0570478](https://github.com/googleapis/java-genai/commit/05704781fa7627efb5f4486b0a8763698bd6e6f2))
* Add IMAGE_RECITATION and IMAGE_OTHER enum values to FinishReason ([26c3c35](https://github.com/googleapis/java-genai/commit/26c3c351fde231c943a3695af35961535923c8b1))
* Add voice activity detection signal. ([d1ca685](https://github.com/googleapis/java-genai/commit/d1ca6854006248e1eab10212d1b1dade56e9b158))


### Documentation

* Add an example for ClientOptions usage ([0a8a26e](https://github.com/googleapis/java-genai/commit/0a8a26e0e75e791c2a99b012aba5c9bc09430cd7))

## [1.30.0](https://github.com/googleapis/java-genai/compare/v1.29.0...v1.30.0) (2025-12-08)


### Features

* Add ProxyOptions in ClientOptions for configuring proxies ([eafdf79](https://github.com/googleapis/java-genai/commit/eafdf791f9beea50b6944a8f2118e9a1934f3a17))
* Ephemeral token for Gemini Live API support in Java ([4ce094b](https://github.com/googleapis/java-genai/commit/4ce094b015e39574976086fb5c84a468481794b8))
* Support ReplicatedVoiceConfig ([dbe314d](https://github.com/googleapis/java-genai/commit/dbe314de08a2a9b60f72ca4e67464a6f704c1ccb))

## [1.29.0](https://github.com/googleapis/java-genai/compare/v1.28.0...v1.29.0) (2025-12-03)


### Features

* Add empty response for tunings.cancel() ([57218f5](https://github.com/googleapis/java-genai/commit/57218f56512ac6221a72f930d95a07dac2209cf6))


### Bug Fixes

* Match the versions of the Java Protobuf and Google API Common dependencies (com.google.protobuf:protobuf-java:3.25.5 & com.google.api:api-common:2.45.0) with Google Cloud Java SDKs. ([6c37f58](https://github.com/googleapis/java-genai/commit/6c37f5858f81f4bfd338c92c712d45222670e24b))


### Documentation

* Recommend using response_json_schema in error messages and docstrings. ([6b952e9](https://github.com/googleapis/java-genai/commit/6b952e949d46ae9d2123045a8dd741305c50a2ce))

## [1.28.0](https://github.com/googleapis/java-genai/compare/v1.27.0...v1.28.0) (2025-11-17)


### Features

* add display name to FunctionResponseBlob ([8db8c57](https://github.com/googleapis/java-genai/commit/8db8c576247813991110e6ea10df999b756771ae))
* add display name to FunctionResponseFileData ([f5ee8b7](https://github.com/googleapis/java-genai/commit/f5ee8b7744d7a729ac83c9072882c52345841625))
* Add generate_content_config.thinking_level ([a47df92](https://github.com/googleapis/java-genai/commit/a47df920d935ba6e8e9751c0a50c0a2bb36c4189))
* Add image output options to ImageConfig for Vertex ([3eac0b8](https://github.com/googleapis/java-genai/commit/3eac0b87c4e45e99123d7e321eb7d77007367b19))
* Add part.media_resolution ([a47df92](https://github.com/googleapis/java-genai/commit/a47df920d935ba6e8e9751c0a50c0a2bb36c4189))
* support Function call argument streaming for all languages ([f310452](https://github.com/googleapis/java-genai/commit/f3104521fc0cc934c2f5e29dedd8e22970a99897))
* support upload to file search stores ([7862ce3](https://github.com/googleapis/java-genai/commit/7862ce38e950e3e6ff269e4f571474c42f4b19e4))

## [1.27.0](https://github.com/googleapis/java-genai/compare/v1.26.0...v1.27.0) (2025-11-12)


### Features

* Add `images()` convenience method to `GenerateImagesResponse` ([155df8d](https://github.com/googleapis/java-genai/commit/155df8d25bdbcf1e6ef4b9859b5be28dfe9f943e))
* Add EvaluationConfig support to tune() in Java ([795cf73](https://github.com/googleapis/java-genai/commit/795cf73d87894243d06c793262bed9b488167f95))
* Automatically set response type in FunctionDeclaration during the AFC ([5ce99df](https://github.com/googleapis/java-genai/commit/5ce99df9136b1606fed3f385ff68b4ef84e931eb))
* Support overriding the max read length in the JSON parser ([29d2fca](https://github.com/googleapis/java-genai/commit/29d2fcac0202bd8ba81c0973f172432b18bc3f79))


### Bug Fixes

* Add missing fields to the model types ([7b7b41f](https://github.com/googleapis/java-genai/commit/7b7b41f05b21a37c4ce9bd712a28d9432d07105f))
* Fix base_steps parameter for recontext_image ([85aaa79](https://github.com/googleapis/java-genai/commit/85aaa79121489181879f1e0ad84d683c1d000f53))
* Fix models.list() filter parameter ([123ada5](https://github.com/googleapis/java-genai/commit/123ada51cba5de22ec755716e551f398a6210a38))


### Documentation

* Add README for Files API ([6d206aa](https://github.com/googleapis/java-genai/commit/6d206aaf3f85cf1460418ddabcd1b6cd07693357))

## [1.26.0](https://github.com/googleapis/java-genai/compare/v1.25.0...v1.26.0) (2025-11-05)


### Features

* Add clearXxx methods to data type builders ([a4900c9](https://github.com/googleapis/java-genai/commit/a4900c97ec7c256b45b729ae68404aea4fbf5830))
* add complete stats to BatchJob ([659c65c](https://github.com/googleapis/java-genai/commit/659c65cc777c35ae5dc8ef84caf00f4aa30bb3db))
* Add FileSearch tool and associated FileSearchStore management APIs ([8ada6ef](https://github.com/googleapis/java-genai/commit/8ada6efb0c2b2a2231acc08c952e2fc76e20a29d))
* Add image_size to ImageConfig (Early Access Program) ([c1af981](https://github.com/googleapis/java-genai/commit/c1af981dc19fad22db68126ec6153d9fa20ec734))
* Added phish filtering feature. ([ed4e12c](https://github.com/googleapis/java-genai/commit/ed4e12c44e9fec3c2131a52d995cb0602dc246a0))
* Return response headers for generateContentStream ([82a8118](https://github.com/googleapis/java-genai/commit/82a8118968bb5da37ec81dce83580bd86767bf62))
* Support lists as function parameters in AFC (fixes [#527](https://github.com/googleapis/java-genai/issues/527)) ([452d2e5](https://github.com/googleapis/java-genai/commit/452d2e50a6c13ab94d5de380d32dcb164379a2cb))


### Bug Fixes

* disable AFC when there are AFC incompatible tool presented. ([6099d87](https://github.com/googleapis/java-genai/commit/6099d871ff703606dffbf533a231869725f32bc6))


### Documentation

* add blank line before version update marker ([82616c2](https://github.com/googleapis/java-genai/commit/82616c23be6cf7295049026985d105c5c2993c7a))
* Update Java SDK README spacing ([82616c2](https://github.com/googleapis/java-genai/commit/82616c23be6cf7295049026985d105c5c2993c7a))

## [1.25.0](https://github.com/googleapis/java-genai/compare/v1.24.0...v1.25.0) (2025-10-29)


### Features

* Add safety_filter_level and person_generation for Imagen upscaling ([09a8075](https://github.com/googleapis/java-genai/commit/09a80754b202fdf903039341f5266f62d9b879cb))
* Add support for preference optimization tuning in the SDK. ([5d4123c](https://github.com/googleapis/java-genai/commit/5d4123c0391d443e94bb1e81524ccae8779462d7))
* Added Operations.get which is a generic method which will handle all Operation types. ([c1dc32f](https://github.com/googleapis/java-genai/commit/c1dc32f84d0e4d14a16345dcb404c8b2bef05338))
* Pass file name to the backend when uploading with a file path ([081a9a6](https://github.com/googleapis/java-genai/commit/081a9a6a67d1ba542edb1d1330dfa56579204a43))
* support default global location when not using api key with vertexai backend ([f9028a7](https://github.com/googleapis/java-genai/commit/f9028a71d4e736a8dc97daa54e6e4275b5016abd))
* Support retries in API requests ([3d5de00](https://github.com/googleapis/java-genai/commit/3d5de000277eb0da172d6b19795c6f2d4b88c213))


### Documentation

* Add docstring for classes and fields that are not supported in Gemini or Vertex API ([7a03dac](https://github.com/googleapis/java-genai/commit/7a03dac0a4e3388f98be199765794fcf511bfe83))
* Add docstring for enum classes that are not supported in Gemini or Vertex API ([830a12f](https://github.com/googleapis/java-genai/commit/830a12f3dcbb8beb1dd5ff3ff82f6b19ebb2af93))
* Add documentation for the retry behavior ([4fbcf51](https://github.com/googleapis/java-genai/commit/4fbcf514321fdc2cbee1393fc6babe33fd0e5e74))

## [1.24.0](https://github.com/googleapis/java-genai/compare/v1.23.0...v1.24.0) (2025-10-22)


### Features

* Add enable_enhanced_civic_answers in GenerationConfig ([684a2c5](https://github.com/googleapis/java-genai/commit/684a2c5b582fa4ca13cb9cfe819ef759778101b0))
* support createEmbeddings in Batches.java ([8947f6f](https://github.com/googleapis/java-genai/commit/8947f6fc20fbdd90a7d17071dee1bd2e5bea0c3e))
* support jailbreak in HarmCategory and BlockedReason ([3dab40b](https://github.com/googleapis/java-genai/commit/3dab40bc367168ed48d8d1acfb278f5bc6edb83f))


### Bug Fixes

* Make async methods in Batches module truly non-blocking ([f2ae75a](https://github.com/googleapis/java-genai/commit/f2ae75ac364702f483c376e458a120d1ffa93b17))
* Make async methods in Caches, Tuning, and Operations modules truly non-blocking ([db56239](https://github.com/googleapis/java-genai/commit/db56239bbebbfe3cb95e00d2d3eac253b76f22fe))
* Make async methods in Models module truly non-blocking ([c205d01](https://github.com/googleapis/java-genai/commit/c205d0172ca40e01f7d8de17a3bc9d38eeb5fc21))

## [1.23.0](https://github.com/googleapis/java-genai/compare/v1.22.0...v1.23.0) (2025-10-15)


### Features

* Support video extension for Veo on Gemini Developer API ([b398509](https://github.com/googleapis/java-genai/commit/b398509697a3e9aa27bad5e804382c5a4db333ab))

## [1.22.0](https://github.com/googleapis/java-genai/compare/v1.21.0...v1.22.0) (2025-10-10)


### Features

* Enable Google Maps tool for Genai. ([a4baf3c](https://github.com/googleapis/java-genai/commit/a4baf3c610ddcb1ed36c1501fcb2248b5a6bd610))
* Support enableWidget feature in GoogleMaps ([aefbd5c](https://github.com/googleapis/java-genai/commit/aefbd5c1519f453cd2fe158a2765c195a9454322))
* Support Gemini batch inline request's metadata and add test coverage to safety setting ([17033b3](https://github.com/googleapis/java-genai/commit/17033b38a93d6952b29699f5a4c79ed9dd862976))

## [1.21.0](https://github.com/googleapis/java-genai/compare/v1.20.0...v1.21.0) (2025-10-08)


### Features

* Add `NO_IMAGE` enum value to `FinishReason` ([6b00c0b](https://github.com/googleapis/java-genai/commit/6b00c0b7dc8c85fcefc5aac643c3588048317614))
* Add labels field to Imagen configs ([e69cf68](https://github.com/googleapis/java-genai/commit/e69cf68583ca581f1a7fad89b04292036433cdb4))
* Add thinking_config for live ([274c21d](https://github.com/googleapis/java-genai/commit/274c21d34310e630b9b4ad296b4c8314a4249d0c))
* Add utility methods for creating `FunctionResponsePart` and creating FunctionResponse `Part` with `FunctionResponseParts` ([af16a4c](https://github.com/googleapis/java-genai/commit/af16a4c994e0cc4e6fbc2cdbda825246df9aa253))
* Enable Ingredients to Video and Advanced Controls for Veo on Gemini Developer API (Early Access Program) ([4c42e65](https://github.com/googleapis/java-genai/commit/4c42e6527a7fe43c0b534e381d65b5d9650e8709))


### Bug Fixes

* Ensure Live server message are properly converted ([206dc88](https://github.com/googleapis/java-genai/commit/206dc88e3b220a875f784a507fc9470bc411de36))

## [1.20.0](https://github.com/googleapis/java-genai/compare/v1.19.0...v1.20.0) (2025-10-01)


### Features

* Add `ImageConfig` to `GenerateContentConfig` ([6fb5eba](https://github.com/googleapis/java-genai/commit/6fb5eba0e916ada8f300dd5ad333f269e9044ea3))

## [1.19.0](https://github.com/googleapis/java-genai/compare/v1.18.0...v1.19.0) (2025-09-30)


### Features

* expose session id in Live API ([b6d5389](https://github.com/googleapis/java-genai/commit/b6d5389899bd1443d5c508776dfe5909eb1d7400))
* rename ComputerUse tool (early access) ([4bbba2b](https://github.com/googleapis/java-genai/commit/4bbba2b53eedec0b28a5d98d7fc193683c565f50))

## [1.18.0](https://github.com/googleapis/java-genai/compare/v1.17.0...v1.18.0) (2025-09-25)


### Features

* Add FunctionResponsePart & ToolComputerUse.excludedPredefinedFunctions ([1a24bed](https://github.com/googleapis/java-genai/commit/1a24bedc752851236b0a7239a7dba7090e4ac4e8))
* Support Imagen 4 Ingredients on Vertex ([b5eed8d](https://github.com/googleapis/java-genai/commit/b5eed8d1323a3d37b53c1d8c5c5557392ce7ed44))


### Bug Fixes

* Expose `JOB_STATE_RUNNING` and `JOB_STATE_EXPIRED` for Gemini Batches states ([c5b4fdf](https://github.com/googleapis/java-genai/commit/c5b4fdf58b9d0d74efdd2c7e740bed8b6b661c99))
* initialization of `pre_tuned_model_checkpoint_id` from tuning config. ([c293633](https://github.com/googleapis/java-genai/commit/c293633a8fe298668f030ba3b257347a8fd0eedf))
* Make async generateContent and generateContentStream truly non-blocking ([5cb18fd](https://github.com/googleapis/java-genai/commit/5cb18fd4f07f9b1f21efb82fe961e473325f6257))
* only run unit tests in github action ([9b2861b](https://github.com/googleapis/java-genai/commit/9b2861bb79d50c10c152aa010bedf0bc48a04ad8))

## [1.17.0](https://github.com/googleapis/java-genai/compare/v1.16.0...v1.17.0) (2025-09-16)


### Features

* Add 'turn_complete_reason' and 'waiting_for_input' fields. ([5bc4873](https://github.com/googleapis/java-genai/commit/5bc48732fd9281162942b158de34173343d7b179))
* Add `VideoGenerationMaskMode` enum for Veo 2 Editing ([e5c8277](https://github.com/googleapis/java-genai/commit/e5c82778586dfee4ed7d04a9eabb2a4d8eac6185))
* Add labels to create tuning job config ([695e17a](https://github.com/googleapis/java-genai/commit/695e17a7b1adebbccb1651d30b768d27f81c3977))
* generate the function_call class's converters ([38703c7](https://github.com/googleapis/java-genai/commit/38703c726606cbe1b6f5f5f4eb809310b0df94a8))
* java local tokenizer ([d774185](https://github.com/googleapis/java-genai/commit/d7741856cafd3b8e05803f7b452335fbc4ce8977))
* Support Veo 2 Editing on Vertex ([d401d3c](https://github.com/googleapis/java-genai/commit/d401d3cf6a5f9ef3d2a76a548eed9d218169170e))


### Bug Fixes

* Enable `id` field in `FunctionCall` for Vertex AI. ([3773fe7](https://github.com/googleapis/java-genai/commit/3773fe75007b9ce83692de0031853f0f607bff3e))
* update Live API audio example with better interruption handling ([cad8df9](https://github.com/googleapis/java-genai/commit/cad8df9c4edaf0806a641869fef6379ed05f0189))

## [1.16.0](https://github.com/googleapis/java-genai/compare/v1.15.0...v1.16.0) (2025-09-02)


### Features

* Add resolution field for Gemini Developer API Veo 3 generation ([eec410c](https://github.com/googleapis/java-genai/commit/eec410c5b68de471e9a824e61f0efb819841dfe6))
* add the response body for generateContent ([a011580](https://github.com/googleapis/java-genai/commit/a0115804e438bac120d5155c91ece53c79ada677))


### Documentation

* Refactor/update docstrings for Imagen and Veo ([2470101](https://github.com/googleapis/java-genai/commit/24701018feb91d147bf1817b04752e2595bf40ab))

## [1.15.0](https://github.com/googleapis/java-genai/compare/v1.14.0...v1.15.0) (2025-08-27)


### Features

* add `sdkHttpResponse.headers` to *Delete responses. ([4be038d](https://github.com/googleapis/java-genai/commit/4be038de86c782d103d21258db51055f35e5af21))
* Add output_gcs_uri to Imagen upscale_image ([7649467](https://github.com/googleapis/java-genai/commit/76494678d3937229778c5063b4f4ff340f977bba))
* add the response body for generateContent ([6e28ab4](https://github.com/googleapis/java-genai/commit/6e28ab4236565be61fb11e79ca9f2f31a2013598))
* add the response body for generateContent ([b2a5b3f](https://github.com/googleapis/java-genai/commit/b2a5b3f5a6ef7a8bb4d011980d90ffdc3c745603))
* Add VALIDATED mode into FunctionCallingConfigMode ([4bb8680](https://github.com/googleapis/java-genai/commit/4bb868046199d3249f75ede213ef7d77e0b7783f))
* Add VideoGenerationReferenceType enum for generate_videos ([df9d910](https://github.com/googleapis/java-genai/commit/df9d910537ec7de6188f777801b4d50e84cd91e7))
* Support GenerateVideosSource for Veo GenerateVideos ([c26af63](https://github.com/googleapis/java-genai/commit/c26af6396002cf21c0ed272290d44b09b6a41840))
* support tunings.cancel in the genai SDK for Python, Java, JS, and Go ([9982251](https://github.com/googleapis/java-genai/commit/9982251d2dd80d3151aefb4462d9e4864d8e064e))


### Documentation

* Refactor model IDs into a Constants class ([dacd787](https://github.com/googleapis/java-genai/commit/dacd7875d41f810e50f2655e5d0e62f031197e61))

## [1.14.0](https://github.com/googleapis/java-genai/compare/v1.13.0...v1.14.0) (2025-08-22)


### Features

* Add add_watermark field for recontext_image (Virtual Try-On, Product Recontext) ([5aacbc0](https://github.com/googleapis/java-genai/commit/5aacbc06435fb36fffde0c3641b3077493f13577))


### Bug Fixes

* Fix the bug that files.create doesn't return the upload URL correctly ([eb40c5f](https://github.com/googleapis/java-genai/commit/eb40c5f7f255b46a7a820da044e210127c7aac18))


### Documentation

* update TokensInfo docstring ([48eba7f](https://github.com/googleapis/java-genai/commit/48eba7fcb369537ca4266ec61107e016f7c242ed))

## [1.13.0](https://github.com/googleapis/java-genai/compare/v1.12.0...v1.13.0) (2025-08-18)


### Features

* expose JsonSerializable.stringToJsonNode to help user better use *JsonSchema fields. ([35d783b](https://github.com/googleapis/java-genai/commit/35d783b5d1655b6f0d52afefa633c608f39d4e01))
* Return response headers for all methods (except streaming methods) ([7e8b71b](https://github.com/googleapis/java-genai/commit/7e8b71b0769362a728e2bf9b93738563113a4edc))
* Support Imagen image segmentation on Vertex ([e2a561b](https://github.com/googleapis/java-genai/commit/e2a561b11b53f3a7cc30aacb4a0dcf6a26e01645))
* Support Veo 2 Reference Images to Video Generation on Vertex ([2f5580f](https://github.com/googleapis/java-genai/commit/2f5580fd1e78d6e8e4f371f291dacf98c7c617ef))

## [1.12.0](https://github.com/googleapis/java-genai/compare/v1.11.0...v1.12.0) (2025-08-13)


### Features

* enable continuous fine-tuning on a pre-tuned model in the SDK. ([e49d350](https://github.com/googleapis/java-genai/commit/e49d3509355f717d391a88b6ff1a6f4f6d83fddc))
* support document name in grounding metadata ([8273922](https://github.com/googleapis/java-genai/commit/8273922ebfbce4ffafa8993bcc6928b47b5ff821))
* Support exclude_domains in Google Search and Enterprise Web Search ([e975d28](https://github.com/googleapis/java-genai/commit/e975d284f78e0c9a3cd2199d304b4739bad36fe1))

## [1.11.0](https://github.com/googleapis/java-genai/compare/v1.10.0...v1.11.0) (2025-08-06)


### Features

* Add image_size field for Gemini Developer API Imagen 4 generation ([c50c755](https://github.com/googleapis/java-genai/commit/c50c755c08efbed5a62e1006890b1d0bd9956702))
* enable responseId for Gemini Developer API ([4912ff4](https://github.com/googleapis/java-genai/commit/4912ff421d6d3bc40edd70a939f71f5f33f58597))
* support extraBody in HttpOptions class ([036bac8](https://github.com/googleapis/java-genai/commit/036bac89fda15022ec4d9c5c73ba81ad0a6cc9be))
* Support image recontext on Vertex ([e7de8c8](https://github.com/googleapis/java-genai/commit/e7de8c83bbd2e7e37c2198c3501e2d5bee58c0a2))
* Support new enum types for UrlRetrievalStatus ([cb27222](https://github.com/googleapis/java-genai/commit/cb27222a7f7cdf442a7d6b61496709f7cf084a91))
* support response headers in Go for all methods. ([222b41e](https://github.com/googleapis/java-genai/commit/222b41e196afc13775cc22292a58567d7b4859fa))


### Bug Fixes

* Remove duplicate JavaTimeModule in JsonSerializable ([a7dbd4c](https://github.com/googleapis/java-genai/commit/a7dbd4c527456f20aa5d154bde14f74f6e66d174))


### Documentation

* Add Imagen and Veo to README ([cc0a0aa](https://github.com/googleapis/java-genai/commit/cc0a0aa28cae618acf617ab92819df78d80afea5))
* Add latest models features in README ([a2eccaf](https://github.com/googleapis/java-genai/commit/a2eccafae5c6c9b82341a148b572bf9bc80f241b))
* mark Client as thread safe and Chat as not thread safe ([be3e50e](https://github.com/googleapis/java-genai/commit/be3e50e4217780329c0636fd7f8a1b743e7f9597))

## [1.10.0](https://github.com/googleapis/java-genai/compare/v1.9.0...v1.10.0) (2025-07-23)


### Features

* Add image_size field for Vertex Imagen 4 generation ([950c0c6](https://github.com/googleapis/java-genai/commit/950c0c657f786039e3a301bf1237a57ae324ff62))
* Support API keys for VertexAI mode for Java SDK ([826c0dc](https://github.com/googleapis/java-genai/commit/826c0dca02e06fcb6c7980259b23e955db176ec6))
* Support http headers in GenerateContentResponse ([5282774](https://github.com/googleapis/java-genai/commit/528277406279d772c01ac2a48544962408ac235b))


### Bug Fixes

* Defer loading ADC when credentials is provided explicitly in Live API ([a540614](https://github.com/googleapis/java-genai/commit/a5406140aeaf9774265a5bcce79dae0707ed9287))
* **live:** Enhance security by moving api key from query parameters to header ([e48c7f1](https://github.com/googleapis/java-genai/commit/e48c7f1e73dadf5c5198f9b58cea322deb7a4ed0))
* Pager throws an exception if list request returns nothing(correct behavior is returning a Pager without any items in it) ([0a2301b](https://github.com/googleapis/java-genai/commit/0a2301b19fcd3e4d3694d42780da8f5ffe5f9207))


### Documentation

* Update README with latest features in Client ([dcf70cc](https://github.com/googleapis/java-genai/commit/dcf70cc64a93355cdc6a2eedf172399dd332750e))

## [1.9.0](https://github.com/googleapis/java-genai/compare/v1.8.0...v1.9.0) (2025-07-16)


### Features

* Add `addWatermark` parameter to the edit image configuration. ([c4598da](https://github.com/googleapis/java-genai/commit/c4598da0903d5dacb0c7bb4462aec1226ba259bf))
* add Tuning support for Java ([0ab209d](https://github.com/googleapis/java-genai/commit/0ab209db99bf98b58f7273fb12843984c42cb910))


### Documentation

* Update generated video resolution config docstring ([9a2ced8](https://github.com/googleapis/java-genai/commit/9a2ced8ed3a1896b8170cc9ca117b61cb9eea705))

## [1.8.0](https://github.com/googleapis/java-genai/compare/v1.7.0...v1.8.0) (2025-07-09)


### Features

* Add new languages for Imagen 4 prompt language ([7e1e6d2](https://github.com/googleapis/java-genai/commit/7e1e6d2ead45c7a0737e4a010fce266fb436d2dd))

## [1.7.0](https://github.com/googleapis/java-genai/compare/v1.6.0...v1.7.0) (2025-07-01)


### Features

* Support Batches delete ([782465d](https://github.com/googleapis/java-genai/commit/782465d9c85c3637586fef490983771c4b4b5df0))
* Support different media input in Vertex Live API ([7f4c6bf](https://github.com/googleapis/java-genai/commit/7f4c6bf58804764d568bd3412086ead75a388df0))


### Bug Fixes

* Remove default timeout ([d1f6201](https://github.com/googleapis/java-genai/commit/d1f6201892de9f37b913044dd494c68b81bcc13a))

## [1.6.0](https://github.com/googleapis/java-genai/compare/v1.5.0...v1.6.0) (2025-06-25)


### Features

* Add compressionQuality enum for generate_videos ([b0e665b](https://github.com/googleapis/java-genai/commit/b0e665bf6ae09dc2146e49714a4855443a270776))
* Add enhance_input_image and image_preservation_factor fields for upscale_image ([94a329a](https://github.com/googleapis/java-genai/commit/94a329abcd3c668065abfae511b55766ed051668))
* allow users to access headers for generateContent method and generateContentStream ([0315357](https://github.com/googleapis/java-genai/commit/03153578ea64f0c34836ac62395aa867f44eac07))
* Batches support in Java ([5ce13e9](https://github.com/googleapis/java-genai/commit/5ce13e9c79c4791d405b1dfa71c1d9358dc5a08d))
* configure release-please to automatically update package version across all files during releases. ([9131ac2](https://github.com/googleapis/java-genai/commit/9131ac24fde477afb25deb516c7ace51530ed8d9))
* expose the responseJsonSchema in GenerateContentConfig ([9d9acdb](https://github.com/googleapis/java-genai/commit/9d9acdb494358155cbb3c2ce3acbe55209bbdb7e))
* support client.caches.update method ([345c2b9](https://github.com/googleapis/java-genai/commit/345c2b93789913d6d84cdde9c30f86ec4041bd24))


### Documentation

* add more comments to make it easier to follow live api code, and to explain the usage of new concepts like thenCompose. ([96c792c](https://github.com/googleapis/java-genai/commit/96c792c3aa84f632e0b46bb986de403ecbf4edc1))
* improve generate images documentation ([44c21dd](https://github.com/googleapis/java-genai/commit/44c21dd78e0d0be0e681e991b15d3dae3be360f2))
* Update description of thinking_budget. ([265f20a](https://github.com/googleapis/java-genai/commit/265f20addd9e9e76c249e6042d653c8cec9f27a4))

## [1.5.0](https://github.com/googleapis/java-genai/compare/v1.4.1...v1.5.0) (2025-06-19)


### Features

* Add a default 5 minutes timeout to the Java SDK. ([d80d23b](https://github.com/googleapis/java-genai/commit/d80d23b7a8cb440410f9dd9556ee1259352285ef))
* enable json schema for controlled output and function declaration. ([35d93d8](https://github.com/googleapis/java-genai/commit/35d93d84a349cf1032d2cc61bf4e3128386759d6))
* Parametrize model ID in Java genai samples and set hardcoded model IDs as default values if model ID not passed in by user. ([c1b0948](https://github.com/googleapis/java-genai/commit/c1b0948af51bc746cbf350e4b6a60b6199d3ffe2))
* resolve deep conditional nesting in Live API examples for better readability. ([aa71865](https://github.com/googleapis/java-genai/commit/aa718657f53f4bd9132a9b00816e7f5581108dec))


### Documentation

* fix small typo in comments ([a6bfe36](https://github.com/googleapis/java-genai/commit/a6bfe36843bed1575a03c86a092a17b35e48fd9f))

## [1.4.1](https://github.com/googleapis/java-genai/compare/v1.4.0...v1.4.1) (2025-06-12)


### Bug Fixes

* Add backwards compatibility for generateVideos in Java SDK ([504984a](https://github.com/googleapis/java-genai/commit/504984ad8bc30636e47a6838d89fe097766e9484))


### Miscellaneous Chores

* release 1.4.1 ([49a57d8](https://github.com/googleapis/java-genai/commit/49a57d878379729a14ccd4846af67c67bbaf2419))

## [1.4.0](https://github.com/googleapis/java-genai/compare/v1.3.0...v1.4.0) (2025-06-11)


### Features

* Add datastore_spec field for VertexAISearch ([8c8b47a](https://github.com/googleapis/java-genai/commit/8c8b47a79cbf9014325aeeab156f99db6181a265))
* Add support for Veo frame interpolation and video extension ([94f5e41](https://github.com/googleapis/java-genai/commit/94f5e41da83de8caa24c27b32d430f8ea5e6d0d8))
* RAG - Introducing context storing for Gemini Live API. ([d63d625](https://github.com/googleapis/java-genai/commit/d63d62583f554aca88062dfbf3c77cc65da812dd))
* Support maxConnections and maxConnectionsPerHost in Client instantiation ([7a4a8ac](https://github.com/googleapis/java-genai/commit/7a4a8ac093adba2f0fb7b2558b41274da450010c))
* Support passing builder classes to setter methods ([996c994](https://github.com/googleapis/java-genai/commit/996c994d6a2697b8b79dd48a7460eed49a408884))
* Support passing builder varargs to setter methods ([0b08524](https://github.com/googleapis/java-genai/commit/0b08524b002b656c9c8a7a7f667a9efabb69dcfb))
* Support varargs in Enum setter methods ([cd63fd0](https://github.com/googleapis/java-genai/commit/cd63fd0bdb124d8d2bebabc68f29a504ae1f3e7e))
* Support varargs in setter methods ([0b08524](https://github.com/googleapis/java-genai/commit/0b08524b002b656c9c8a7a7f667a9efabb69dcfb))


### Documentation

* Add javadoc for setter methods in types classes ([996c994](https://github.com/googleapis/java-genai/commit/996c994d6a2697b8b79dd48a7460eed49a408884))

## [1.3.0](https://github.com/googleapis/java-genai/compare/v1.2.0...v1.3.0) (2025-06-04)


### Features

* Add enhance_prompt field for Gemini Developer API generate_videos ([944af16](https://github.com/googleapis/java-genai/commit/944af164b380eaca7cf4d0be4a346807ad8d0ad9))
* Enable url_context for Vertex ([cc772d8](https://github.com/googleapis/java-genai/commit/cc772d83354507ee576b6d6fc44c7e435e6fc3f0))
* **java:** Support `GEMINI_API_KEY` as environment variable for setting API key. ([84e7588](https://github.com/googleapis/java-genai/commit/84e7588d1638770c7bf465aa25c5c7402404c918))


### Documentation

* Updating docs to include how to initialize client via environment variables ([7fc3e62](https://github.com/googleapis/java-genai/commit/7fc3e624cc46f897bee0d1fa12276e7dc0727c2f))

## [1.2.0](https://github.com/googleapis/java-genai/compare/v1.1.0...v1.2.0) (2025-05-30)


### Features

* Adding `thought_signature` field to the `Part` to store the signature for thoughts. ([dc9c8f7](https://github.com/googleapis/java-genai/commit/dc9c8f79bff4f449ccec61e078c0edae4f85f4cb))
* include UNEXPECTED_TOOL_CALL enum value to FinishReason for Vertex AI APIs. ([8186ff0](https://github.com/googleapis/java-genai/commit/8186ff0064b6f22e9f30e047ec0aebbb4804becc))


### Bug Fixes

* Rename LiveEphemeralParameters to LiveConnectConstraints. ([0655609](https://github.com/googleapis/java-genai/commit/0655609c854a5b147974016cee5f28d712b4a06f))

## [1.1.0](https://github.com/googleapis/java-genai/compare/v1.0.0...v1.1.0) (2025-05-28)


### Features

* Add generate_audio field for private testing of video generation ([16f2b0f](https://github.com/googleapis/java-genai/commit/16f2b0ff8e1d9f3adc54fb8df7cf58de075ce028))
* support new fields in FileData, GenerationConfig, GroundingChunkRetrievedContext, RetrievalConfig, Schema, TuningJob, VertexAISearch, ([6bf3d32](https://github.com/googleapis/java-genai/commit/6bf3d3224f16a9f46b4bc6e2d4af30bb4dbd768e))


### Documentation

* Fix comment typo for Modality.AUDIO ([18dea48](https://github.com/googleapis/java-genai/commit/18dea48164a79936dbb44c8d92e95b4615d914ce)), closes [#620](https://github.com/googleapis/java-genai/issues/620)

## [1.0.0](https://github.com/googleapis/java-genai/compare/v0.8.0...v1.0.0) (2025-05-19)


### ⚠ BREAKING CHANGES

* Support java.time.Instant and java.time.Duration for time/duration fields

### Features

* add `time range filter` to Google Search Tool ([4aba9a6](https://github.com/googleapis/java-genai/commit/4aba9a66ffb8b63fd5498674c386d0a21e67ae0e))
* Add async list methods to Models, Caches, and Files ([cde10ab](https://github.com/googleapis/java-genai/commit/cde10abdc1ef0b9f35510413e7fcc0fa1d484b08))
* add async streaming chat ([df6446a](https://github.com/googleapis/java-genai/commit/df6446a532448023c8e2b670c7fd5f766eca5a2b))
* add async support for chat ([9973df7](https://github.com/googleapis/java-genai/commit/9973df7d1292f959d1fd3c814131a97ef1554e72))
* Add AsyncPager class ([cde10ab](https://github.com/googleapis/java-genai/commit/cde10abdc1ef0b9f35510413e7fcc0fa1d484b08))
* Add basic support for async function calling. ([653094a](https://github.com/googleapis/java-genai/commit/653094af41bf67fcff802ec7bc7ed4f7f4a14f47))
* add Caches.create/delete/get support ([c4d17a0](https://github.com/googleapis/java-genai/commit/c4d17a0e2ac7aef13b82c2a31ba89d98a090724d))
* Add client.models.list() method ([25883eb](https://github.com/googleapis/java-genai/commit/25883eb150f41da5b877dbfaae8b49170e91520c))
* Add Files module with Files.upload, .get and .delete ([e211ca1](https://github.com/googleapis/java-genai/commit/e211ca1f617864f50590a6cc0a4b729a646a41e4))
* Add Files.download methods ([082c890](https://github.com/googleapis/java-genai/commit/082c890920c2bed8d6fe30cf1d4d5de40b676e5e))
* Add Image.fromFile() support in Java SDK ([4ddcaa1](https://github.com/googleapis/java-genai/commit/4ddcaa19bb0a99fabff52add6a3206caec281f23))
* Add list methods in Caches and Files module ([ce6ed85](https://github.com/googleapis/java-genai/commit/ce6ed8543254e762372cc0b8f60585c2325efe9f))
* add live proactivity_audio and enable_affective_dialog ([64c20c7](https://github.com/googleapis/java-genai/commit/64c20c70addcc179c753fda3ac74906c1dd96503))
* add multi-speaker voice config ([1689f77](https://github.com/googleapis/java-genai/commit/1689f77614d67a956999b087f8f453a0ff281bd7))
* Add pagination support ([25883eb](https://github.com/googleapis/java-genai/commit/25883eb150f41da5b877dbfaae8b49170e91520c))
* Add support for lat/long in search. ([f43f00f](https://github.com/googleapis/java-genai/commit/f43f00f1ca51cfd7e3ee9439fad9013a42940d0a))
* Add Video FPS, and enable start/end_offset for MLDev ([bc1df02](https://github.com/googleapis/java-genai/commit/bc1df02c6760c197eb3aa1eb7e58b2f982c06a40))
* Added Async wrappers for the Files Module operations ([b5b608d](https://github.com/googleapis/java-genai/commit/b5b608d69f8a55ad430b0d1b748a1ecbbc0fbc07))
* enable automatic function calling for Models.generateContent method ([ecca800](https://github.com/googleapis/java-genai/commit/ecca80020a3facaad37744d73e1951b655b62df1))
* record automatic function calling history for Chat.sendMessage methods. ([7428d87](https://github.com/googleapis/java-genai/commit/7428d87adcf05fbac863fdd0986f7a08009f0b68))
* support customer-managed encryption key in cached content ([3021aaf](https://github.com/googleapis/java-genai/commit/3021aafb5da9bbbb2852660761728849df924db0))
* Support ephemeral token creation in Python ([7f33c20](https://github.com/googleapis/java-genai/commit/7f33c207b27c32f12817ba839eaf26526f08c195))
* Support java.time.Instant and java.time.Duration for time/duration fields ([460d3d3](https://github.com/googleapis/java-genai/commit/460d3d31912c1003774bd898965d7a1aee90a61b))
* Support models.get/delete/update in Java ([3d8d8ec](https://github.com/googleapis/java-genai/commit/3d8d8ec5eb60c8c8183588389e45300d7f4c82a0))
* Support Url Context Retrieval tool ([f4fd37a](https://github.com/googleapis/java-genai/commit/f4fd37acea16595168a88801c4c50da0abdfd2f1))
* Support using ephemeral token in Live session connection in Python ([7f33c20](https://github.com/googleapis/java-genai/commit/7f33c207b27c32f12817ba839eaf26526f08c195))


### Bug Fixes

* bug in validate history ([7428d87](https://github.com/googleapis/java-genai/commit/7428d87adcf05fbac863fdd0986f7a08009f0b68))
* Transformers are not being used in list types ([a9609db](https://github.com/googleapis/java-genai/commit/a9609db72b5a2051f4fbe655ba32ca3f0def3a5a))


### Miscellaneous Chores

* release 1.0.0 ([d4561d7](https://github.com/googleapis/java-genai/commit/d4561d78447f45f7be63f4bc6f342ab337f35dc0))

## [0.8.0](https://github.com/googleapis/java-genai/compare/v0.7.0...v0.8.0) (2025-05-13)


### ⚠ BREAKING CHANGES

* mark *Parameters classes as internal
* add enum support

### Features

* add Content.text() quick accessor ([c184615](https://github.com/googleapis/java-genai/commit/c184615f697652335b77348fd6b7b5eed2f03185))
* add enum support ([86b0553](https://github.com/googleapis/java-genai/commit/86b0553855b68e7e11b2bc91945326cf14c39a7e))
* Add httpOptions field to type classes ([971177d](https://github.com/googleapis/java-genai/commit/971177ddddf4c896e512bfb79d1cabe845719976))
* add support for audio, video, text and session resumption. ([dcd08a4](https://github.com/googleapis/java-genai/commit/dcd08a4062981b1e2079ed61dd55fa693fa89983))
* automatically parse a java.lang.reflect.Method instance into a FunctionDeclaration when users pass it in as a Tool. ([e5109a0](https://github.com/googleapis/java-genai/commit/e5109a0a3ab3f74116513c962d65e95b80b61178))
* enable request level http options(set through XxxConfig) ([abbe820](https://github.com/googleapis/java-genai/commit/abbe82015dc870c9588f55de8b5074ebebabcd63))
* support display_name for Blob class when calling Vertex AI ([db33f8a](https://github.com/googleapis/java-genai/commit/db33f8a4434f990e3ab8fa543a2d6d787147a540))


### Bug Fixes

* fix import in live sample ([78cc345](https://github.com/googleapis/java-genai/commit/78cc345791331fb662b2a151846bae19086acc2a))


### Documentation

* Improve docs for response_mime_type and response_schema. Relate to [#297](https://github.com/googleapis/java-genai/issues/297) ([4782f56](https://github.com/googleapis/java-genai/commit/4782f56b5541bf62f88dce7e3e778b9e30df1692))


### Miscellaneous Chores

* mark *Parameters classes as internal ([77c9d71](https://github.com/googleapis/java-genai/commit/77c9d714569431d30d11121d897d1608cc81420a))

## [0.7.0](https://github.com/googleapis/java-genai/compare/v0.6.1...v0.7.0) (2025-05-06)


### ⚠ BREAKING CHANGES

* Rename getVideoOperation to getVideosOperation for Java SDK

### Features

* Add `Tool.enterprise_web_search` field ([919c22a](https://github.com/googleapis/java-genai/commit/919c22a79e357a4be03e98bd24b4d02282ca7a0d))
* Add computeTokens support ([85c751e](https://github.com/googleapis/java-genai/commit/85c751e5e8e715ef26cf5524cb57a7d77953a734))
* Add countTokens method support ([8b8fb45](https://github.com/googleapis/java-genai/commit/8b8fb4515d994b24bd1a3bb3b500f415c2dddeca))
* Add support for Grounding with Google Maps ([24b1127](https://github.com/googleapis/java-genai/commit/24b112756b21e1b9650e434ba6f53557c8bf6531))
* enable input transcription for Gemini API. ([9065970](https://github.com/googleapis/java-genai/commit/906597026e36c09cded0d8cb50ffe14a96c5faff))
* **http:** Make HttpApiClient public ([5da0746](https://github.com/googleapis/java-genai/commit/5da0746a818218d22456bfbab9d665cde6c1540e))


### Documentation

* Add javadoc to public classes/methods ([78c2a39](https://github.com/googleapis/java-genai/commit/78c2a390ef7ad34dac5cf14ff10838ba9c0899c4))


### Code Refactoring

* Rename getVideoOperation to getVideosOperation for Java SDK ([4cd355b](https://github.com/googleapis/java-genai/commit/4cd355b51ffe5a551c54bf5e35b22ef47ad545e2))

## [0.6.1](https://github.com/googleapis/java-genai/compare/v0.6.0...v0.6.1) (2025-05-01)


### Bug Fixes

* generateContentStream failed to find converter method GenerateContentResponseFromXxx ([590cb98](https://github.com/googleapis/java-genai/commit/590cb987874e6a812b0b3e5dab3f75fe919adafa))


### Miscellaneous Chores

* release 0.6.1 ([19c6373](https://github.com/googleapis/java-genai/commit/19c6373ac4e8dbc703d84b2d6564468ba810f739))

## [0.6.0](https://github.com/googleapis/java-genai/compare/v0.5.0...v0.6.0) (2025-04-30)


### ⚠ BREAKING CHANGES

* add streaming support for Chat

### Features

* add streaming support for Chat ([59eca52](https://github.com/googleapis/java-genai/commit/59eca52caf9f6a6f0a6d02959e3a41db0270c5d1))
* add support for live grounding metadata ([e90dd15](https://github.com/googleapis/java-genai/commit/e90dd15f58fcbab954c915a89619a035f5edb7ca))
* Enable configurable speech detection in live SDK ([d6bfa76](https://github.com/googleapis/java-genai/commit/d6bfa76599df688dcaf3178cf70a86b292af461a))
* introduce FunctionDeclaration.fromMethod class method to parse a FunctionDeclaration instance from a java.lang.reflect.Method instance. ([aeb63b4](https://github.com/googleapis/java-genai/commit/aeb63b448714026c531aa321369f2272ffc8e3ae))
* make min_property, max_property, min_length, max_length, example, patter fields available for Schema class when calling Gemini API ([8527db5](https://github.com/googleapis/java-genai/commit/8527db52795b1281f3a3de54bb6351e67d5d5229))
* Support continuous window compression in the Live API ([7acb98c](https://github.com/googleapis/java-genai/commit/7acb98c59774282a7c9bad131c5a3ec3ebd93324))
* Support setting the default base URL in clients via Client.setDefaultBaseUrls() ([c119778](https://github.com/googleapis/java-genai/commit/c119778c3cf573e9eeefc0c540313162f1abf3ae))


### Bug Fixes

* do not raise error for `default` field in Schema for Gemini API calls ([8bb1c64](https://github.com/googleapis/java-genai/commit/8bb1c640f4f710b7cd4a1a5a248ced14683bcd0d))
* Throw IllegalArgumentException rather than general Error when an invalid parameter is passed to Gemini/Vertex backend ([1bd4485](https://github.com/googleapis/java-genai/commit/1bd44850b251560cdc4b513aea43bb037f7016b1))
* Update error message when a service from an unsupported backend is called ([4cd81ea](https://github.com/googleapis/java-genai/commit/4cd81ea374f756b418629f25c78d5d8e7d914d20))
* Update Live API websocket base url in java SDK ([8c97572](https://github.com/googleapis/java-genai/commit/8c97572ce6b2b12e5d597ee42bd454ef20f2ad75))


### Documentation

* add a link for where to find the Google Cloud project id, API key and location ([3ac726c](https://github.com/googleapis/java-genai/commit/3ac726c6122bc8fad1cbfd0959ba62d4ba05f489))

## [0.5.0](https://github.com/googleapis/java-genai/compare/v0.4.0...v0.5.0) (2025-04-22)


### Features

* Populate X-Server-Timeout header when a request timeout is set. ([7126995](https://github.com/googleapis/java-genai/commit/71269959b7e376cd9fd8e3d1f2bfbf6a82ca6bc4))
* support `default` field in Schema when users call Gemini API ([1d7c48d](https://github.com/googleapis/java-genai/commit/1d7c48d9327482989cd06999626718ed33d62c6f))

## [0.4.0](https://github.com/googleapis/java-genai/compare/v0.3.0...v0.4.0) (2025-04-15)


### ⚠ BREAKING CHANGES

* Hide internal classes ApiResponse and Common
* Move generation config to the top level LiveConnectConfig
* Remove AsyncSession.sendContent method which was accidentally added
* No more checked exceptions
* Remove AsyncSession.sendContent method which was accidentally added
* No more checked exceptions

### Features

* Add async editImage support for Java SDK ([358c896](https://github.com/googleapis/java-genai/commit/358c896c5130dd1c6ce4335745a8249de5a518ca))
* add Chat module ([03442fc](https://github.com/googleapis/java-genai/commit/03442fcebdb6493671a5883952f34ee446c961e5))
* Add domain to Web GroundingChunk ([990586b](https://github.com/googleapis/java-genai/commit/990586b3f1d8ca8723fe1823c9f549778787ab5c))
* Add generationComplete notification to Live ServerContent ([de5a762](https://github.com/googleapis/java-genai/commit/de5a76292452d6bf691bc602d1dc45b24883b82b))
* add session resumption. ([5c35c52](https://github.com/googleapis/java-genai/commit/5c35c52eb06e7243eb0b417179a6c3f11a9825ba))
* add support for model_selection_config to GenerateContentConfig ([1958d4c](https://github.com/googleapis/java-genai/commit/1958d4cc6df7c0f686f27bd844fee2396be28f48))
* Add thinking_budget to ThinkingConfig for Gemini Thinking Models ([a3ea4ed](https://github.com/googleapis/java-genai/commit/a3ea4ed04fb1e6251ebabd54a5370c04c9db976e))
* Add traffic type to GenerateContentResponseUsageMetadata ([fac241b](https://github.com/googleapis/java-genai/commit/fac241b9b6095bc965d48051caacd7b1da56d5f1))
* Add types for configurable speech detection ([021d74b](https://github.com/googleapis/java-genai/commit/021d74b97c17d500d6f64a619150b1d940eeef87))
* Add types to support continuous sessions with a sliding window ([d5e8a32](https://github.com/googleapis/java-genai/commit/d5e8a320de67aa947d0df232dcf1d7c811651927))
* Add UsageMetadata to LiveServerMessage ([8b57e99](https://github.com/googleapis/java-genai/commit/8b57e999dbb02e43d6682c36b00b56fb1b7acad4))
* Add Veo 2 generate_videos support in Java SDK ([272649a](https://github.com/googleapis/java-genai/commit/272649a2ebb35110b96b4db0ae52347ae1449bf6))
* expose generation_complete, input/output_transcription & input/output_audio_transcription to SDK for Vertex Live API ([e3b517a](https://github.com/googleapis/java-genai/commit/e3b517a085736e6171730c36e2a88e2d0bdeb36f))
* merge GenerationConfig into LiveConnectConfig ([e2fa59d](https://github.com/googleapis/java-genai/commit/e2fa59df04abe400e8688077bfb2486703fdd841))
* No more checked exceptions ([e452491](https://github.com/googleapis/java-genai/commit/e452491f363f20489e8d4754a74e9fc9ab557e26))
* No more checked exceptions ([cad9eba](https://github.com/googleapis/java-genai/commit/cad9eba9af0b1a2536e9ce7be2c967aa6fdd6bee))
* Remove experimental warnings for generate_videos and operations ([be93305](https://github.com/googleapis/java-genai/commit/be93305b236283b77fcab9d5372d9a77f4dab757))
* Support audio transcription in Vertex Live API ([1ddb6d4](https://github.com/googleapis/java-genai/commit/1ddb6d498adcfb4b67152bdf42a22eb3e7850bfd))
* support media resolution ([ce9e7b0](https://github.com/googleapis/java-genai/commit/ce9e7b04e309198481392a0f0d54406d5d6de6ed))
* Support RealtimeInputConfig, and language_code in SpeechConfig in python ([f5bd874](https://github.com/googleapis/java-genai/commit/f5bd8744471b24792096ee169db3cea95ed7a872))
* Update VertexRagStore ([4a75670](https://github.com/googleapis/java-genai/commit/4a75670dc081e747f157ef632a59f3afa53aaa63))


### Bug Fixes

* fix errors in live samples ([5a9892f](https://github.com/googleapis/java-genai/commit/5a9892f60579b7309b4dd47e0e1a49f9c7848163))
* Move generation config to the top level LiveConnectConfig ([c71e78e](https://github.com/googleapis/java-genai/commit/c71e78e4d3041798bbf4352a266337f834925104))
* Remove AsyncSession.sendContent method which was accidentally added ([e452491](https://github.com/googleapis/java-genai/commit/e452491f363f20489e8d4754a74e9fc9ab557e26))
* Remove AsyncSession.sendContent method which was accidentally added ([cad9eba](https://github.com/googleapis/java-genai/commit/cad9eba9af0b1a2536e9ce7be2c967aa6fdd6bee))
* schema handling in transformer ([8064028](https://github.com/googleapis/java-genai/commit/8064028e00df143245010c49b468adf04d939266))
* Use `orElseGet` to defer loading of default credentials. ([bc19d79](https://github.com/googleapis/java-genai/commit/bc19d794db6a6111e23a316870ef4a568df9128e))
* Use `orElseGet` to defer loading of default credentials. ([#124](https://github.com/googleapis/java-genai/issues/124)) ([6adac0e](https://github.com/googleapis/java-genai/commit/6adac0effbd5f792c69b3ab1d537c221de392894))


### Documentation

* Add examples for embedContent ([7583ddf](https://github.com/googleapis/java-genai/commit/7583ddfa22ec82a4cc0620615c5f67202ab99923))
* docstring improvements ([9d0ca34](https://github.com/googleapis/java-genai/commit/9d0ca34ef944d075e57b1df370bd751bd9c976b3))
* Update examples and README after removing checked exceptions ([5cb6ee5](https://github.com/googleapis/java-genai/commit/5cb6ee5384c57e5f698c395a97e8f9b197bb5f3b))


### Code Refactoring

* Hide internal classes ApiResponse and Common ([6218143](https://github.com/googleapis/java-genai/commit/6218143384b89bd9267c76a868365ee03b381570))

## [0.3.0](https://github.com/googleapis/java-genai/compare/v0.2.0...v0.3.0) (2025-03-28)


### ⚠ BREAKING CHANGES

* Only expose `toJson` and `fromJson` as public methods in JsonSerializable
* Rename `Client.isVertexAI()` to `Client.vertexAI()` to align with other places
* change bytes datatype from String to byte[] to avoid potential data loss

### Features

* Add client.models.embedContent methods ([02f177c](https://github.com/googleapis/java-genai/commit/02f177cca6235242c18cd01647aee75687b4b7d0))
* Add engine to VertexAISearch ([8ed56ad](https://github.com/googleapis/java-genai/commit/8ed56ad934c8ecf61320f3590a6ba14db327268e))
* add IMAGE_SAFTY enum value to FinishReason ([02ee351](https://github.com/googleapis/java-genai/commit/02ee3511ee4a143ffb2633635f39ffb3b1e48dbc))
* Add Imagen edit_image support in Java SDK ([4ae1366](https://github.com/googleapis/java-genai/commit/4ae1366f38ff1e6a38671ea16a7a9817b33d8f2b))
* Add quick constructors for Content and Part ([2ff9e86](https://github.com/googleapis/java-genai/commit/2ff9e8611a65d034bc8cf0a2264ec89a19471e5c))
* Add response_id and create_time to GenerateContentResponse ([f52e068](https://github.com/googleapis/java-genai/commit/f52e06850daeb8dea369f2c37cba89a33bf720e7))
* Add sendClientContent, sendRealtimeInput, sendToolResponse to live session ([dbd9cf7](https://github.com/googleapis/java-genai/commit/dbd9cf7a161e9e31b651fd0130d7d899f09bb7e8))
* add types for Live API ([2cdb435](https://github.com/googleapis/java-genai/commit/2cdb43566c4a4e1235c3774a2bf59d0f789c80ba))
* allow title property to be sent to Gemini API. Gemini API now supports the title property, so it's ok to pass this onto both Vertex and Gemini API. ([9afeedc](https://github.com/googleapis/java-genai/commit/9afeedcda9c57b63b1368f2fe0bc5f093caecf3b))
* enable minItem, maxItem, nullable for Schema type when calling Gemini API. ([5975a55](https://github.com/googleapis/java-genai/commit/5975a552ace175fa9a0cd9583bab266a96df3e86))
* enable union type for Schema when calling Gemini API. ([3d26960](https://github.com/googleapis/java-genai/commit/3d2696024fcd3985fac3cbb178bc794c3a6af967))
* Save prompt safety attributes in dedicated field for generate_images ([c8c5aaf](https://github.com/googleapis/java-genai/commit/c8c5aaf98f39f0c0e4cfca1127950a817b38ad72))
* Support aspect ratio for edit_image ([7742349](https://github.com/googleapis/java-genai/commit/774234991f76d46708e83c0744c595122901858c))
* Support global endpoint in java natively ([77e364e](https://github.com/googleapis/java-genai/commit/77e364e26a81a148d89934cbda5c5775c7e50538))
* Support Live API ([5741147](https://github.com/googleapis/java-genai/commit/5741147fb7bc6614cf6250d4270d3cf424e04d1c))
* support new UsageMetadata fields ([062cbe0](https://github.com/googleapis/java-genai/commit/062cbe0d68ba9943f2babd96738f5e5f6439ad61))
* Support returned safety attributes for generate_images ([ae6f5e4](https://github.com/googleapis/java-genai/commit/ae6f5e4ca1b22b6c31a71209feffa9e09962bd83))
* throw error when given method is not supported in Gemini API or Vertex AI ([f055ad8](https://github.com/googleapis/java-genai/commit/f055ad8adb985a1068fe81352fcf9d76cb734616))


### Bug Fixes

* change bytes datatype from String to byte[] to avoid potential data loss ([9979823](https://github.com/googleapis/java-genai/commit/997982313a3c6dc264469af6a8a0cbfd22e91e66))
* Getter methods in Client will return null rather than throw exceptions when the value is not set ([c1b0290](https://github.com/googleapis/java-genai/commit/c1b0290d5f11efff9e402c6df75e17782cbb529d))
* log warning instead of throw error in GenerateContentResponse.text() quick accessor when there are mixed types of parts in the response. ([13c5ccf](https://github.com/googleapis/java-genai/commit/13c5ccfd05be079cc61d8feedd894ca391c4b4da))
* Only expose `toJson` and `fromJson` as public methods in JsonSerializable ([dbef8b4](https://github.com/googleapis/java-genai/commit/dbef8b4fcb8f468cf5c4024e4ffe74c7a2380cc5))
* Remove unsupported parameter negative_prompt from Gemini API generate_images ([1d881d9](https://github.com/googleapis/java-genai/commit/1d881d90549f5c348b0ca94c5bbfa41a3dcd3f10))
* Rename `Client.isVertexAI()` to `Client.vertexAI()` to align with other places ([4211ca1](https://github.com/googleapis/java-genai/commit/4211ca1f0e3949275fb424b6a623ef5bf1925cc3))
* schema transformer logic fix. ([e6ab7d5](https://github.com/googleapis/java-genai/commit/e6ab7d564dfc188b8eef6fd1a0f2fc70ed05c8d4))
* set default scope in VertexAI client ADC ([15aeede](https://github.com/googleapis/java-genai/commit/15aeedec30af2d6ec4a0b14aed5f6e5a004942b8))
* Set partial httpOptions in the Client will override all other options to empty ([46369a7](https://github.com/googleapis/java-genai/commit/46369a7575ecceac49066db1b8cc5c7b4a236d8b))

## [0.2.0](https://github.com/googleapis/java-genai/compare/v0.2.0-SNAPSHOT...v0.2.0) (2025-02-24)


### Features

* Add Imagen upscale_image support for Java ([7eb172f](https://github.com/googleapis/java-genai/commit/7eb172f14d211d4a8163cd0e0b0e5ebe21e92f81))
* Enable Media resolution for Gemini API. ([30c8aa6](https://github.com/googleapis/java-genai/commit/30c8aa6d0fbc71c8fd348ae2466327d32bc3d896))
* provide executable code and code execution result quick accessors for GenerateContentResponse class ([548f8c3](https://github.com/googleapis/java-genai/commit/548f8c377ded85fb82fd4c5b77f23efa40f412dd))
* support property_ordering in response_schema (fixes [#236](https://github.com/googleapis/java-genai/issues/236)) ([814aa6f](https://github.com/googleapis/java-genai/commit/814aa6f2ed1f81b4c7c0ede43e3cfcfd8c616251))


### Bug Fixes

* Fix private class/method generation for Java SDK ([0c4f1f8](https://github.com/googleapis/java-genai/commit/0c4f1f88427ff731722608eb1126008af508932b))
* Set request content-type encoding to UTF-8 ([#56](https://github.com/googleapis/java-genai/issues/56)) ([09329f7](https://github.com/googleapis/java-genai/commit/09329f7df2c724bdce6ded6194d396cd6aa80bb9))


### Documentation

* Update the model to gemini-2.0-flash-001 in the docs and the examples. ([a4bc69a](https://github.com/googleapis/java-genai/commit/a4bc69a00c6c2c0903d34f3bb77397e0ca17a38a))
