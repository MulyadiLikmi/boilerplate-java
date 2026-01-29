package com.pt79.crud_auth.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Date;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@Component
public class JwtTokenProvider {

    private final String secretKey = "a4f809ea231b59c72f1470dc3288e7099e4a1e4b9c2d32e037b5790b5bc1d0f3";
    private final long validityInMilliseconds = 3600000;

    public String generateToken(String username) {
        Claims claims = Jwts.claims().setSubject(username);
        Date now = new Date();
        Date validity = new Date(now.getTime() + validityInMilliseconds);

        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(now)
                .setExpiration(validity)
                .signWith(SignatureAlgorithm.HS256, secretKey)
                .compact();
    }

    // public String resolveToken(HttpServletRequest request) {
    //     String bearerToken = request.getHeader("Authorization");
    //     if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
    //         return bearerToken.substring(7);
    //     }
    //     return null;
    // }

    public String resolveToken(HttpServletRequest request) {
        // Check the Authorization header first
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }

        // If not found, check the query parameter
        String tokenParam = request.getParameter("Authorization");
        if (tokenParam != null) {
            try {
                // Decode URL-encoded string (to handle cases like %20 for spaces)
                // String decodedToken = URLDecoder.decode(tokenParam, StandardCharsets.UTF_8.name());
                if (tokenParam.startsWith("Bearer%20")) {
                    return tokenParam.substring(9);
                }
            } catch (Exception e) {
                // Log error or handle exception if decoding fails
                System.err.println("Error decoding token: " + e.getMessage());
            }
        }

        return null;
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public Authentication getAuthentication(String token) {
        String username = Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token).getBody().getSubject();
        return new UsernamePasswordAuthenticationToken(username, "", null);
    }
}
