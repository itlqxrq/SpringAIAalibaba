package com.wuniannian.config;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author: Singularity
 * @Date: 2026/8/3 16:45
 */

@Configuration
public class SaaLLMConfig {

    // 修正模型名称
    private final String DEEPSEEK_V3 = "deepseek-v3";  // 或 "deepseek-r1"
    private final String QWEN_MAX = "qwen-max";        // 或 qwen-plus, qwen-turbo

    @Value("${spring.ai.dashscope.api-key}")
    private String apiKey;

    @Bean(name = "deepSeek")
    public ChatModel deepSeek() {
        return DashScopeChatModel.builder()
                .dashScopeApi(DashScopeApi.builder()
                        .apiKey(apiKey)
                        .build())
                .defaultOptions(DashScopeChatOptions.builder()
                        .withModel(DEEPSEEK_V3)
                        .build())
                .build();
    }

    @Bean(name = "qWen")
    public ChatModel qWen3Max() {
        return DashScopeChatModel.builder()
                .dashScopeApi(DashScopeApi.builder()
                        .apiKey(apiKey)
                        .build())
                .defaultOptions(DashScopeChatOptions.builder()
                        .withModel(QWEN_MAX)
                        .build())
                .build();
    }

    @Bean(name = "deepSeekClient")
    public ChatClient deepSeekChatClient(@Qualifier("deepSeek") ChatModel chatModel) {
        return ChatClient.builder(chatModel)
                .defaultOptions(ChatOptions.builder()
                        .model(DEEPSEEK_V3).build())
                .build();
    }

    @Bean(name = "qWenClient")
    public ChatClient qWenChatClient(@Qualifier("qWen") ChatModel chatModel) {
        return ChatClient.builder(chatModel)
                .defaultOptions(ChatOptions.builder()
                        .model(QWEN_MAX).build())
                .build();
    }
}
