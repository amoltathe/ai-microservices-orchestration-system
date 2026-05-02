package com.at.ai.orchestrator.mcp;

import com.at.ai.orchestrator.model.PaymentRequest;
import com.at.ai.orchestrator.model.PaymentResponse;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;

@Component
public class PaymentTool {    private final WebClient webClient;

    public PaymentTool(WebClient webClient) {
        this.webClient = webClient;
    }

    @Tool(name = "process_payment", description = "Process user payment safely")
    public PaymentResponse processPayment(PaymentRequest request) {

        PaymentResponse response = webClient.post()
                .uri("http://localhost:8082/api/payment/process")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(PaymentResponse.class)
                .block(Duration.ofSeconds(3));

        if (response == null) {
            throw new RuntimeException("Payment service returned null response");
        }

        if (!"SUCCESS".equalsIgnoreCase(response.status())) {
            throw new RuntimeException("Payment failed: " + response.message());
        }

        return response;
    }

}