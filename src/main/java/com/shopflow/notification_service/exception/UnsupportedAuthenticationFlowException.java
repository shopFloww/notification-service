package com.shopflow.notification_service.exception;

public class UnsupportedAuthenticationFlowException extends RuntimeException {
    public UnsupportedAuthenticationFlowException(String message) {
        super(message);
    }
}
