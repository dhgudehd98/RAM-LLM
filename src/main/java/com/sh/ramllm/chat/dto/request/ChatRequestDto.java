package com.sh.ramllm.chat.dto.request;

import com.sh.ramllm.llm.LlmModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.codec.multipart.FilePart;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ChatRequestDto {

    private String request;
    private FilePart image;
    private LlmModel llmModel;

}