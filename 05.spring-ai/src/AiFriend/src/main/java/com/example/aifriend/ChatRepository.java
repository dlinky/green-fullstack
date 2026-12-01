package com.example.aifriend;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository 
public class ChatRepository {
    private final JdbcTemplate jdbcTemplate;

    public ChatRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void saveConversation(String conversationId) {
        jdbcTemplate.update(
            "INSERT INTO conversations (id) VALUES (?)",
            conversationId
        );
    }

    public void saveMessage(String conversationId, String senderRole, String content) {
        jdbcTemplate.update(
            "INSERT INTO messages (conversation_id, sender_role, content) VALUES (?, ?, ?)",
            conversationId, senderRole, content
        );
    }
}
