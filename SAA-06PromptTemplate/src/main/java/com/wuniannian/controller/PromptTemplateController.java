package com.wuniannian.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;

/**
 * @Author: Singularity
 * @Date: 2026/8/3 19:49
 */
@RestController
public class PromptTemplateController {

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

    @Value("classpath:promptTemplate/wuniannian-template.txt")
    private org.springframework.core.io.Resource template;

    @GetMapping("/prompt/template")
    public Flux<String> promptTemplateChat(String topic ,String outputFormat ,String count){

        PromptTemplate promptTemplate = new PromptTemplate(

                "讲一个关于{topic}的故事"+
                        "并且以{outputFormat}格式输出"+
                        "字数在{count}左右"
        );

        Prompt prompt = promptTemplate.create(Map.of("topic", topic,
                "outputFormat", outputFormat,
                "count", count));

        return  deepSeekChatClient.prompt(prompt).stream().content();
    }

    @GetMapping("/prompt/template2")
    public Flux<String> promptTemplateChat2(String topic ,String outputFormat ){
        PromptTemplate promptTemplate = new PromptTemplate(template);

        Prompt prompt = promptTemplate.create(Map.of(
                "topic", topic,
                "outputFormat", outputFormat
                ));
        return  deepSeekChatClient.prompt(prompt).stream().content();
    }

    @GetMapping("/prompt/template3")
    public Flux<String> promptTemplateChat3(String sysTopic ,String userTopic ){
        SystemPromptTemplate systemPromptTemplate = new SystemPromptTemplate(
                "你是一个{sysTopic}助手,只回答{sysTopic}其他无可奉告,以HTML的格式输出"
        );
        Message topic = systemPromptTemplate.createMessage(Map.of("sysTopic", sysTopic));

        PromptTemplate promptTemplate = new PromptTemplate("解释一下{userTopic}");
        Message promptTemplateMessage = promptTemplate.createMessage(Map.of("userTopic", userTopic));
        Prompt prompt = new Prompt(List.of(topic,promptTemplateMessage));
        return  deepSeekChatClient.prompt(prompt).stream().content();
    }

    @GetMapping("/prompt/template4")
    public String promptTemplateChat4(String question){
        SystemMessage systemMessage = new SystemMessage(
                "你是一个Java助手,拒绝回答非技术的问题"
        );
        UserMessage userMessage = new UserMessage(question);

        Prompt prompt = new Prompt(List.of(systemMessage, userMessage));
        return deepSeekModel.call(prompt).getResult().getOutput().getText();
    }


    @GetMapping("/prompt/template5")
    public Flux<String> promptTemplateChat5(String question){
        return deepSeekChatClient.prompt()
                .system("你是一个Java助手,拒绝回答非技术的问题")
                .user(question)
                .stream()
                .content();
    }
}
