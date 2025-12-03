package com.spring.ai.test.framework.util;

import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.ai.ollama.api.OllamaOptions;

public class PromptUtil {

    public static Prompt ollamaPrompt(String message) {
        return new Prompt(
                message,
                OllamaOptions.builder()
                        .model("gemma3:4b")
                        .temperature(0.4)
                        .build()
        );
    }
}