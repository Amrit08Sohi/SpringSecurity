package com.amrit.SpringSecurity.SecurityConfig;

import com.amrit.SpringSecurity.Model.AppUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

@Service
public class JWTService {

    @Value("${jwt.secretKey}")
    private String secretKey;
    private final Logger logger = LoggerFactory.getLogger(JWTService.class);
    private SecretKey getSecretKey() {
        logger.info("generating secret key...");
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateJwtToken(AppUser user) {
        logger.info("generating token...");
        return Jwts.builder()
                .subject(user.getUsername())
                .claims(Map.of("userId", user.getId(), "role", user.getAuthorities()))
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000*60*10))
                .signWith(getSecretKey())
                .compact();
    }

    public String getUsernameFromToken(String jwt) {
        Claims claims = Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(jwt)
                .getPayload();

        logger.info("Username: {}", claims.getSubject());

        return claims.getSubject();
    }






}
