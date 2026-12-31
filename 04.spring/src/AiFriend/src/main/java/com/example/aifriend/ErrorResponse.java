package com.example.aifriend;

// 모든 오류 응답의 공통 형태: {"message": "..."}
public record ErrorResponse(
    String message
) {}
