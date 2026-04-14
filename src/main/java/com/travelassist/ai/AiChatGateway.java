package com.travelassist.ai;

/**
 * AI对话网关接口，负责向大模型发起请求。
 */
public interface AiChatGateway {

    /**
     * 向模型发送提示词并返回回答内容。
     *
     * @param prompt 提示词
     * @return 模型回答
     */
    String ask(String prompt);
}
