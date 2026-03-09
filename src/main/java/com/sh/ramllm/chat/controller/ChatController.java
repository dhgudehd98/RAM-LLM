package com.sh.ramllm.chat.controller;

import com.sh.ramllm.chat.dto.request.ChatRequestDto;
import com.sh.ramllm.chat.dto.response.ChatResponseDto;
import com.sh.ramllm.chat.service.ChatService;
import com.sh.ramllm.llm.LlmModel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Mono;

import java.io.IOException;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;
    @PostMapping("/chat/image")
    @ResponseBody
    public Mono<ChatResponseDto> getImageInfo(
            @RequestPart("image") FilePart image) throws IOException {
        String userRequest = "이미지에 내용을 바탕으로, 브랜드명 상품명에 대한 값을 전달해주세요.";
        return chatService.getImageInfo(new ChatRequestDto(userRequest, image, LlmModel.GPT_4o));
//        return chatService.getImageInfo(new ChatRequestDto(image, LlmModel.GPT_4o));
    }
}