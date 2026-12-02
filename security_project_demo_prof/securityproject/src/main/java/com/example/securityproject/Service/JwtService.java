package com.example.securityproject.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


@Service
public class JwtService {

    public String getToken(String username){
        Map<String,Object> claims = new HashMap<>();

        return Jwts.builder().claims().add(claims).subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+ 60*60*30))
                .and().signWith(getKey()).compact();
    }

    private String key = "SIYQTANhxGUK3ZtUrgaray09Ruar20fcGT73sAITJNG";

    private SecretKey getKey(){
        byte[] encodeKey = Decoders.BASE64.decode(key);
        return Keys.hmacShaKeyFor(encodeKey);
    }

    public String extractname(String token) {
        return extractclaims(token).getSubject();
    }

    private Claims extractclaims(String token) {
        return Jwts
                .parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean validate(String token,UserDetails userDetails) {
        String username = extractname(token);
        return username.equals(userDetails.getUsername()) && !istokenexpired(token);
    }

    private boolean istokenexpired(String token) {
        return extractclaims(token).getExpiration().before(new Date());
    }
}
