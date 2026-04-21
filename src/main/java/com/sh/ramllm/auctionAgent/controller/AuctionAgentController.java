package com.sh.ramllm.auctionAgent.controller;

import com.sh.ramllm.auctionAgent.dto.AgentRequestDecisionDto;
import com.sh.ramllm.auctionAgent.service.AuctionAgentService;
import com.sh.ramllm.chat.dto.response.ChatResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/agent")
@Slf4j
public class AuctionAgentController {

    private final AuctionAgentService auctionAgentService;

    @PostMapping("/decision")
    public Mono<ChatResponseDto> getAgentDecision(
            @RequestBody AgentRequestDecisionDto dto
    ) {
        return auctionAgentService.getAgentDecision(dto);
    }

}