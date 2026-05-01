package com.shopflow.notification_service.exception.handler;


import com.shopflow.notification_service.dto.response.NotificationFlowResponse;
import com.shopflow.notification_service.exception.NotificationFlowException;
import jakarta.servlet.ServletException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<NotificationFlowResponse<?>> handleMethodArgumentInvalidException(MethodArgumentNotValidException ex) {
        NotificationFlowResponse<?> notificationFlowResponse = new NotificationFlowResponse<>();
        notificationFlowResponse.setMessage(ex.getMessage());
        notificationFlowResponse.buildErrorResponse(List.of(ex.getMessage()));
        return new ResponseEntity<>(notificationFlowResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<NotificationFlowResponse<?>> handleAuthenticationException(AuthenticationException ex) {
        NotificationFlowResponse<?> notificationFlowResponse = new NotificationFlowResponse<>();
        notificationFlowResponse.setMessage(ex.getMessage());
        notificationFlowResponse.buildErrorResponse(List.of(ex.getMessage()));
        return new ResponseEntity<>(notificationFlowResponse, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(ServletException.class)
    public ResponseEntity<NotificationFlowResponse<?>> handleServletException(ServletException ex) {
        NotificationFlowResponse<?> notificationFlowResponse = new NotificationFlowResponse<>();
        notificationFlowResponse.setMessage(ex.getMessage());
        notificationFlowResponse.buildErrorResponse(List.of(ex.getMessage()));
        return new ResponseEntity<>(notificationFlowResponse, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(NotificationFlowException.class)
    public ResponseEntity<NotificationFlowResponse<?>> handleNotificationFlowException(NotificationFlowException ex) {
        NotificationFlowResponse<?> notificationFlowResponse = new NotificationFlowResponse<>();
        notificationFlowResponse.setMessage(ex.getMessage());
        notificationFlowResponse.buildErrorResponse(List.of(ex.getMessage()));
        return new ResponseEntity<>(notificationFlowResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<NotificationFlowResponse<?>> handleNotificationFlowException(Exception ex) {
        ex.printStackTrace();
        NotificationFlowResponse<?> notificationFlowResponse = new NotificationFlowResponse<>();
        notificationFlowResponse.setMessage(ex.getMessage());
        notificationFlowResponse.buildErrorResponse(List.of(ex.getMessage()));
        return new ResponseEntity<>(notificationFlowResponse, HttpStatus.BAD_REQUEST);
    }




}
