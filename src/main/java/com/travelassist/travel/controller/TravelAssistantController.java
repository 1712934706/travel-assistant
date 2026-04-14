package com.travelassist.travel.controller;

import com.travelassist.travel.dto.TravelPlanRequest;
import com.travelassist.travel.dto.TravelPlanResponse;
import com.travelassist.travel.service.TravelAssistantService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * AI旅行助手HTTP接口控制器。
 */
@RestController
@RequestMapping("/api/travel")
public class TravelAssistantController {

    private final TravelAssistantService travelAssistantService;

    /**
     * 构造控制器。
     *
     * @param travelAssistantService 旅行助手服务
     */
    public TravelAssistantController(TravelAssistantService travelAssistantService) {
        this.travelAssistantService = travelAssistantService;
    }

    /**
     * 生成旅行计划。
     *
     * @param request 旅行规划请求
     * @return 旅行规划响应
     */
    @PostMapping("/plan")
    public TravelPlanResponse plan(@Valid @RequestBody TravelPlanRequest request) {
        return travelAssistantService.generatePlan(request);
    }
}
