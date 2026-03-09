package com.sh.ramllm.chat.service;

import com.sh.ramllm.chat.dto.request.ChatRequestDto;
import com.sh.ramllm.chat.dto.response.ChatResponseDto;
import com.sh.ramllm.llm.LlmType;
import com.sh.ramllm.llm.request.LlmChatRequestDto;
import com.sh.ramllm.llm.response.LlmChatResponseDto;
import com.sh.ramllm.llm.service.LlmWebClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.Base64;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final Map<LlmType, LlmWebClientService> llmWebClientMap;

    @Override
    public Mono<ChatResponseDto> getImageInfo(ChatRequestDto chatRequestDto) {
        return convertImage(chatRequestDto)
                .flatMap(llmChatRequestDto ->
                        llmWebClientMap.get(chatRequestDto.getLlmModel().getLlmType())
                                .getProductInfo(llmChatRequestDto)
                )
                .map(ChatResponseDto::new);
    }

    private Mono<LlmChatRequestDto> convertImage(ChatRequestDto chatRequestDto) {
        String systemPrompt = getSystemPrompt();

        LlmChatRequestDto llmChatRequestDto = new LlmChatRequestDto();
        llmChatRequestDto.setUserRequest(chatRequestDto.getRequest());
        llmChatRequestDto.setSystemPrompt(systemPrompt);
        llmChatRequestDto.setLlmModel(chatRequestDto.getLlmModel());

        return chatRequestDto.getImage()
                .content()
                .map(dataBuffer -> {
                    byte[] bytes = new byte[dataBuffer.readableByteCount()];
                    dataBuffer.read(bytes);
                    DataBufferUtils.release(dataBuffer);
                    return bytes;
                })
                .reduce(new byte[0], (a, b) -> {
                    byte[] result = new byte[a.length + b.length];
                    System.arraycopy(a, 0, result, 0, a.length);
                    System.arraycopy(b, 0, result, a.length, b.length); // ✅ 수정
                    return result;
                })
                .map(bytes -> {
                    llmChatRequestDto.setImageBase64(Base64.getEncoder().encodeToString(bytes));
                    llmChatRequestDto.setImageMimeType(
                            chatRequestDto.getImage().headers().getContentType().toString()
                    );
                    return llmChatRequestDto;
                });
    }

    private String getSystemPrompt() {
        return "이미지에 알맞은 내용을 응답해주세요.";
    }
}
