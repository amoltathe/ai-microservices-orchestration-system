package com.at.ai.orchestrator.model;
public record PaymentResponse(
        String status,
        String transactionId,
        String message
) {}