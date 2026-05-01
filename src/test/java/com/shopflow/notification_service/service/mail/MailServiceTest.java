package com.shopflow.notification_service.service.mail;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
public class MailServiceTest {

    @Autowired
    private JavaMailSender mailSender;

    @Test
    void testCanSendEmailViaGmail() {
        String subject = "Test Subject";
        String body = "Test Body";
        String recipient = "lipitiy814@dwseal.com";
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(recipient);
        mail.setSubject(subject);
        mail.setText(body);
        assertDoesNotThrow(() -> mailSender.send(mail));
    }

}
