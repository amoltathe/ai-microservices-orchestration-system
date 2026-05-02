package com.at.payment.controller;


import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
@Slf4j
@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @PostMapping("/process")
    public PaymentResponse processPayment(@RequestBody PaymentRequest request) {
        log.info("Processing payment for userId={}, amount={}",
                request.userId(), request.amount());
        try {
            // 🔥 mock logic
            if (request.amount() <= 0) {
                return new PaymentResponse(
                        "FAILED",
                        null,
                        request.userId(),
                        request.amount(),
                        "INR",
                        "Invalid amount",
                        Instant.now()
                );
            }

            return new PaymentResponse(
                    "SUCCESS",
                    "TXN-" + System.currentTimeMillis(),
                    request.userId(),
                    request.amount(),
                    "INR",
                    "Payment processed successfully",
                    Instant.now()
            );

        } catch (Exception e) {

            return new PaymentResponse(
                    "ERROR",
                    null,
                    request.userId(),
                    request.amount(),
                    "INR",
                    e.getMessage(),
                    Instant.now()
            );
        }
    }


}