package com.controlcdt.demo.service;

import com.controlcdt.demo.config.JwtPropierties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtService {

    private final JwtPropierties jwtPropierties;
    private final SecretKey keySecret;

    public JwtService(JwtPropierties jwtPropierties) {
        if(jwtPropierties.secret().length() < 32) {
            throw new IllegalArgumentException("JWT secret invalido, necesario 32 caracteres!");
        }
        this.jwtPropierties = jwtPropierties;
        this.keySecret = Keys.hmacShaKeyFor(jwtPropierties.secret().getBytes(StandardCharsets.UTF_8));
    }



    public String generateToken (String email) {
        Instant now = Instant.now();
        Instant expiration = now.plusMillis(jwtPropierties.expiration());

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(expiration))
                .signWith(keySecret)
                .compact();

    }

    private Claims parseClaims (String token) {
        return Jwts.parserBuilder()
                .setSigningKey(keySecret)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isValid (String token) {
        try {
            parseClaims(token);
            return true;
        }catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public String extractEmail (String token) {
        return parseClaims(token).getSubject();
    }

}
