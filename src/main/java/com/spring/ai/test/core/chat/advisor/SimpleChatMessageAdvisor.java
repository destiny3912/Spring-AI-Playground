package com.spring.ai.test.core.chat.advisor;

import com.spring.ai.test.framework.enums.AdvisorNames;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisor;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisorChain;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
public class SimpleChatMessageAdvisor implements StreamAdvisor {
    @Override
    public String getName() {
        return AdvisorNames.SIMPLE_CHAT_MESSAGE_ADVISOR.getValue();
    }

    @Override
    public int getOrder() {
        return 0;
    }

    @Override
    public Flux<ChatClientResponse> adviseStream(ChatClientRequest chatClientRequest, StreamAdvisorChain streamAdvisorChain) {
        return null;
    }
}
