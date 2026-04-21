package com.sh.ramllm.llm.service;

import com.sh.ramllm.llm.LlmType;
import com.sh.ramllm.llm.request.LlmChatRequestDto;
import com.sh.ramllm.llm.response.LlmChatResponseDto;
import reactor.core.publisher.Mono;

public interface LlmWebClientService {

    Mono<LlmChatResponseDto> getProductInfo(LlmChatRequestDto requestDto);

    Mono<LlmChatResponseDto> getAgentDecision(LlmChatRequestDto requestDto);
    LlmType getLlmType();
}
