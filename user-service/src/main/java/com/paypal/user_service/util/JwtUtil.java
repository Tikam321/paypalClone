package com.paypal.user_service.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
@Component
public class JwtUtil {
    private static final String SECRET = "secret123secret123secret123123secret123";

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    public String generateToken(Long userId, String email, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        claims.put("role", role);
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256) // ✅ using generated Key
                .compact();
    }

    public boolean isValidToken(String token) {
        try {
            extractUsername(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey()) // ✅ same key
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();

    }

    public String extractRoles(String token) {
        return (String) Jwts.parserBuilder()
                .setSigningKey(getSigningKey()) // ✅ same key
                .build()
                .parseClaimsJws(token)
                .getBody()
                .get("role");

    }

    public String extractUserId(String token) {
        return  Jwts.parserBuilder()
                .setSigningKey(getSigningKey()) // ✅ same key
                .build()
                .parseClaimsJws(token)
                .getBody()
                .get("userId").toString();

    }
}
