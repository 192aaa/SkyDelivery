
package com.example.skydelivery.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

public class JwtUtil {

    public static String createJWT(SecretKey key, Long ttlMillis, Map<String, Object> claims) {
        JwtBuilder builder = Jwts.builder()
                .claims(claims)
                .id(createUUID())
                .issuedAt(new Date())
                .signWith(key);

        if (ttlMillis != null && ttlMillis > 0) {
            builder.expiration(new Date(System.currentTimeMillis() + ttlMillis));
        }

        return builder.compact();
    }

    public static Claims parseJWT(SecretKey key, String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private static String createUUID() {
        return java.util.UUID.randomUUID().toString().replace("-", "");
    }

    public static SecretKey getSecretKey(String secret) {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }
}
