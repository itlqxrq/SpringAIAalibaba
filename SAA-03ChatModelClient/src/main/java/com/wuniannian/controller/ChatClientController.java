package com.wuniannian.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: Singularity
 * @Date: 2026/8/3 16:58
 */
@RestController
public class ChatClientController {

    private final ChatClient chatClient;
    public ChatClientController(ChatModel chatModel) {
       this.chatClient =ChatClient.builder(chatModel) .build();
    }

    @GetMapping("/chatClient/doChat")
    public String doChatClient(@RequestParam(name = "msg",defaultValue = "吴念念是谁") String msg){

        return chatClient.prompt().user(msg).call().content();
    }
}
