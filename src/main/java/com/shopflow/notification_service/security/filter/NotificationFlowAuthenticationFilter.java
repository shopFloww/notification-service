package com.shopflow.notification_service.security.filter;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.shopflow.notification_service.security.dtos.requests.LoginRequest;
import com.shopflow.notification_service.security.dtos.response.LoginResponse;
import com.shopflow.notification_service.security.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Configuration
@AllArgsConstructor
@Component
public class NotificationFlowAuthenticationFilter extends OncePerRequestFilter {

    private final ObjectMapper objectMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        boolean isAuthRequest = request.getMethod().equals(HttpMethod.POST.name()) && request.getServletPath().equals("/login");
        if(isAuthRequest) {
           InputStream requestStream = request.getInputStream();
           LoginRequest loginRequest = objectMapper.readValue(requestStream, LoginRequest.class);
           Authentication authentication = new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());
           Authentication authenticationResult = authenticationManager.authenticate(authentication);
           String token = jwtService.generateToken(authenticationResult);

           LoginResponse tokens = new LoginResponse();
           tokens.setAccessToken(token);
           tokens.setType("Bearer");
           response.setContentType("application/json");
           response.getOutputStream().write(objectMapper.writeValueAsBytes(tokens));
           response.flushBuffer();
           return;
       }
       filterChain.doFilter(request, response);
    }

}
