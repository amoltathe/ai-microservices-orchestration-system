package com.at.notification;


import java.time.Instant;

public record NotificationResponse(

        String status,   // SUCCESS / FAILED / ERROR
        String userId,
        String message,
        Instant timestamp

) {}