package com.at.ai.orchestrator.model;

public record PaymentRequest(
        String userId,
        double amount
) {}