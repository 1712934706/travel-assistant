package com.travelassist.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

/**
 * 基于阿里云百炼通义千问（Qianwen）模型的对话网关实现。
 * 通过 OpenAI 兼容接口与百炼服务通信。
 */
@Component
public class QianWenChatGateway implements AiChatGateway {

    private final ChatClient chatClient;

    /**
     * 构造通义千问对话网关。
     *
     * @param chatClientBuilder Spring AI 提供的 ChatClient 构建器
     */
    public QianWenChatGateway(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    /**
     * 发送提示词并返回通义千问模型的响应内容。
     *
     * @param prompt 提示词
     * @return 模型回答文本
     */
    @Override
    public String ask(String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
