package com.shopflow.notification_service.security.config;

import com.shopflow.notification_service.security.filter.NotificationFlowAuthenticationFilter;
import com.shopflow.notification_service.security.filter.NotificationFlowAuthorizationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import java.util.List;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   NotificationFlowAuthenticationFilter authenticationFilter,
                                                   NotificationFlowAuthorizationFilter authorizationFilter) throws Exception {

        return http
                .addFilterAt(authenticationFilter, BasicAuthenticationFilter.class)
                .addFilterAt(authorizationFilter, UsernamePasswordAuthenticationFilter.class)
                .csrf(c->c.disable())
                .authorizeHttpRequests(request -> request.requestMatchers("/login").permitAll())
                .authorizeHttpRequests(request -> request.requestMatchers(HttpMethod.POST,"/api/v1/notification").hasRole("USER"))
                .build();
    }


    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        List<UserDetails> users =List.of(
                User.withUsername("john@gmail.com").password(passwordEncoder.encode("john123")).roles("USER").build(),
                User.withUsername("james@gmail.com.com").password(passwordEncoder.encode("james123")).roles("ADMIN").build()
        );
        return new InMemoryUserDetailsManager(users);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return  new BCryptPasswordEncoder();
    }
}
