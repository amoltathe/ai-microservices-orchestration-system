# ai-microservices-orchestration-system
AI Orchestrator Microservices (Spring Boot + MCP + JDK 21)

🚀 Overview
<pre>
This project demonstrates an AI-driven microservices orchestration system using:

JDK 21
Spring Boot 3.x
Spring AI (LLM integration)
MCP-style Tool Execution (Model Context Protocol pattern)

The system uses an LLM as a workflow planner, which dynamically decides execution steps and triggers microservices via tools.
</pre>
<pre>
🧩 Architecture
Client
  ↓
Orchestrator Service (AI Brain)
  ↓
LLM Planner (Spring AI)
  ↓
Execution Engine (Handlers / MCP Tools)
  ↓
---------------------------------------
| Inventory | Payment | Order | Notification |
---------------------------------------
</pre>
<pre>
🛠️ Tech Stack
Java 21
Spring Boot 3.x
Spring AI (OpenAI / Ollama)
WebClient (Reactive HTTP)
Lombok
SLF4J Logging
Maven
📦 Microservices
1️⃣ Inventory Service (Port: 8081)
</pre>
Checks product availability.

Endpoint

GET /api/inventory/check?productId=xxx&quantity=2
2️⃣ Payment Service (Port: 8082)

Processes user payment.

Endpoint

POST /api/payment/process
3️⃣ Order Service (Port: 8083)

Creates order after payment.

Endpoint

POST /api/order/create
4️⃣ Notification Service (Port: 8084)

Sends order notifications.

Endpoint

POST /api/notification/send
5️⃣ AI Orchestrator Service (Port: 8080)

Acts as the central brain:

Calls LLM to generate execution steps
Executes tools dynamically
Validates allowed steps
Maintains traceability
🤖 MCP (Model Context Protocol) Pattern

Each microservice is wrapped as a Tool:

@Tool(name = "process_payment", description = "Process user payment")

The LLM generates:

["check_inventory", "process_payment", "create_order", "send_notification"]

The orchestrator maps these steps to handlers:

Map<String, Consumer<OrderRequest>> handlers;
🧠 LLM Planner
Prompt Example
You are a workflow planner.

Convert this order into execution steps:
- check_inventory
- process_payment
- create_order
- send_notification

Rules:
- Return ONLY JSON array
Output
["check_inventory","process_payment","create_order","send_notification"]
🔄 Execution Flow
Client sends order request
LLM generates plan
Orchestrator validates steps
Executes tools sequentially
Returns structured response
📄 API Example
Request
POST /api/order

{
  "userId": "user123",
  "productId": "cheerios",
  "quantity": 2,
  "amount": 100
}
Response
{
  "status": "SUCCESS",
  "executedSteps": [
    "check_inventory",
    "process_payment",
    "create_order",
    "send_notification"
  ],
  "traceId": "abc-123",
  "timestamp": "2026-05-02T12:45:00Z"
}
🔍 Observability
✔ Trace ID (Distributed Tracing)
Auto-generated per request
Propagated via X-TRACE-ID
Stored in MDC
✔ Logging
Structured logs using SLF4J
Includes traceId
⚙️ Configuration (application.yml)
spring:
  ai:
    openai:
      api-key: ${OPENAI_API_KEY}
      chat:
        options:
          model: gpt-4o-mini

    ollama:
      base-url: http://localhost:11434
      chat:
        options:
          model: qwen2.5-coder:14b
▶️ Run Instructions
1. Start services

Run each service:

Inventory → 8081
Payment   → 8082
Order     → 8083
Notification → 8084
Orchestrator → 8080
2. (Optional) Start Ollama
ollama run qwen2.5-coder:14b
3. Test via Postman
POST http://localhost:8080/api/order
🔐 Safety Layer
Only allowed steps are executed
LLM output is validated
Prevents arbitrary tool execution
