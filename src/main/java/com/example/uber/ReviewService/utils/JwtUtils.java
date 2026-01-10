package com.example.uber.ReviewService.utils;

import com.example.uber.ReviewService.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtils {

    @Value("${jwt.secretKey}")
    private String secretKey;

    private Key getSecretKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String createToken(User user) {
        return Jwts.builder()
                .setSubject(user.getUsername())
                .setAudience("ReviewService Users")
                .claim("Role", "User")
                .claim("id",user.getId())
                .setIssuer("ReviewService")
                .setIssuer("ReviewService")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
                .signWith(getSecretKey())
                .compact();
    }

    // public String getUsernameFromToken(String token) {
    //     return Jwts.parserBuilder()
    //             .setSigningKey(getSecretKey())
    //             .build()
    //             .parseClaimsJws(token)
    //             .getBody()
    //             .getSubject();
    // }

    // public Boolean validateToken(String token) {
    //     try {
    //         Jwts.parserBuilder()
    //                 .setSigningKey(getSecretKey())
    //                 .build()
    //                 .parseClaimsJws(token);
    //         return true;
    //     } catch (Exception e) {
    //         return false;
    //     }
    // }
}
