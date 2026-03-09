package com.sh.ramllm.chat.service;

import com.sh.ramllm.chat.dto.request.ChatRequestDto;
import com.sh.ramllm.chat.dto.response.ChatResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Mono;

import java.io.IOException;

@Service
public interface ChatService {
    Mono<ChatResponseDto> getImageInfo(ChatRequestDto chatRequestDto) throws IOException;
}