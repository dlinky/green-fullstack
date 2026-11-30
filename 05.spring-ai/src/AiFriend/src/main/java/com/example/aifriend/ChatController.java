package com.example.aifriend;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {
    private final AiChatService aiChatService;

    public ChatController(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @GetMapping("/helloChat")
    public String hello() {
        return new String("hello in ChatController");
    }
    

    @GetMapping("/ask")
    public String askString(
        @RequestParam("askString") String askString) {
        String response = aiChatService.ask(askString);
        return response;
    }   
}