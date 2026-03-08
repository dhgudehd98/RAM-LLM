package com.sh.ramllm.llm.gpt.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GptRequestCompletionDto {
    private GptMessageRole role;
    private String content;
}