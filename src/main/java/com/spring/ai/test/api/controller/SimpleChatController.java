package com.spring.ai.test.api.controller;

import com.spring.ai.test.api.dto.request.ChatRequest;
import com.spring.ai.test.core.service.SimpleLlamaChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequiredArgsConstructor
@RequestMapping("/chat")
public class SimpleChatController {

    private final SimpleLlamaChatService service;

    @PostMapping(produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ChatResponse> chat(@RequestBody ChatRequest request) {
        return service.chat(request.message());
    }
}
