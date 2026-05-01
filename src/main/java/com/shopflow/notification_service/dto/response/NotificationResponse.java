package com.shopflow.notification_service.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NotificationResponse {
    private String eventId;

    private String status;

    private String channel;

    private String userId;

    private String recipient;
}
