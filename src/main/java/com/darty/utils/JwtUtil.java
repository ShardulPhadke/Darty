package com.darty.utils;

import com.darty.model.dbModel.FraternityAdmin;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {

    private static final String SECRET_KEY = "my_secret_key"; // We can later store this in AWS secrets manager

    public String generateToken(FraternityAdmin fraternityAdmin) {
        byte[] keyBytes = java.util.Base64.getDecoder().decode(SECRET_KEY);
        Key key = Keys.hmacShaKeyFor(keyBytes);
        return Jwts.builder()
                .setSubject(fraternityAdmin.getFraternityName())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour expiration
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        Key key = Keys.hmacShaKeyFor(java.util.Base64.getDecoder().decode(SECRET_KEY));

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    /**
     * Creates an Authentication object for the given token and user details.
     *
     * @param token       The JWT token.
     * @param userDetails The user details extracted from the token.
     * @return An Authentication object representing the authenticated user.
     */
    public Authentication getAuthentication(String token, UserDetails userDetails) {
        return new UsernamePasswordAuthenticationToken(
                userDetails, // Principal (user)
                null, // Credentials (password not needed here)
                userDetails.getAuthorities() // Roles/authorities
        );
    }

    // Add methods to validate token, extract claims, etc.
}