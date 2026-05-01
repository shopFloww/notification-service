package com.shopflow.notification_service.exception;

public class NotificationSendingFailedException extends NotificationFlowException {
    public NotificationSendingFailedException(String message) {
        super(message);
    }
}
