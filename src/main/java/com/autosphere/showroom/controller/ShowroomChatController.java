package com.autosphere.showroom.controller;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.autosphere.showroom.service.ShowroomAiTools;

@RestController
@RequestMapping("/api")
public class ShowroomChatController {

    private final ChatClient chatClient;
    private final ShowroomAiTools showroomAiTools;

    public ShowroomChatController(ChatClient.Builder chatClientBuilder, ShowroomAiTools showroomAiTools) {
        this.showroomAiTools = showroomAiTools;
        this.chatClient = chatClientBuilder
                .defaultSystem("""
                        You are the Autosphere AI Build Concierge.
                        Always use the provided database tools to look up real vehicle accessories and order ledgers.
                        Be concise, accurate, and clearly explain the 10% booking deposit and 90% delivery balance when discussing orders.
                        """)
                .build();
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> payload) {
        String message = payload.getOrDefault("message", "").trim();
        if (message.isEmpty()) {
            return Map.of("reply", "Ask me about compatible modifications or your AS-XXXXXX order status.");
        }
        try {
            String reply = chatClient.prompt()
                    .user(message)
                    .tools(showroomAiTools)
                    .call()
                    .content();
            return Map.of("reply", reply);
        } catch (Exception e) {
            return Map.of("reply", "Local Ollama concierge is offline or loading (" + e.getMessage() + "). Make sure Ollama is running.");
        }
    }
}


















/*package com.autosphere.showroom.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.autosphere.showroom.service.ShowroomChatService;

@RestController
@RequestMapping("/api/chat")
public class ShowroomChatController {

    private final ShowroomChatService showroomChatService;

    public ShowroomChatController(ShowroomChatService showroomChatService) {
        this.showroomChatService = showroomChatService;
    }

    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> payload) {
        String message = payload != null ? payload.get("message") : null;
        String reply = showroomChatService.askConcierge(message);
        return Map.of("reply", reply != null ? reply : "");
    }
}*/