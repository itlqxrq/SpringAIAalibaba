package com.wuniannian.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: Singularity
 * @Date: 2026/8/3 16:46
 */
@RestController
public class ChatModelController {
    @Resource
    private ChatModel chatModel;
    @GetMapping("/chatModel/dochat")
    public String doChat(@RequestParam(name = "msg",defaultValue = "我是谁")  String msg){
        String call = chatModel.call(msg);
        System.out.println("--响应:"+call);
        return call;
    }
}
