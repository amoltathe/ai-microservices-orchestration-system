package com.at.order.controller;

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