package com.example.aifriend;

// DB의 messages 한 행을 AI 맥락으로 쓰기 위한 값 객체
public record ChatMessage(
    String senderRole,
    String content
) {}
