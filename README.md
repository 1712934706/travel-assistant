# Travel Assistant

基于 `Java 21 + Spring Boot + Spring AI + Maven` 的 AI 旅行助手示例工程。

## 功能

- 提供旅行规划接口：`POST /api/travel/plan`
- 根据用户目的地、天数、预算、兴趣偏好生成 AI 行程建议
- 使用 Spring AI 对接 OpenAI 模型

## 环境要求

- JDK 21
- Maven 3.9+
- OpenAI API Key

## 启动方式

1. 设置环境变量：

```bash
export OPENAI_API_KEY=你的Key
```

2. 启动应用：

```bash
mvn spring-boot:run
```

## 接口示例

请求：

```bash
curl -X POST "http://localhost:8080/api/travel/plan" \
  -H "Content-Type: application/json" \
  -d '{
    "destination":"东京",
    "days":5,
    "budget":8000,
    "interests":"美食、动漫、购物"
  }'
```

响应（示例）：

```json
{
  "destination": "东京",
  "itinerary": "Day1...Day2..."
}
```

## 测试

```bash
mvn test
```
