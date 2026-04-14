package com.travelassist.travel.service;

import com.travelassist.ai.AiChatGateway;
import com.travelassist.travel.dto.TravelPlanRequest;
import com.travelassist.travel.dto.TravelPlanResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * 旅行助手服务单元测试。
 */
class TravelAssistantServiceTest {

    /**
     * 验证服务能调用网关并返回结果。
     */
    @Test
    void shouldGeneratePlanSuccessfully() {
        AiChatGateway aiChatGateway = mock(AiChatGateway.class);
        when(aiChatGateway.ask(org.mockito.ArgumentMatchers.anyString())).thenReturn("建议行程");

        TravelAssistantService travelAssistantService = new TravelAssistantService(aiChatGateway);
        TravelPlanRequest request = new TravelPlanRequest("东京", 5, 8000, "美食、动漫");

        TravelPlanResponse response = travelAssistantService.generatePlan(request);

        Assertions.assertEquals("东京", response.destination());
        Assertions.assertEquals("建议行程", response.itinerary());
    }

    /**
     * 验证提示词中包含用户关键输入。
     */
    @Test
    void shouldBuildPromptWithRequestFields() {
        AiChatGateway aiChatGateway = mock(AiChatGateway.class);
        when(aiChatGateway.ask(org.mockito.ArgumentMatchers.anyString())).thenReturn("OK");

        TravelAssistantService travelAssistantService = new TravelAssistantService(aiChatGateway);
        TravelPlanRequest request = new TravelPlanRequest("成都", 3, 3000, "火锅、熊猫");
        travelAssistantService.generatePlan(request);

        ArgumentCaptor<String> promptCaptor = ArgumentCaptor.forClass(String.class);
        verify(aiChatGateway).ask(promptCaptor.capture());
        String prompt = promptCaptor.getValue();

        Assertions.assertTrue(prompt.contains("成都"));
        Assertions.assertTrue(prompt.contains("3天"));
        Assertions.assertTrue(prompt.contains("3000元人民币"));
        Assertions.assertTrue(prompt.contains("火锅、熊猫"));
    }
}
