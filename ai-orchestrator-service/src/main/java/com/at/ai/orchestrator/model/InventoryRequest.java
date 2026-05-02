package com.at.ai.orchestrator.model;

public record InventoryRequest(
        String productId,
        int quantity
) {}