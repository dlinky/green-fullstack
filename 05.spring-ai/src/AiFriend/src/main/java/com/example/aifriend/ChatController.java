package com.example.aifriend;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api")
public class ChatController {
    private final AiChatService aiChatService;

    public ChatController(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @PostMapping("/chat")
    public ChatAnswer chat(@RequestBody ChatRequest request) {
        String conversationId = request.conversationId();
        if (request.question() == null || request.question().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "질문을 입력해 줘.");
        }
        if (conversationId == null || conversationId.isBlank()) conversationId = UUID.randomUUID().toString();

        System.out.println(conversationId);
        return new ChatAnswer(conversationId, aiChatService.ask(conversationId, request.question()));
    }
}