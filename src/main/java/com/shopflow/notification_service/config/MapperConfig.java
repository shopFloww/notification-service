package com.shopflow.notification_service.config;


import com.shopflow.notification_service.dto.request.NotificationRequest;
import com.shopflow.notification_service.model.NotificationLog;
import com.shopflow.notification_service.repository.NotificationLogRepository;
import com.shopflow.notification_service.service.NotificationService;
import com.shopflow.notification_service.service.NotificationServiceImpl;
import com.shopflow.notification_service.service.mail.BrevoMailService;
import com.shopflow.notification_service.service.mail.MailService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@Slf4j
public class MapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.addMappings(new PropertyMap<NotificationRequest, NotificationLog>() {
            @Override
            protected void configure() {
                skip().setId(null);
            }
        });
        return modelMapper;
    }



}
