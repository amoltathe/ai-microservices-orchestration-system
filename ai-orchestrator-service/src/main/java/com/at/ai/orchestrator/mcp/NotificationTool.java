package com.at.ai.orchestrator.mcp;

import com.at.ai.orchestrator.model.NotificationRequest;
import com.at.ai.orchestrator.model.NotificationResponse;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class NotificationTool {

    private final WebClient webClient;

    public NotificationTool(WebClient webClient) {
        this.webClient = webClient;
    }

    @Tool(name = "send_notification", description = "Send order status notification to user")
    public NotificationResponse sendNotification(NotificationRequest request) {

        NotificationResponse response = webClient.post()
                .uri("http://localhost:8084/api/notification/send")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(NotificationResponse.class)
                .block();

        if (response == null) {
            throw new RuntimeException("Notification service returned null response");
        }

        if (!"SUCCESS".equalsIgnoreCase(response.status())) {
            throw new RuntimeException("Notification failed: " + response.message());
        }

        return response;
    }
}