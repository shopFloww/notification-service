package com.shopflow.notification_service.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SendMailResponse {
    private String eventId;

    private String status;

    private String channel;

    private String userId;

    private String recipient;
}
