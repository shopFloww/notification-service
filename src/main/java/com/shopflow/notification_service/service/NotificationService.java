package com.shopflow.notification_service.service;

import com.shopflow.notification_service.dto.request.NotificationRequest;
import com.shopflow.notification_service.dto.response.NotificationResponse;

public interface NotificationService {
    NotificationResponse send(NotificationRequest notificationRequest);
}

