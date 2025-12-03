package com.server.cab.jwt;

import com.server.cab.model.Usermodel;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.*;
import java.util.stream.Collectors;


import java.util.Date;

@Component
public class JwtUtils {

    private final String SECRET = "yoursecretkeyyoursecretkeyyoursecretkeyyoursecretkeyyoursecretkeyyoursecretkeyyoursecretkeyyoursecretkeyyoursecretkeyyoursecretkey";   // keep in env
    private final long EXPIRATION = 1000 * 60 * 60 * 1; // 1 hours

    // --------------- CREATE TOKEN -----------------
    public String generateToken(Usermodel user) {

        return Jwts.builder()
                .claim("uid", user.getId())
                .subject(user.getFullName())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(key())
                .compact();
    }

    // --------------- VALIDATE TOKEN -----------------
    public boolean validate(String token) {
        try {
            extractAllClaims(token);  // if parsing fails → invalid
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // --------------- CLAIM EXTRACTION -------------
    public Long getUserId(String token) {
        return extractAllClaims(token).get("uid", Long.class);
    }

    public  String extractUsername(String token){
        return extractAllClaims(token).getSubject();
    }


    // internal
    private Claims extractAllClaims(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey((SecretKey) key())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims;
    }

    public boolean validateToken(String token, Usermodel userDetails) {
        String username = extractUsername(token);
        return (username.equals(userDetails.getFullName()) && !isTokenExpired(token));
    }
    private boolean isTokenExpired(String token) {
        Date expiration = extractAllClaims(token).getExpiration();
        return expiration.before(new Date());
    }

    private Key key() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRET));
    }
}
