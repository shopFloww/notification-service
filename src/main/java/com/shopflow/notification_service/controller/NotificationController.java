package com.shopflow.notification_service.controller;

import com.shopflow.notification_service.dto.request.NotificationRequest;
import com.shopflow.notification_service.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notification")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<?> sendNotification(@Valid @RequestBody NotificationRequest notificationRequest) {
        return ResponseEntity.ok(notificationService.send(notificationRequest));
    }


}
