package com.at.inventory.controller;


import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@Slf4j
@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @GetMapping("/check")
    public InventoryResponse checkInventory(
            @RequestParam("productId") String productId,
            @RequestParam("quantity") int quantity
    ) {
        log.info("Checking inventory for productId={}, quantity={}",
                productId, quantity);
        try {
            // 🔥 Mock inventory logic
            int availableQty = 5;

            if (quantity <= availableQty) {
                return new InventoryResponse(
                        true,
                        productId,
                        quantity,
                        availableQty,
                        "SUCCESS",
                        "Inventory available",
                        Instant.now()
                );
            }

            return new InventoryResponse(
                    false,
                    productId,
                    quantity,
                    availableQty,
                    "OUT_OF_STOCK",
                    "Insufficient inventory",
                    Instant.now()
            );

        } catch (Exception e) {

            return new InventoryResponse(
                    false,
                    productId,
                    quantity,
                    0,
                    "ERROR",
                    e.getMessage(),
                    Instant.now()
            );
        }
    }
}