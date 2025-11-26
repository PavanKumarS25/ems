package com.example.ems.security;


import com.example.ems.properties.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Component
public class JwtUtil {

    private final SecretKey key;
    private final long jwtExpirationMs;
    private final String jwtIssuer;

    public JwtUtil(JwtProperties jwtProperties) {
        this.jwtExpirationMs = jwtProperties.getExpirationMs();
        this.jwtIssuer = jwtProperties.getIssuer();
        byte[] keyBytes = Decoders.BASE64.decode(jwtProperties.getSecretKey());
        this.key = Keys.hmacShaKeyFor(keyBytes);
    }

    // --- TOKEN CREATION (Logic remains the same) ---
    public String generateToken(String subject, Map<String, Object> claims) {
        long nowMillis = System.currentTimeMillis();
        return Jwts.builder().setClaims(claims).setSubject(subject).setIssuer(jwtIssuer).setIssuedAt(new Date(nowMillis)).setExpiration(new Date(nowMillis + jwtExpirationMs)).signWith(key).compact();
    }

    // --- TOKEN VALIDATION & EXTRACTION (Logic remains the same) ---
    public Claims extractAllClaims(String token){
        try {
            return Jwts.parserBuilder().setSigningKey(key).requireIssuer(jwtIssuer).build().parseClaimsJwt(token).getBody();
        } catch (Exception e){
            System.err.println("JWT Validation failed: " + e.getMessage());
            throw new RuntimeException("Invalid jwt token",e);
        }
    }

    public String extractUserName(String token){
        try {
            return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getSubject();
        } catch (Exception e){
            System.err.println("JWT Validation failed: " + e.getMessage());
            throw new RuntimeException("Invalid jwt token",e);
        }
    }

    public String generateToken(String username) {
        long nowMillis = System.currentTimeMillis();
        return Jwts.builder().setSubject(username).setIssuedAt(new Date(nowMillis)).setExpiration(new Date(nowMillis + jwtExpirationMs)).signWith(key).compact();
    }
}
