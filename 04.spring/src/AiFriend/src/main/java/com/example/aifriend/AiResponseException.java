package com.example.aifriend;

// LLM 호출 실패(연결 거부, 타임아웃 등)를 나타내는 예외
public class AiResponseException extends RuntimeException {
    public AiResponseException(String message, Throwable cause) {
        super(message, cause);
    }
}
