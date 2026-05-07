package com.Vybe.Vybe.Service;

import javax.crypto.SecretKey; // ✅ correct


import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.annotation.JsonTypeInfo.Id;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private static final String SECRET = "12345678901234567890123456789012"; // must be 32 chars for HS256
    private final SecretKey  key = Keys.hmacShaKeyFor(SECRET.getBytes());

    private static final long EXPIRATION = 1000L * 60 * 60 * 24 * 7; 

    // Generate token with email and role
    public String generateToken(Long Id, String email, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);
        claims.put("userId", Id);
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
    
    public Long extractUserId(String token) {
        return getClaims(token).get("userId", Long.class);
    }


    // Extract email (subject) from token
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    // Extract role from token
    public String extractRole(String token) {
        return getClaims(token).get("role", String.class);
    }

    // Validate token against email
    public boolean isTokenValid(String token, String email) {
        return email.equals(extractUsername(token)) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        Date expiration = getClaims(token).getExpiration();
        return expiration.before(new Date());
    }

    // Helper to parse claims
    private Claims getClaims(String token) {
        return Jwts.parser()                   // ✅ replaces parserBuilder()
                .verifyWith(key)               // ✅ replaces setSigningKey()
                .build()
                .parseSignedClaims(token)      // ✅ replaces parseClaimsJws()
                .getPayload();                 // ✅ replaces getBody()
    }
}
