package com.at.payment.controller;

public record PaymentRequest(
        String userId,
        double amount
) {}