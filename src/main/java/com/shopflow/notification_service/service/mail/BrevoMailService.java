package com.shopflow.notification_service.service.mail;

import com.shopflow.notification_service.dto.request.SendMailRequest;
import com.shopflow.notification_service.dto.request.brevo.EmailRequest;
import com.shopflow.notification_service.dto.request.brevo.Recipient;
import com.shopflow.notification_service.dto.request.brevo.Sender;
import com.shopflow.notification_service.dto.response.SendMailResponse;
import com.shopflow.notification_service.dto.response.brevo.EmailResponse;
import com.shopflow.notification_service.exception.EmailNotificationSendingFailedException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import static org.springframework.http.HttpMethod.POST;
import static org.springframework.http.MediaType.APPLICATION_JSON;

@Service
@RequiredArgsConstructor
public class BrevoMailService implements MailService {
    @Value("${brevo.api.key}")
    private String brevoApiKey;
    @Value("${brevo.api.url}")
    private String brevoApiUrl;
    private final RestTemplate restTemplate;

    @Override
    public SendMailResponse send(SendMailRequest sendMailRequest) {
        EmailRequest emailRequest = buildMailRequestFrom(sendMailRequest);
        EmailResponse emailResponse = dispatch(emailRequest);
        if (emailResponse.getMessageId() != null) return buildMailResponseFor(sendMailRequest);
        throw new EmailNotificationSendingFailedException(
                "failed to send email to ".concat(sendMailRequest.getRecipient())
        );
    }

    private static SendMailResponse buildMailResponseFor(SendMailRequest sendMailRequest) {
        SendMailResponse sendMailResponse = new SendMailResponse();
        sendMailResponse.setChannel(sendMailRequest.getChannel().toString());
        sendMailResponse.setRecipient(sendMailRequest.getRecipient());
        sendMailResponse.setEventId(UUID.randomUUID().toString());
        sendMailResponse.setStatus("success");
        return sendMailResponse;
    }

    private static EmailRequest buildMailRequestFrom(SendMailRequest sendMailRequest) {
        Sender sender = new Sender();
        sender.setEmail("shopflow@gmail.com");
        sender.setName("ShopFlow");
        Recipient recipient = new Recipient();
        recipient.setEmail(sendMailRequest.getRecipient());
        recipient.setName("order service");
        EmailRequest emailRequest = new EmailRequest();
        emailRequest.setHtmlContent(sendMailRequest.getBody());
        emailRequest.setSubject(sendMailRequest.getSubject());
        emailRequest.setSender(sender);
        emailRequest.setRecipients(List.of(recipient));
        return emailRequest;
    }

    private EmailResponse dispatch(EmailRequest emailRequest) {
            String apiKey = brevoApiKey;
            String url = brevoApiUrl;
            URI uri = URI.create(url);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(APPLICATION_JSON);
            headers.set("api-key", apiKey);
            RequestEntity<EmailRequest> httpRequest = new RequestEntity<>(emailRequest, headers, POST, uri);
            return restTemplate.postForEntity(uri, httpRequest, EmailResponse.class).getBody();
        }
}
