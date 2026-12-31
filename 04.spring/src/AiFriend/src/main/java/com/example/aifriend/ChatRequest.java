package com.example.aifriend;

public record ChatRequest (
    String conversationId,
    String question
) {}