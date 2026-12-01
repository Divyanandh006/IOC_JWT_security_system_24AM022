package com.example.securityproject.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class jwtService {

    public String getToken(String username) {
        Map<String,Object> claims=new HashMap<>();

        return Jwts.builder().claims().add(claims).subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+60*60*1000))
                .and().signWith(getKey()).compact();
    }

    @Value("${jwt.secret}")
    private String key;

    private SecretKey getKey() {
        byte[] encodedKey = Decoders.BASE64.decode(key);
        return Keys.hmacShaKeyFor(encodedKey);
    }

    public String extractname(String token) {
        return extractclaims(token).getSubject();
    }
    public Claims extractclaims(String token){
        return Jwts
                .parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean validate(String token,UserDetails userdetail) {
        String username=extractname(token);
        return username.equals(userdetail.getUsername()) && !istokenexpired(token);

    }

    private boolean istokenexpired(String token) {
        return extractclaims(token).getExpiration().before(new Date());
    }
}