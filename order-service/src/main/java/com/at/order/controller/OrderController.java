package com.at.order.controller;

import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @PostMapping("/create")
    public OrderResponse createOrder(@RequestBody OrderRequest request) {

        try {
            // 🔥 mock order creation
            String orderId = "ORD-" + System.currentTimeMillis();

            return new OrderResponse(
                    "CREATED",
                    orderId,
                    request.userId(),
                    request.productId(),
                    request.quantity(),
                    request.amount(),
                    "Order created successfully",
                    Instant.now()
            );

        } catch (Exception e) {

            return new OrderResponse(
                    "ERROR",
                    null,
                    request.userId(),
                    request.productId(),
                    request.quantity(),
                    request.amount(),
                    e.getMessage(),
                    Instant.now()
            );
        }
    }

    public record OrderRequest(String userId, String productId, int quantity, double amount) {}
}