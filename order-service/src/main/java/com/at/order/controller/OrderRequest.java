package com.at.order.controller;

public record OrderRequest(
        String productId,
        String userId,
        int quantity,
        double amount
) {}