package com.at.ai.orchestrator.model;

public record OrderCreateRequest(
        String userId,
        String productId,
        int quantity,
        double amount
) {}