package com.at.ai.orchestrator.mcp;

import com.at.ai.orchestrator.model.InventoryRequest;
import com.at.ai.orchestrator.model.InventoryResponse;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class InventoryTool {

    private final WebClient webClient;

    public InventoryTool(WebClient webClient) {
        this.webClient = webClient;
    }

    @Tool(name = "check_inventory", description = "Check product availability in inventory")
    public InventoryResponse checkInventory(InventoryRequest request) {

        InventoryResponse response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("localhost")
                        .port(8081)
                        .path("/api/inventory/check")
                        .queryParam("productId", request.productId())
                        .queryParam("quantity", request.quantity())
                        .build()
                )
                .retrieve()
                .bodyToMono(InventoryResponse.class)
                .block();

        if (response == null || !response.available()) {
            throw new RuntimeException("Inventory not available");
        }

        return response;
    }
}