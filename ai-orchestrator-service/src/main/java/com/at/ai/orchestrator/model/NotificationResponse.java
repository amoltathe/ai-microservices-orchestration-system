package com.at.ai.orchestrator.model;

public record NotificationResponse(
        String status,
        String messageId,
        String message
) {}