package com.shopflow.notification_service.security.manager;

import com.shopflow.notification_service.exception.UnsupportedAuthenticationFlowException;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Set;

@AllArgsConstructor
@Component
public class NotificationFlowAuthenticationManager implements AuthenticationManager {
    private final Set<AuthenticationProvider> authenticationProviders;

    @Override
    public Authentication authenticate(Authentication authentication) {
        AuthenticationProvider authProvider = authenticationProviders.stream()
                .filter(authenticationProvider ->
                        authenticationProvider.supports(authentication.getClass()))
                .findFirst().orElseThrow(() -> new UnsupportedAuthenticationFlowException("Authentication provider not supported"));
        return authProvider.authenticate(authentication);
    }
}
