package com.green.board.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {
    // http://localhost:8080/
    @RequestMapping("/")
    public String home() {
        return "home"; // /WEB-INF/views/home.jsp
    }

    // http://localhost:8080/test
    @RequestMapping("/test")
    @ResponseBody // html 자체를 돌려주는 역할
    public String test() {
        return "<h2>hello</h2>";
    }
}