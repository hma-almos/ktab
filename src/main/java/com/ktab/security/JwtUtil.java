package com.ktab.security;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    // Must be at least 32 characters for HS256
    private String secretString = "System.out.print(\"can you figure this out?\")"; 
    private long validityInMilliseconds = 86400000; // 24 hours

    private Key getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(Base64.getEncoder().encodeToString(secretString.getBytes()));
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String createToken(String username, String role) {
        Date now = new Date();
        Date validity = new Date(now.getTime() + validityInMilliseconds);

        return Jwts.builder()
                .subject(username) // .setSubject() is now .subject()
                .claim("role", role) // .setClaims() is replaced by builder methods
                .issuedAt(now)
                .expiration(validity)
                .signWith(getSigningKey()) // Algorithm is detected automatically
                .compact();
    }

    public String getUsername(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey) getSigningKey()) // .setSigningKey() is now .verifyWith()
                .build()
                .parseSignedClaims(token) // .parseClaimsJws() is now .parseSignedClaims()
                .getPayload() // .getBody() is now .getPayload()
                .getSubject();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                .verifyWith((SecretKey) getSigningKey())
                .build()
                .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}