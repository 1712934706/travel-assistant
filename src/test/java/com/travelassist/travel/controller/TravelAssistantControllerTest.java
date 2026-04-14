package com.travelassist.travel.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.travelassist.travel.dto.TravelPlanRequest;
import com.travelassist.travel.dto.TravelPlanResponse;
import com.travelassist.travel.service.TravelAssistantService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 旅行助手控制器单元测试。
 */
@WebMvcTest(TravelAssistantController.class)
class TravelAssistantControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private TravelAssistantService travelAssistantService;

    /**
     * 验证接口在参数合法时可返回旅行计划。
     *
     * @throws Exception 执行MockMvc请求异常
     */
    @Test
    void shouldReturnTravelPlanWhenRequestIsValid() throws Exception {
        TravelPlanRequest request = new TravelPlanRequest("大阪", 4, 6000, "购物、美食");
        when(travelAssistantService.generatePlan(request))
                .thenReturn(new TravelPlanResponse("大阪", "Day1 ..."));

        mockMvc.perform(post("/api/travel/plan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.destination").value("大阪"))
                .andExpect(jsonPath("$.itinerary").value("Day1 ..."));
    }

    /**
     * 验证接口在参数非法时返回400。
     *
     * @throws Exception 执行MockMvc请求异常
     */
    @Test
    void shouldReturnBadRequestWhenRequestIsInvalid() throws Exception {
        String invalidRequest = """
                {
                  "destination": "",
                  "days": 0,
                  "budget": 80,
                  "interests": ""
                }
                """;

        mockMvc.perform(post("/api/travel/plan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequest))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("请求参数校验失败"));
    }
}
