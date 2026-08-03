package com.wuniannian.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.ToolResponseMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * @Author: Singularity
 * @Date: 2026/8/3 18:57
 */
@RestController
public class ChatPromptController {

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

    @GetMapping("/chat/prompt")
    public Flux<String> chatPrompt(String question) {
        return deepSeekChatClient.
                prompt()
                //AI功能边界
                .system("你是一个医生，只回答医生问题，其他问题回复，我只能回答医生相关问题，其他无可奉告")
                .user(question)
                .stream()
                .content();

    }


    @GetMapping("/chat/prompt2")
    public Flux<ChatResponse>chatPrompt2(String question){
        SystemMessage systemMessage =  new SystemMessage("你是一个讲故事的助手,每个故事控制在300字以内");
        UserMessage userMessage = new UserMessage(question);
        Prompt prompt = new Prompt(systemMessage, userMessage);
        Flux<ChatResponse> flux = deepSeekModel.stream(prompt);
        return flux;
    }



    @GetMapping("/chat/prompt3")
    public Flux<String>chatPrompt3(String question){
        SystemMessage systemMessage =
                new SystemMessage("你是一个讲故事的助手,每个故事控制在300字以内并且与HTML的形式返回");
        UserMessage userMessage = new UserMessage(question);
        Prompt prompt = new Prompt(systemMessage, userMessage);
        return deepSeekModel.stream(prompt)
                .map(it-> it.getResult().getOutput().getText());
    }

    @GetMapping("/chat/prompt4")
    public String chatPrompt4(String question){
        AssistantMessage output = deepSeekChatClient.prompt()
                .user(question)
                .call().chatResponse().getResult().getOutput();

        return output.getText();

    }

    @GetMapping("/chat/prompt5")
    public String chatPrompt5(String city){
        AssistantMessage output = deepSeekChatClient.prompt()
                .user(city + "未来3天天气如何")
                .call()
                .chatResponse()
                .getResult()
                .getOutput();
        ToolResponseMessage toolResponseMessage =
                new ToolResponseMessage(List.of(new ToolResponseMessage.ToolResponse("1","获取天气",city)));
        return output + toolResponseMessage.getText();

    }
}
