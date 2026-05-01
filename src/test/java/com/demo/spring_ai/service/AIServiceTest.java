package com.demo.spring_ai.service;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AIServiceTest {
    @Autowired
    private AIService aiService;

    @Test
    public void jokeTest(){
        var joke = aiService.getJoke("Cat");
        System.out.println(joke);
    }
}
