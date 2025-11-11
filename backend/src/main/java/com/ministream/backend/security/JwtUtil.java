package com.ministream.backend.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

@Component // Isko bhi component bana rahe hain taaki isse kahin bhi inject kar sakein
public class JwtUtil {

    // 1. JWT Secret Key (Yeh bahut secret hona chahiye)
    // Abhi ke liye hum isse hardcode kar rahe hain. Baad mein application.properties mein daalenge.
    // Yeh 32 characters se lamba hona chahiye
    private final String JWT_SECRET = "MySuperSecretKeyForMiniStreamProject12345";

    // 2. Token Expiration Time (e.g., 24 ghante)
    private final long JWT_EXPIRATION_MS = 24 * 60 * 60 * 1000; // 24 hours

    // SecretKey object generate karna
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(JWT_SECRET.getBytes());
    }

    // --- Token se details nikaalne waale functions ---

    // Token se username (hamare case mein email) nikaalna
    public String getUsernameFromToken(String token) {
        return getClaimFromToken(token, Claims::getSubject);
    }

    // Token se expiration date nikaalna
    public Date getExpirationDateFromToken(String token) {
        return getClaimFromToken(token, Claims::getExpiration);
    }

    // Generic function (upar waale use karte hain)
    public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }

    // Token se saari jaankaari (Claims) nikaalna
    private Claims getAllClaimsFromToken(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // --- Token validation waale functions ---

    // Check karna ki token expire toh nahi ho gaya
    private Boolean isTokenExpired(String token) {
        final Date expiration = getExpirationDateFromToken(token);
        return expiration.before(new Date());
    }

    // Token ko validate karna (username match karo aur expiration check karo)
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = getUsernameFromToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // --- Token generate karne waala function ---

    // UserDetails (email) ke basis par naya token banana
    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .subject(userDetails.getUsername()) // Token mein 'subject' ko user ka email set karo
                .issuedAt(new Date(System.currentTimeMillis())) // Kab bana
                .expiration(new Date(System.currentTimeMillis() + JWT_EXPIRATION_MS)) // Kab expire hoga
                .signWith(getSigningKey()) // Secret key se sign karo
                .compact();
    }
}