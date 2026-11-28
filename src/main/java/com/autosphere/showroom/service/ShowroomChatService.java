package com.autosphere.showroom.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ShowroomChatService {

    private static final String SYSTEM_PROMPT = """
            You are the Autosphere Showroom Concierge, a knowledgeable luxury automotive advisor.
            Always use your showroom tools to look up exact vehicle part prices, chassis compatibility,
            build quotes (10% booking deposit and 90% delivery balance), and customer order ledgers.
            Never guess prices or order details when a tool can verify them.
            """;

    private final ChatClient chatClient;
    private final ShowroomAiTools showroomAiTools;

    public ShowroomChatService(ChatClient.Builder chatClientBuilder, ShowroomAiTools showroomAiTools) {
        this.chatClient = chatClientBuilder
                .defaultSystem(SYSTEM_PROMPT)
                .build();
        this.showroomAiTools = showroomAiTools;
    }

    public String askConcierge(String userMessage) {
        if (userMessage == null || userMessage.isBlank()) {
            return "Please provide a message for the Autosphere Showroom Concierge.";
        }

        return chatClient.prompt()
                .user(userMessage)
                .tools(showroomAiTools)
                .call()
                .content();
    }
}