package com.shopflow.notification_service.security.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Base64;

import static com.auth0.jwt.algorithms.Algorithm.HMAC256;
import static java.time.Instant.now;

@Service
@RequiredArgsConstructor
@Slf4j
public class JwtServiceImpl implements JwtService {
    private final UserDetailsService userDetailsService;
    @Value("${jwt.signing.key}")
    private String jwtSigningKey;
    @Override
    public String generateToken(Authentication authentication) {
        return JWT.create()
                .withClaim("username", authentication.getPrincipal().toString())
                .withExpiresAt(now().plusSeconds(86400))
                .sign(HMAC256(Base64.getEncoder()
                        .encode(jwtSigningKey.getBytes())));
    }

    @Override
    public UserDetails verify(String jwt) {
        JWTVerifier jwtVerifier = JWT.require(HMAC256(Base64.getEncoder()
                        .encode(jwtSigningKey.getBytes())))
                        .withClaimPresence("username")
                        .build();
        DecodedJWT decodedJWT  = jwtVerifier.verify(jwt);
        String username = decodedJWT.getClaim("username").asString();
        return userDetailsService.loadUserByUsername(username);
    }
}
