package com.shopflow.notification_service.service.mail;

import com.shopflow.notification_service.dto.request.SendMailRequest;
import com.shopflow.notification_service.dto.response.SendMailResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Primary
public class GmailEmailService implements MailService{
    private final JavaMailSender javaMailSender;
    @Override
    public SendMailResponse send(SendMailRequest sendMailRequest) {
        String subject = sendMailRequest.getSubject();
        String body = sendMailRequest.getBody();
        String recipient = sendMailRequest.getRecipient();
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(recipient);
        mail.setSubject(subject);
        mail.setText(body);

        javaMailSender.send(mail);

        SendMailResponse sendMailResponse = new SendMailResponse();
        sendMailResponse.setChannel(sendMailRequest.getChannel().toString());
        sendMailResponse.setRecipient(recipient);
        sendMailResponse.setStatus("SENT");
        return sendMailResponse;
    }
}
