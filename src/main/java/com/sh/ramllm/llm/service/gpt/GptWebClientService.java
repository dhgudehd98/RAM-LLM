package com.sh.ramllm.llm.service.gpt;

import com.sh.ramllm.llm.LlmType;
import com.sh.ramllm.llm.gpt.request.*;
import com.sh.ramllm.llm.gpt.response.GptResponseDto;
import com.sh.ramllm.llm.request.LlmChatRequestDto;
import com.sh.ramllm.llm.response.LlmChatResponseDto;
import com.sh.ramllm.llm.service.LlmWebClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class GptWebClientService implements LlmWebClientService {

    private final WebClient webClient;

    @Value("${llm.gpt.key}")
    private String gptApiKey;
    @Override
    public Mono<LlmChatResponseDto> getProductInfo(LlmChatRequestDto requestDto) {
        GptRequestDto gptChatRequestDto = convertProductInfoGptRequest(requestDto);

        log.info("====== GPT Request ======");
        log.info(gptChatRequestDto.toString());
        return webClient.post()
                .uri("https://api.openai.com/v1/chat/completions")
                .header("Authorization", "Bearer " + gptApiKey)
                .bodyValue(gptChatRequestDto)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (clientResponse -> {
                    return clientResponse.bodyToMono(String.class).flatMap(body -> {
                        log.error("Error Response: {}", body);
                        return Mono.error(new RuntimeException("API 요청 실패: " + body));
                    });
                }))
                .bodyToMono(GptResponseDto.class)
                .map(gptResponseDto -> new LlmChatResponseDto(gptResponseDto));

    }

    private GptRequestDto convertProductInfoGptRequest(LlmChatRequestDto llmChatRequestDto) {
        List<GptRequestCompletionDto> messages = new ArrayList<>();

        // 요청할 떄 시스템 프롬포트 설정
        messages.add(new GptRequestCompletionDto(
                GptMessageRole.SYSTEM,
                llmChatRequestDto.getSystemPrompt()
        ));

        // 요청 메세지 + 요청 이미지 전달
        GptRequestCompletionDto userMessage = new GptRequestCompletionDto();
        userMessage.setRole(GptMessageRole.USER);
        userMessage.setContent(setImageContent(llmChatRequestDto));

        messages.add(userMessage);

        return new GptRequestDto(
                messages,llmChatRequestDto.getLlmModel(), false, llmChatRequestDto.isUseJson() ? new GptResponseFormat("json_object") : null
        );
    }

    private List<GptContentPartDto> setImageContent(LlmChatRequestDto llmChatRequestDto) {
        List<GptContentPartDto> contentList = new ArrayList<>();

        String dataUrl = "data:" + llmChatRequestDto.getImageMimeType()
                + ";base64," + llmChatRequestDto.getImageBase64();

        // type : image -> 이미지 형식으로 설정
        GptContentPartDto imgContentPartDto = new GptContentPartDto();
        imgContentPartDto.setType("image_url");
        imgContentPartDto.setImageUrl(new GptImageUrlDto(dataUrl));
        contentList.add(imgContentPartDto);

        // type : text -> 사용자가 요청한 입력 값에 따라 설정
        GptContentPartDto textContentPartDto = new GptContentPartDto();
        textContentPartDto.setType("text");
        textContentPartDto.setText(llmChatRequestDto.getUserRequest());

        contentList.add(textContentPartDto);

        return contentList;
    }

    @Override
    public Mono<LlmChatResponseDto> getAgentDecision(LlmChatRequestDto requestDto) {
        GptRequestDto gptRequestDto = convertAuctionAgentGptRequest(requestDto);

        return webClient.post()
                .uri("https://api.openai.com/v1/chat/completions")
                .header("Authorization", "Bearer " + gptApiKey)
                .bodyValue(gptRequestDto)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (clientResponse -> {
                    return clientResponse.bodyToMono(String.class).flatMap(body -> {
                        log.error("Error Response: {}", body);
                        return Mono.error(new RuntimeException("API 요청 실패: " + body));
                    });
                }))
                .bodyToMono(GptResponseDto.class)
                .map(gptResponseDto -> new LlmChatResponseDto(gptResponseDto));
    }

    private GptRequestDto convertAuctionAgentGptRequest(LlmChatRequestDto llmChatRequestDto) {
        List<GptRequestCompletionDto> messages = new ArrayList<>();

        messages.add(new GptRequestCompletionDto(
                GptMessageRole.SYSTEM, llmChatRequestDto.getSystemPrompt()
        ));

        messages.add(new GptRequestCompletionDto(
                GptMessageRole.USER,
                llmChatRequestDto.getUserRequest()
        ));

        return new GptRequestDto(messages, llmChatRequestDto.getLlmModel(), false, new GptResponseFormat("json_object"));
    }




    @Override
    public LlmType getLlmType() {
        return LlmType.GPT;
    }
}