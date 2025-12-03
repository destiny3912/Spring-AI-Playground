package com.spring.ai.test.config;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class SpringAiConfig {

    @Bean
    public ChatModel chatModel() {
        OllamaApi ollamaApi = OllamaApi.builder().baseUrl("http://127.0.0.1:11434").build();

        return OllamaChatModel
                .builder()
                .ollamaApi(ollamaApi)
                .build();
    }
}
