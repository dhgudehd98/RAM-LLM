package com.sh.ramllm.auctionAgent.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AgentRequestDecisionDto {

    private Long auctionId; // 경매 번호
    private Integer currentPrice; // 현재가
    private Integer maxBudget; // 사용자의 최대 한도
    private String agentStrategy; // Agent 사용 전략

    @Override
    public String toString() {
        return "AgentRequestDecisionDto{" +
                "auctionId=" + auctionId +
                ", currentPrice=" + currentPrice +
                ", maxBudget=" + maxBudget +
                ", agentStrategy='" + agentStrategy + '\'' +
                '}';
    }
}