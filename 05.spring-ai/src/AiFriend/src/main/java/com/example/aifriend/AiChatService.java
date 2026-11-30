package com.example.aifriend;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;

@Service 
public class AiChatService {
    private final ChatClient chatClient;
    
    // ChatClient.Builder를 주입받아 ChatClient를 생성
    public AiChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    // 질문 문자열을 prompt에 전달하고 응답내용을 반환
    public String ask(String question) {
        return chatClient.prompt() // 프롬프트 빌더
            .system("너는 초보 개발자를 돕는 친절한 한국어 코치야. 어려운 용어는 먼저 풀어서 설명해.") // 시스템 프롬프트
            .user(question) // 사용자 메시지
            .call() // 구성된 요청을 동기 방식으로 전송
            .content(); // 응답에서 본문만 추출해 반환. 메타데이터 필요하면 chatResponse() 사용
    }

    // 스트림
    public Flux<String> streamAnswer(String question) {
        return chatClient.prompt()
            .user(question)
            .stream()
            .content();
    }
}
