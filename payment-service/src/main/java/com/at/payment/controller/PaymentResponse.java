package com.at.payment.controller;
import java.time.Instant;

public record PaymentResponse(

        String status,          // SUCCESS / FAILED / ERROR
        String transactionId,
        String userId,
        double amount,
        String currency,
        String message,
        Instant timestamp

) {}