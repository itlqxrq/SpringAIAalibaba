package com.wuniannian.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @Author: Singularity
 * @Date: 2026/8/2 15:22
 */
@RestController
public class ChatHelloController {

    @Resource  //对话模型 对应阿里云的百炼大纲
    private ChatModel chatModel;

    @GetMapping("/hello/doChat")
    public String doChat (@RequestParam(name = "msg",defaultValue = "你是谁") String msg){

        return chatModel.call(msg);
    }

    @GetMapping("/hello/stream")
    public Flux<String> doStream (@RequestParam(name = "msg",defaultValue = "你是谁") String msg){

        return chatModel.stream(msg);
    }
}
