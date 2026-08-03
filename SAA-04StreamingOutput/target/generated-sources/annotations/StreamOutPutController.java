package com.wuniannian.controller;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @Author: Singularity
 * @Date: 2026/8/3 17:44
 */
@Slf4j
@RestController
public class StreamOutPutController {

    @Resource
    @Qualifier("qWen")
    private ChatModel qWenModel;

    @Resource
    @Qualifier("deepSeek")
    private ChatModel deepSeekModel;

    @Resource
    @Qualifier("qWenClient")
    private ChatClient qWenChatClient;

    @Resource
    @Qualifier("deepSeekClient")
    private ChatClient deepSeekChatClient;

    @GetMapping("/stream/chatFlux1")
    public Flux<String> chatFlux1(@RequestParam(name = "msg",defaultValue = "你是谁") String msg){
        Flux<String> stream = qWenModel.stream(msg);
        return stream;
    }

    @GetMapping("/stream/chatFlux2")
    public Flux<String> chatFlux2(@RequestParam(name = "msg",defaultValue = "你是谁") String msg){
        Flux<String> stream = deepSeekModel.stream(msg);
        return stream;
    }

    @GetMapping("/stream/chatFlux3")
    public Flux<String> chatFlux3(@RequestParam(name = "msg",defaultValue = "你是谁") String msg){

        return qWenChatClient.prompt().user(msg).stream().content();
    }

    @GetMapping("/stream/chatFlux4")
    public Flux<String> chatFlux4(@RequestParam(name = "msg",defaultValue = "你是谁") String msg){

        return deepSeekChatClient.prompt().user(msg).stream().content();
    }
}
