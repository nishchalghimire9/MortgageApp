package com.mortgage.authservice.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;


@Component
public class JwtUtils_1 {
    // STEPS TO BE FOLLOWED
    // 1 GETTING JWT FROM HEADER
    // 2 GENERATING TOKEN FROM USERNAME
    // 3. GETTING USERNAME FORM THE JWT TOKEN
    // 4, GENERATING SIGNING KEY
    // 5. VALIDATING JWT TOKEN

    //  1 GETTING JWT FROM HEADER - ex: when we send token from the postman we get it from there

    private static final Logger logger = LoggerFactory.getLogger(JwtUtils_1.class);
    @Value("${jwt.jwtSecret}")
    private String jwtSecrets;

    public String getJwtFromHeader(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            logger.debug("Authorization Header: {}", bearerToken); // just to print and see the token in the console
            return bearerToken.substring(7); // this remove the bearer prefix
        }
        return null;
    }

    // 2 GENERATING TOKEN FROM USERNAME

    public String generateTokenFromUsername(UserDetails userDetails) {
        // Implementation for generating JWT token
        String userName = userDetails.getUsername();
        return Jwts.builder()
                .subject(userName)
                .issuedAt(new Date())
                .expiration(new Date(new Date().getTime() + 1000 * 60 * 60 * 10)) // 10 hours
                .signWith(key()) // this key will come form below another method
                .compact();
    }

    //    3. GETTING USERNAME FORM THE JWT TOKEN

    public String getUserNameFromJwtToken(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey) key())
                .build().parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    // 4, GENERATING SIGNING KEY
    public Key key() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecrets));
    }

    // 5. VALIDATING JWT TOKEN

    public boolean validateJwtToken(String authToken) {

        try {
            Jwts.parser()
                    .verifyWith((SecretKey) key())
                    .build()
                    .parseSignedClaims(authToken);
            return true;
        } catch (MalformedJwtException e) {
            logger.error("Invalid JWT token: {}", e.getMessage());
        } catch (ExpiredJwtException e) {
            logger.error("JWT token is expired: {}", e.getMessage());
        } catch (UnsupportedJwtException e) {
            logger.error("JWT token is unsupported: {}", e.getMessage());
        } catch (IllegalArgumentException e) {
            logger.error("JWT claims string is empty: {}", e.getMessage());
        }
        return false;
    }
}
