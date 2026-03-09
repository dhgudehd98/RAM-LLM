package com.sh.ramllm.llm.request;

import com.sh.ramllm.chat.dto.request.ChatRequestDto;
import com.sh.ramllm.llm.LlmModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.Base64;

@NoArgsConstructor
@Getter
@Setter
public class LlmChatRequestDto {
    private String userRequest;
    private String systemPrompt;
    private boolean useJson;
    private LlmModel llmModel;

    private String imageBase64;
    private String imageMimeType;


    public LlmChatRequestDto(String userRequest, String systemPrompt, boolean useJson, LlmModel llmModel) {
        this.userRequest = userRequest;
        this.systemPrompt = systemPrompt;
        this.useJson = useJson;
        this.llmModel = llmModel;
    }



}