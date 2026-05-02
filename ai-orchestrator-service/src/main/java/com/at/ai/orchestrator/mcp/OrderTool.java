package com.at.ai.orchestrator.mcp;

import com.at.ai.orchestrator.model.OrderCreateRequest;
import com.at.ai.orchestrator.model.OrderResponse;
import org.springframework.ai.tool.annotation.Tool;


import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class OrderTool {

    private final WebClient webClient;

    public OrderTool(WebClient webClient) {
        this.webClient = webClient;
    }

    @Tool(name = "create_order", description = "Create order after payment success")
    public OrderResponse createOrder(OrderCreateRequest request) {

        OrderResponse response = webClient.post()
                .uri("http://localhost:8083/api/order/create")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(OrderResponse.class)
                .block();

        if (response == null) {
            throw new RuntimeException("Order service returned null response");
        }

        if (!"CREATED".equalsIgnoreCase(response.status())) {
            throw new RuntimeException("Order creation failed: " + response.message());
        }

        return response;
    }
}