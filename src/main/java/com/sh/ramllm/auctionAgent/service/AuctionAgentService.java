package com.sh.ramllm.auctionAgent.service;

import com.sh.ramllm.auctionAgent.dto.AgentRequestDecisionDto;
import com.sh.ramllm.chat.dto.response.ChatResponseDto;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public interface AuctionAgentService {

    Mono<ChatResponseDto> getAgentDecision(AgentRequestDecisionDto agentRequestDecisionDto);
}