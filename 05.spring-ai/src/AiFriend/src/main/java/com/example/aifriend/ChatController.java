package com.example.aifriend;
import java.time.LocalDateTime;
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
    private final ChatRepository chatRepository;

    public ChatController(AiChatService aiChatService, ChatRepository chatRepository) {
        this.aiChatService = aiChatService;
        this.chatRepository = chatRepository;
    }

    @PostMapping("/chat")
    public ChatAnswer chat(@RequestBody ChatRequest request) {
        String conversationId = request.conversationId();
        if (request.question() == null || request.question().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "질문을 입력해 줘.");
        }
        if (conversationId == null || conversationId.isBlank()) {
            conversationId = UUID.randomUUID().toString();
            chatRepository.saveConversation(conversationId);
        }
        chatRepository.saveMessage(conversationId, "user", request.question());

        String answer = aiChatService.ask(conversationId, request.question());
        chatRepository.saveMessage(conversationId, "assistant", answer);

        return new ChatAnswer(conversationId, answer);
    }
}