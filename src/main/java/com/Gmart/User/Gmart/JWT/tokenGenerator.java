package com.Gmart.User.Gmart.JWT;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class tokenGenerator {
    final String Secret="ghsecretkeythisismyhighsecretkey";
    final Key key= Keys.hmacShaKeyFor(Secret.getBytes());
    final long expirydate=840000000;
    public String generateToken(String username)
    {
       return Jwts.builder().setSubject(username).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis()+expirydate)).signWith(key).compact();

    }
    public String getusername(String token)
    {
       return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getSubject();
    }
    public boolean ValidateToken(String token)
    {
        try{
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
