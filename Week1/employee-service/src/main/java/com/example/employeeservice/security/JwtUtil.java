
package com.example.employeeservice.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Utility to validate JWT tokens using shared secret.
 */
@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String secret;

    public Claims validateAndGetClaims(String token) {
        return Jwts.parser().setSigningKey(secret.getBytes()).parseClaimsJws(token).getBody();
    }
}
