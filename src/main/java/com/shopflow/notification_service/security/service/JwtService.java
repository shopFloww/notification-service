package com.shopflow.notification_service.security.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {
    String generateToken(Authentication authentication);

    UserDetails verify(String jwt);
}
