package com.example.aifriend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class GreetingController {
    @GetMapping ("/hello")
    public String hello() {
        return "안녕, 레이의 AI 친구야!";
    }
}
