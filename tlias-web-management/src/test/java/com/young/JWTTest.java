package com.young;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class JWTTest {
    private final String SECRET_STR = "my-secret-key-0219389192372739129382193";
    SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_STR.getBytes(StandardCharsets.UTF_8));

    /**
     * 生成令牌
     */
    @Test
    public void testGenerateToken()
        {
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", "young");
        claims.put("role", "admin");
        String jwt = Jwts.builder().signWith(SECRET_KEY)
                .claims(claims)
                .expiration(new java.util.Date(System.currentTimeMillis() + 60 * 60 * 1000))
                .compact();
        System.out.println(jwt);
        }

    @Test
    public void testVerifyToken()
        {
        Claims payload = Jwts.parser().verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims("eyJhbGciOiJIUzI1NiJ9.eyJyb2xlIjoiYWRtaW4iLCJ1c2VybmFtZSI6InlvdW5nIiwiZXhwIjoxNzg0Mzg1NDQ4fQ.YGBdoUa9DAdAxoWj0eT4zg22qnOUIDy17G6kEB2RMZE")
                .getPayload();
        System.out.println(payload);
        }
}
