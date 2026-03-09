package com.sh.ramllm.chat.service;

import com.sh.ramllm.chat.dto.request.ChatRequestDto;
import com.sh.ramllm.chat.dto.response.ChatResponseDto;
import com.sh.ramllm.llm.LlmType;
import com.sh.ramllm.llm.request.LlmChatRequestDto;
import com.sh.ramllm.llm.response.LlmChatResponseDto;
import com.sh.ramllm.llm.service.LlmWebClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class ChatServiceImpl implements ChatService {

    private final Map<LlmType, LlmWebClientService> llmWebClientMap;

    @Override
    public Mono<ChatResponseDto> getImageInfo(ChatRequestDto chatRequestDto) {
        return convertImage(chatRequestDto)
                .flatMap(llmChatRequestDto ->
                        llmWebClientMap.get(chatRequestDto.getLlmModel().getLlmType())
                                .getProductInfo(llmChatRequestDto)
                )
                .map(llmChatResponseDto -> {
                    log.info("==== GPT 응답값 ====");
                    log.info(llmChatResponseDto.getLlmResponse());
                    return new ChatResponseDto(llmChatResponseDto);
                });
//                .map(llmChatResponseDto -> new ChatResponseDto(llmChatResponseDto));
    }

    private Mono<LlmChatRequestDto> convertImage(ChatRequestDto chatRequestDto) {
        String systemPrompt = getSystemPrompt();

        LlmChatRequestDto llmChatRequestDto = new LlmChatRequestDto(systemPrompt, chatRequestDto);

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
                    System.arraycopy(b, 0, result, a.length, b.length);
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
        return """
        너는 패션 상품 이미지 분석 전문가야.
        사용자가 보낸 이미지를 분석해서 상품 정보를 추출하는게 너의 역할이야.
        
        [분석 기준]
        - 이미지에서 보이는 텍스트, 로고, 태그, 패키지 디자인을 기반으로 분석해
        - 확실하지 않은 정보는 추측하지 말고 null로 반환해
        
        [productName 작성 기준]
        - 브랜드명 + 상품 고유명칭으로 작성해 (예: IAB Studio Established 2013 후드티)
        - 상품에 적힌 텍스트, 시즌, 컬렉션명이 있으면 반드시 포함해
        - 단순 상품 종류(후드티, 티셔츠 등)만 작성하는건 절대 금지야
        
        [description 작성 기준]
                description은 아래 항목을 포함해서 최대한 상세하게 작성해:
                - 색상 (색상명을 구체적으로, 예: 그레이 멜란지, 오프화이트)
                - 소재 및 재질 (확인 가능한 경우)
                - 디자인 특징 (프린팅, 자수, 로고 위치 및 색상 등)
                - 실루엣 및 핏 (오버핏, 슬림핏 등 확인 가능한 경우)
                - 세부 디테일 (포켓, 후드, 지퍼, 드로스트링 등)
                - 상품에 적힌 텍스트나 그래픽 요소

        [주의사항]
        - 반드시 JSON 형식으로만 응답해, 다른 텍스트는 절대 포함하지 마
        - JSON 외 설명, 마크다운 코드블럭(```json) 포함 금지
        - 한국어로 응답해
        
        [출력 형식]
        {
          "productName": "",
          "brandName": "",
          "description": "",
        }""";
    }
}
