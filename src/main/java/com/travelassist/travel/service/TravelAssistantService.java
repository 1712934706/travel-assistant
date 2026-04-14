package com.travelassist.travel.service;

import com.travelassist.ai.AiChatGateway;
import com.travelassist.travel.dto.TravelPlanRequest;
import com.travelassist.travel.dto.TravelPlanResponse;
import org.springframework.stereotype.Service;

/**
 * AI旅行助手核心服务，负责生成旅行计划。
 */
@Service
public class TravelAssistantService {

    private final AiChatGateway aiChatGateway;

    /**
     * 构造旅行助手服务。
     *
     * @param aiChatGateway AI对话网关
     */
    public TravelAssistantService(AiChatGateway aiChatGateway) {
        this.aiChatGateway = aiChatGateway;
    }

    /**
     * 根据用户输入生成旅行计划。
     *
     * @param request 旅行规划请求
     * @return 旅行规划响应
     */
    public TravelPlanResponse generatePlan(TravelPlanRequest request) {
        String prompt = buildPrompt(request);
        String itinerary = aiChatGateway.ask(prompt);
        return new TravelPlanResponse(request.destination(), itinerary);
    }

    /**
     * 构建旅行规划提示词，指导大模型输出结构化建议。
     *
     * @param request 旅行规划请求
     * @return 提示词文本
     */
    String buildPrompt(TravelPlanRequest request) {
        return """
                你是一名专业旅行规划顾问，请为用户生成详细且实用的旅行方案。
                需求如下：
                - 目的地：%s
                - 行程天数：%d天
                - 预算：%d元人民币
                - 兴趣偏好：%s

                请输出：
                1) 每日行程安排（上午/下午/晚上）
                2) 交通与住宿建议
                3) 预算分配建议
                4) 注意事项与避坑建议
                """
                .formatted(
                        request.destination(),
                        request.days(),
                        request.budget(),
                        request.interests()
                );
    }
}
