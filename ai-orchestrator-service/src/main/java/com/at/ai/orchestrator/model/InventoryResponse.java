package com.at.ai.orchestrator.model;



import java.time.Instant;

public record InventoryResponse(

        boolean available,

        String productId,

        int requestedQuantity,

        int availableQuantity,

        String status,   // SUCCESS / OUT_OF_STOCK / ERROR

        String message,

        Instant timestamp

) {}