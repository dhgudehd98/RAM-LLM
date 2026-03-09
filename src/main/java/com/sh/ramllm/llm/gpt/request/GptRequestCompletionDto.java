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

    // 단순 텍스트로 AI 응답을 요청할 떄는 content에 대한 부분을 String으로 두고, 이미지에 대한 부분일때는 Object로 변경
//    private String content;
    private Object content;
}