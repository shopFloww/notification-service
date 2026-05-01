package com.shopflow.notification_service.dto.request.brevo;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Recipient {
    private String email;

    private String name;
}
