package com.sh.ramllm.chat.controller;

import com.sh.ramllm.chat.dto.response.ChatResponseDto;
import com.sh.ramllm.chat.service.ChatService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;
    @PostMapping("/chat/image")
    public Mono<ChatResponseDto> getImageInfo(@RequestPart("image") MultipartFile image) {
        return chatService.getImageInfo(image);
    }
}