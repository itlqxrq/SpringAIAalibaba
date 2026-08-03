package com.wuniannian.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @Author: Singularity
 * @Date: 2026/8/3 16:07
 */
@RestController
public class OllamaController {

    @Resource()
    @Qualifier("ollamaChatModel")
    private ChatModel chatModel;

    @GetMapping("/ollama/chat")
    public String chat(@RequestParam(name = "msg") String message){
        String result = chatModel.call(message);
        System.out.println("--结果:"+result);
        return result;
    }

    @GetMapping("/ollama/streamChat")
    public Flux<String> chatStream(@RequestParam(name = "msg",defaultValue = "你是谁") String message){
        return chatModel.stream(message);
    }
}
