package com.at.ai.orchestrator.model;

public record NotificationRequest(
        String userId,
        String message
) {}