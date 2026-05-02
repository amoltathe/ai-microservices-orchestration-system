package com.at.ai.orchestrator.model;

import java.time.Instant;

public record OrderResponse(

        String status,        // SUCCESS / FAILED / ERROR
        String orderId,
        String userId,
        String productId,
        int quantity,
        double amount,
        String message,
        Instant timestamp

) {}