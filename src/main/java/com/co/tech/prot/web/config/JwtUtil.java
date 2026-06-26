package com.co.tech.prot.web.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {
    private static final long TOKEN_VALIDITY = 10L * 60 * 60;

    @Value("${secret}")
    private String secretKey;

    /**
     * Generates a token on successful authentication by the user
     * using username, issue date of token and the expiration date of the token
     */
    public String create(String username) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", username);
        claims.put("role", "USER");

        Instant now = Instant.now();
        Instant expiration = now.plusSeconds(TOKEN_VALIDITY);

        return Jwts
                .builder()
                .claims(claims)
                .subject(username)
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiration)).signWith(getKey())
                .compact();
    }

    /**
     * Validates the token
     * Checks if user is authenticated, and using the token is the one that was generated and sent to the user.
     * Token is parsed for the claims such as username, roles, authorities, validity period, etc.
     */
    public boolean isValid(String token) {
        try {
            Claims claims = getClaimsFromToken(token);
            return claims.getExpiration().toInstant().isAfter(Instant.now());
        } catch (JwtException | IllegalArgumentException exception) {
            return false;
        }
    }

    /**
     * Get the username by checking the subject of JWT Token
     */
    public String getUsernameFromToken(String token) {
        return getClaimsFromToken(token).getSubject();
    }

    /**
     * Get all claims from JWT Token
     */
    public Claims getClaimsFromToken(String token) {
        return Jwts
                .parser()
                .verifyWith((SecretKey) getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * Create a signing key based on secret
     */
    private Key getKey() {
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
