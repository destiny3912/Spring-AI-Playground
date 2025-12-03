package com.spring.ai.test.core.service;

import com.spring.ai.test.framework.util.PromptUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class SimpleLlamaChatService {

    private final ChatModel chatModel;

    public Flux<ChatResponse> chat(String message) {
        return chatModel.stream(
                PromptUtil.ollamaPrompt(message)
        );
    }
}
