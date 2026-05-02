package com.at.notification;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@Slf4j
@RestController
@RequestMapping("/api/notification")
public class NotificationController {

    @PostMapping("/send")
    public NotificationResponse sendNotification(
            @RequestBody NotificationRequest request
    ) {
        log.info("Sending notification to userId={}", request.userId());
        try {
            // 🔥 mock logic (email/SMS/push)
            System.out.println("Sending notification to user: " + request.userId());

            return new NotificationResponse(
                    "SUCCESS",
                    request.userId(),
                    "Notification sent: " + request.message(),
                    Instant.now()
            );

        } catch (Exception e) {

            return new NotificationResponse(
                    "ERROR",
                    request.userId(),
                    e.getMessage(),
                    Instant.now()
            );
        }
    }
}