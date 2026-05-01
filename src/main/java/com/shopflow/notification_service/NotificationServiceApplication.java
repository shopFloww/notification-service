package com.shopflow.notification_service;

import com.shopflow.notification_service.repository.NotificationLogRepository;
import com.shopflow.notification_service.service.NotificationService;
import com.shopflow.notification_service.service.NotificationServiceImpl;
import com.shopflow.notification_service.service.mail.BrevoMailService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
public class NotificationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotificationServiceApplication.class, args);
	}


}
