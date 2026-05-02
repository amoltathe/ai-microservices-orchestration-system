package com.at.notification;


public record NotificationRequest(
        String userId,
        String message
) {}