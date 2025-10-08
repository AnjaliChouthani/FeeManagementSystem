package com.example.feemanagementsystem.jwt;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    Logger logger= LoggerFactory.getLogger(JwtUtil.class);
    @Value("${jwt.secretkey}")
    private String secretKey;

    @Value("${jwt.expiry-ms}")
    private Long expiry_date;


    //generate token

    public String generateToken(String username,String role){
        String token= Jwts.builder().
                setSubject(username).
                claim("role",role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+expiry_date)).
                signWith(signingKey(secretKey),SignatureAlgorithm.HS256)
                .compact();
        logger.info("Generated token {}",token);
      return token;
    }



    public Key signingKey(String secretKey){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public boolean validateToken(String token,String username,String role){
        String usernameFromToken=extractUsernameFromToken(token);
        String roleFromToken=extractRoleFromToken(token);

        Date expiryDate=Jwts.parserBuilder().setSigningKey(signingKey(secretKey)).build().parseClaimsJws(token).getBody().getExpiration();
        return usernameFromToken.equals(username) && roleFromToken.equals(role) && expiryDate.after(new Date());

    }

    public String extractUsernameFromToken(String token){
      return Jwts.parserBuilder().setSigningKey(signingKey(secretKey)).build().parseClaimsJws(token).getBody().getSubject();
    }
    public String extractRoleFromToken(String token){

        return Jwts.parserBuilder().setSigningKey(signingKey(secretKey)).build().parseClaimsJws(token).getBody().get("role",String.class);
    }

}
