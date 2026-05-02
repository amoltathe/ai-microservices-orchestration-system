package com.at.ai.orchestrator.model;


/**
 * Utility mapper class for transforming OrderRequest
 * into step-specific DTOs.
 *
 * DESIGN:
 * - final → cannot be extended
 * - private constructor → cannot be instantiated
 * - static methods → stateless + reusable
 */
public final class RequestMapper {

    private RequestMapper() {
        // prevent instantiation
    }

    public static InventoryRequest toInventory(OrderRequest req) {
        return new InventoryRequest(
                req.productId(),
                req.quantity()
        );
    }

    public static PaymentRequest toPayment(OrderRequest req) {
        return new PaymentRequest(
                req.userId(),
                req.amount()
        );
    }

    public static OrderCreateRequest toOrder(OrderRequest req) {
        return new OrderCreateRequest(
                req.userId(),
                req.productId(),
                req.quantity(),
                req.amount()
        );
    }

    public static NotificationRequest toNotification(OrderRequest req) {
        return new NotificationRequest(
                req.userId(),
                "Your order has been placed successfully"
        );
    }
}