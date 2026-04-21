package com.sh.ramllm.auctionAgent.service;

import com.sh.ramllm.auctionAgent.dto.AgentRequestDecisionDto;
import com.sh.ramllm.chat.dto.response.ChatResponseDto;
import com.sh.ramllm.llm.LlmModel;
import com.sh.ramllm.llm.LlmType;
import com.sh.ramllm.llm.request.LlmChatRequestDto;
import com.sh.ramllm.llm.service.LlmWebClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuctionAgentServiceImpl implements AuctionAgentService{

    private final Map<LlmType, LlmWebClientService> webClientMap;
    @Override
    public Mono<ChatResponseDto> getAgentDecision(AgentRequestDecisionDto agentRequestDecisionDto) {
        LlmModel model = LlmModel.GPT_4o;
        String prompt = getAgentDecisionPrompt(agentRequestDecisionDto);

        LlmChatRequestDto llmChatRequestDto = new LlmChatRequestDto(prompt, model, agentRequestDecisionDto);
        return webClientMap.get(model.getLlmType()).getAgentDecision(llmChatRequestDto)
                .map(llmChatResponseDto->{
                    log.info("[Response LLM]");
                    log.info(llmChatResponseDto.getLlmResponse());

                    return new ChatResponseDto(llmChatResponseDto);
                });
    }

    private String getAgentDecisionPrompt(AgentRequestDecisionDto dto) {
        return """
        너는 실시간 경매 입찰을 대행하는 '지능형 경매 에이전트'야.
        아래 제공되는 [경매 상황]과 [사용자 전략]을 분석해서 최적의 입찰 결정을 내려줘.

        [경매 상황]
        - 현재 경매 물품 ID: %d
        - 현재 최고 입찰가: %d원
        - 사용자의 절대 구매 한도 (Max Budget): %d원

        [사용자 전략 지침]
        "%s"

        [행동 규칙]
        1. 현재 최고 입찰가가 사용자의 '최대 한도'를 초과했다면 절대 입찰하지 마.
        2. 사용자의 전략 지침을 최우선으로 따르되, 명시되지 않은 경우 효율적으로 낙찰받을 수 있는 최소 금액을 제안해.
        3. 응답은 반드시 아래의 JSON 형식으로만 대답해. 다른 설명은 생략해.

        [응답 형식]
        {
          "auctionId": %d,
          "decision": "BID" 또는 "STAY",
          "suggestedBidPrice": 입찰할 금액(숫자만),
          "reason": "판단 근거 요약"
        }
        """.formatted(
                dto.getAuctionId(),
                dto.getCurrentPrice(),
                dto.getMaxBudget(),
                dto.getAgentStrategy(),
                dto.getAuctionId()
        );
    }
}