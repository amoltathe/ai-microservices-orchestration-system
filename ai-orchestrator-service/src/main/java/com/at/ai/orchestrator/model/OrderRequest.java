package com.at.ai.orchestrator.model;

public record OrderRequest(
        String productId,
        String userId,
        int quantity,
        double amount
) {}