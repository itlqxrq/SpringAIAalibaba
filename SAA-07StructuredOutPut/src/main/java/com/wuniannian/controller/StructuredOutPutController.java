package com.wuniannian.controller;

import com.wuniannian.records.StudentRecord;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.function.Consumer;

/**
 * @Author: Singularity
 * @Date: 2026/8/3 20:49
 */
@RestController
public class StructuredOutPutController {


    @Resource
    @Qualifier("deepSeekClient")
    private ChatClient deepSeekChatClient;


    @GetMapping("structuredOutPut/chat")
    public StudentRecord chat(@RequestParam(name = "name") String name,
                              @RequestParam(name = "email") String email) {

        return deepSeekChatClient.prompt().user(new Consumer<ChatClient.PromptUserSpec>() {
            @Override
            public void accept(ChatClient.PromptUserSpec promptUserSpec) {
                promptUserSpec.text("学号1001,我叫{name},大学专业计算机科学与技术,邮箱{email}")
                        .param("name",name)
                        .param("email",email);
            }
        }).call().entity(StudentRecord.class);

    }


    @GetMapping("structuredOutPut/chat2")
    public StudentRecord chat2(@RequestParam(name = "name") String name,
                              @RequestParam(name = "email") String email) {
    String stringTemplate = """
            学号1002,我叫{name},大学专业市场营销,邮箱{email}
            """;
       return deepSeekChatClient.prompt().user(it -> it.text(stringTemplate)
                .param("name",name).param("email",email)).call().entity(StudentRecord.class);
    }
}
