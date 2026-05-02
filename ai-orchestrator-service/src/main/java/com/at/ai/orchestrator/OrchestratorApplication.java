package com.at.ai.orchestrator;

import com.at.ai.orchestrator.config.OrchestratorProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@EnableConfigurationProperties(OrchestratorProperties.class)
@SpringBootApplication
public class OrchestratorApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrchestratorApplication.class, args);
    }
    /*

    Postman
  ↓
OrderController
  ↓
OrchestrationService.process()
  ↓
LlmPlannerService (LLM)
  ↓
Steps:
   check_inventory
   process_payment
   create_order
   send_notification
  ↓
MCP Tools executed
  ↓
Response → "ORDER COMPLETED"

     */
}