package com.example.aifriend;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ChatRepository {
    private final JdbcTemplate jdbcTemplate;

    public ChatRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // 최근 limit개를 가져와 오래된 순으로 돌려준다
    public List<ChatMessage> findRecentMessages(String conversationId, int limit) {
        List<ChatMessage> latestFirst = jdbcTemplate.query(
            "SELECT sender_role, content FROM messages WHERE conversation_id = ? ORDER BY id DESC LIMIT ?",
            (rs, rowNum) -> new ChatMessage(rs.getString("sender_role"), rs.getString("content")),
            conversationId, limit
        );
        return latestFirst.reversed();
    }

    // 이미 있으면 무시 (INSERT IGNORE와 달리 중복 키 외의 오류는 그대로 발생)
    public void saveConversationIfAbsent(String conversationId) {
        jdbcTemplate.update(
            "INSERT INTO conversations (id) VALUES (?) ON DUPLICATE KEY UPDATE id = id",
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
