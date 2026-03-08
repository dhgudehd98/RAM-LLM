package com.sh.ramllm.chat.service;

import com.sh.ramllm.chat.dto.response.ChatResponseDto;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Mono;

public class ChatServiceImpl implements ChatService {

    @Override
    public Mono<ChatResponseDto> getImageInfo(MultipartFile image) {
        return null;
    }
}