package com.shopflow.notification_service.dto.request;

import com.shopflow.notification_service.model.Channel;
import com.shopflow.notification_service.model.Type;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificationRequest {
    private String userId;

    private String recipient;

    private String subject;
    @NotEmpty(message = "notification content cannot be empty")
    @NotNull(message = "body must be present in notification request")
    private String body;

    private Type type;

    private Channel channel;

}
