package com.travelassist;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * AI旅行助手应用启动类。
 */
@SpringBootApplication
public class TravelAssistantApplication {

    /**
     * 应用启动入口方法。
     *
     * @param args 启动参数
     */
    public static void main(String[] args) {
        SpringApplication.run(TravelAssistantApplication.class, args);
    }
}
