package com.sh.ramllm.llm.response;

import com.sh.ramllm.llm.gpt.response.GptResponseDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LlmChatResponseDto {
    private String llmResponse;

    public LlmChatResponseDto(GptResponseDto gptResponseDto) {
        this.llmResponse = gptResponseDto.getSingleChoice().getMessage().getContent();
    }
}