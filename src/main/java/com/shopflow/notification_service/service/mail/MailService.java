package com.shopflow.notification_service.service.mail;

import com.shopflow.notification_service.dto.request.SendMailRequest;
import com.shopflow.notification_service.dto.response.SendMailResponse;

public interface MailService {
    SendMailResponse send(SendMailRequest sendMailRequest);
}
