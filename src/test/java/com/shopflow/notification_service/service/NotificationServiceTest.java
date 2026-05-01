package com.shopflow.notification_service.service;

import com.shopflow.notification_service.dto.request.NotificationRequest;
import com.shopflow.notification_service.dto.request.SendMailRequest;
import com.shopflow.notification_service.dto.response.NotificationResponse;
import com.shopflow.notification_service.model.NotificationLog;
import com.shopflow.notification_service.repository.NotificationLogRepository;
import com.shopflow.notification_service.service.mail.MailService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static com.shopflow.notification_service.model.Channel.EMAIL;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class NotificationServiceTest {
    @Mock
    private ModelMapper modelMapper;
    @Mock
    private NotificationLogRepository notificationLogRepository;
    @Mock
    private MailService mailService;

    @InjectMocks
    private NotificationServiceImpl notificationService;


    @Test
    @DisplayName(
            """
               Given:
               - I have a working notification service
               - I have a valid notification message
               When:
               - I send notification
               Assert:
               - I receive response with success message
               - That status of the response is success
            """
    )
    void testCanSendNotification() {
        SendMailRequest sendMailRequest = new SendMailRequest();
        NotificationLog notificationLog = new NotificationLog();
        NotificationLog savedNotificationLog = new NotificationLog();
        NotificationRequest notificationRequest = buildNotificationRequest();
        NotificationResponse notificationResponse = new NotificationResponse();
        notificationResponse.setEventId("1234");
        savedNotificationLog.setId("123");
        when(modelMapper.map(notificationRequest, SendMailRequest.class)).thenReturn(sendMailRequest);
        when(modelMapper.map(savedNotificationLog, NotificationResponse.class)).thenReturn(notificationResponse);
        when(modelMapper.map(notificationRequest, NotificationLog.class)).thenReturn(notificationLog);
        when(notificationLogRepository.save(any(NotificationLog.class))).thenReturn(savedNotificationLog);
        NotificationResponse response = notificationService.send(notificationRequest);
        assertThat(response).isNotNull();
        assertThat(response.getEventId()).isNotNull();
        assertThat(response.getEventId()).isNotEmpty();
    }

    private static NotificationRequest buildNotificationRequest() {
        NotificationRequest notificationRequest = new NotificationRequest();
        notificationRequest.setRecipient("lipitiy814@dwseal.com");
        notificationRequest.setBody("This is a test message");
        notificationRequest.setSubject("test");
        notificationRequest.setChannel(EMAIL);
        return notificationRequest;
    }
}
