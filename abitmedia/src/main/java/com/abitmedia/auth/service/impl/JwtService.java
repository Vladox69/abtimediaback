package com.abitmedia.auth.service.impl;

import com.abitmedia.user.model.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {

    private final String secretKey="17e1255a9a0b180a48a61a931348dcf20fb13932dbe6d2d673bd0d4b7feed400";
    private final long jwtExpiration=86400000;
    private final long refreshExpiration=604800000;

    public String extractUserId(final String token){
        final Claims jwtToken = Jwts
                .parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return jwtToken.getId();
    }

    public String extractUserEmail(final String token){
        final Claims jwtToken = Jwts
                .parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return jwtToken.getSubject();
    }

    public String generateToken(final User user){
        return buildToken(user,jwtExpiration);
    }

    public String generateRefreshToken(final User user){
        return buildToken(user,jwtExpiration);
    }

    private String buildToken(final User user,final  long expiration){
        return Jwts.builder()
                .id(user.getId().toString())
                .claims(Map.of("name",user.getName()))
                .subject(user.getEmail())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+expiration))
                .signWith(getSignInKey())
                .compact();
    }

    private SecretKey getSignInKey(){
        byte[] keyByte = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyByte);
    }

    public static String getCurrentUserLogin() {
        Authentication context = SecurityContextHolder.getContext().getAuthentication();
        return context != null && context.isAuthenticated() && !"anonymousUser".equals(context.getPrincipal()) ? context.getName() : null;
    }

}
