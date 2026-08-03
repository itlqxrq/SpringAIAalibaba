package com.wuniannian.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: Singularity
 * @Date: 2026/8/3 17:09
 */
@RestController
public class ChatClientControllerV2 {

    @Resource
    private ChatClient chatClient;

    @Resource
    private ChatModel chatModel;

    @GetMapping("/chatModel2/doChat")
    public String doChat(@RequestParam(name = "msg",defaultValue = "我是谁") String msg){
        String call = chatModel.call(msg);
        System.out.println("---chatModel响应:"+ call);
        return call;
    }

    @GetMapping("/chatClient2/doChat")
    public String doChatClient(@RequestParam(name = "msg",defaultValue = "我是谁") String msg){
        String content = chatClient.prompt().user(msg).call().content();
        System.out.println("---chatClient响应:"+ content);
        return content;
    }
}
