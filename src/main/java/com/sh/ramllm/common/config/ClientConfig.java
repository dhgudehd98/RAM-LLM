package com.sh.ramllm.common.config;

import com.sh.ramllm.llm.LlmType;
import com.sh.ramllm.llm.service.LlmWebClientService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Configuration
public class ClientConfig {
    @Bean
    public Map<LlmType, LlmWebClientService> getLlmWebClientServiceMap(List<LlmWebClientService> llmWebClientServiceList) {
        return llmWebClientServiceList.stream().collect(Collectors.toMap(LlmWebClientService::getLlmType, Function.identity()));
    }
}

