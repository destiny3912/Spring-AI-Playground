package com.spring.ai.test.framework.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AdvisorNames {
    SIMPLE_CHAT_MESSAGE_ADVISOR("simple_chat_message_advisor");

    private final String value;
}
