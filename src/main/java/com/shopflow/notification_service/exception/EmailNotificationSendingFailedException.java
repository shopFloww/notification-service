package com.shopflow.notification_service.exception;

public class EmailNotificationSendingFailedException extends NotificationFlowException {
    public EmailNotificationSendingFailedException(String message) {
        super(message);
    }
}
