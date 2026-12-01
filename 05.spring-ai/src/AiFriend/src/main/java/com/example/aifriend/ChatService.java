package com.example.aifriend;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

@Service
public class ChatService {
    private static final int HISTORY_LIMIT = 20;

    private final AiChatService aiChatService;
    private final ChatRepository chatRepository;
    private final TransactionTemplate transactionTemplate;

    public ChatService(AiChatService aiChatService, ChatRepository chatRepository,
                       TransactionTemplate transactionTemplate) {
        this.aiChatService = aiChatService;
        this.chatRepository = chatRepository;
        this.transactionTemplate = transactionTemplate;
    }

    public ChatAnswer chat(ChatRequest request) {
        String conversationId = request.conversationId();
        List<ChatMessage> history;
        if (conversationId == null || conversationId.isBlank()) {
            conversationId = UUID.randomUUID().toString();
            history = List.of();
        } else {
            history = chatRepository.findRecentMessages(conversationId, HISTORY_LIMIT);
        }

        // 느린 외부 호출은 트랜잭션 밖에서. 실패하면 예외가 전파되고 DB에는 아무것도 저장되지 않는다.
        String answer = aiChatService.ask(history, request.question());

        saveExchange(conversationId, request.question(), answer);
        return new ChatAnswer(conversationId, answer);
    }

    // 대화 + 질문 + 답변을 한 트랜잭션으로 저장 (하나라도 실패하면 전부 롤백)
    // 같은 클래스 안의 @Transactional 호출은 프록시를 거치지 않으므로 TransactionTemplate 사용
    private void saveExchange(String conversationId, String question, String answer) {
        transactionTemplate.executeWithoutResult(status -> {
            chatRepository.saveConversationIfAbsent(conversationId);
            chatRepository.saveMessage(conversationId, "user", question);
            chatRepository.saveMessage(conversationId, "assistant", answer);
        });
    }
}
