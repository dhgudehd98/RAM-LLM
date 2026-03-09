package com.sh.ramllm.llm.gpt.request;


import com.sh.ramllm.llm.LlmModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GptRequestDto {
    private List<GptRequestCompletionDto> messages;
    private LlmModel model;
    private Boolean stream;
    private GptResponseFormat response_format;

    @Override
    public String toString() {
        return "GptRequestDto{" +
                "messages=" + messages +
                ", model=" + model +
                ", stream=" + stream +
                ", response_format=" + response_format +
                '}';
    }
}