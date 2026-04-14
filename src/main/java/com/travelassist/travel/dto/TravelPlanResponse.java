package com.travelassist.travel.dto;

/**
 * 旅行规划响应结果。
 *
 * @param destination 目的地
 * @param itinerary AI生成的行程建议
 */
public record TravelPlanResponse(
        String destination,
        String itinerary
) {
}
