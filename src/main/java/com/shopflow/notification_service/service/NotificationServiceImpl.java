package com.shopflow.notification_service.service;

import com.shopflow.notification_service.dto.request.NotificationRequest;
import com.shopflow.notification_service.dto.request.SendMailRequest;
import com.shopflow.notification_service.dto.response.NotificationResponse;
import com.shopflow.notification_service.exception.NotificationSendingFailedException;
import com.shopflow.notification_service.model.NotificationLog;
import com.shopflow.notification_service.repository.NotificationLogRepository;
import com.shopflow.notification_service.service.mail.BrevoMailService;
import com.shopflow.notification_service.service.mail.MailService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class NotificationServiceImpl implements NotificationService {
    private final MailService mailService;
    private final NotificationLogRepository notificationLogRepository;
    private final ModelMapper modelMapper;

    @Override
    public NotificationResponse send(NotificationRequest notificationRequest) {
        switch (notificationRequest.getChannel()) {
            case EMAIL -> {
                mailService.send(modelMapper.map(notificationRequest, SendMailRequest.class));
                return createNotificationLogFor(notificationRequest);
            }
            default -> throw new NotificationSendingFailedException(
                    String.format("notification sending via %s is currently unavailable.",
                            notificationRequest.getChannel())
            );
        }
    }

    private NotificationResponse createNotificationLogFor(NotificationRequest notificationRequest) {
        NotificationLog notification = modelMapper.map(notificationRequest, NotificationLog.class);
        NotificationLog notificationLog = notificationLogRepository.save(notification);
        return modelMapper.map(notificationLog, NotificationResponse.class);
    }


}
