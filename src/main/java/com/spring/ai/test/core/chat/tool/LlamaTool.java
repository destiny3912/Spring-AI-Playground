package com.spring.ai.test.core.chat.tool;

import org.springframework.ai.tool.annotation.Tool;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class LlamaTool {

    @Tool(description = "Get current date and time in user's timezone")
    String getCurrentDateTime() {
        return LocalDateTime.now().atZone(ZoneId.of("Asia/Seoul")).toString();
    }
}
