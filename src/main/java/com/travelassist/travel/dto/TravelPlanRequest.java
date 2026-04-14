package com.travelassist.travel.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 旅行规划请求参数。
 *
 * @param destination 目的地
 * @param days 行程天数
 * @param budget 预算（人民币）
 * @param interests 兴趣偏好
 */
public record TravelPlanRequest(
        @NotBlank(message = "目的地不能为空")
        String destination,
        @NotNull(message = "行程天数不能为空")
        @Min(value = 1, message = "行程天数至少为1天")
        @Max(value = 30, message = "行程天数最多为30天")
        Integer days,
        @NotNull(message = "预算不能为空")
        @Min(value = 100, message = "预算至少为100元")
        Integer budget,
        @NotBlank(message = "兴趣偏好不能为空")
        String interests
) {
}
