package com.auth.auth.security;


import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtService {

    private String jwtSecret;

    @Value("${app.jwt.expiration-ms}")
    private long jwtExpirtaionMs;
    Key key;

    public JwtService(@Value("${app.jwt.secret}") String jwtSecret){
        this.jwtSecret=jwtSecret;

        this.key= Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));

    }

    public String generateToken(String username,Long id){
        Date now = new Date();
        Date exp = new Date(now.getTime()+jwtExpirtaionMs);


        return Jwts.builder().setSubject(username)
                .claim("uid",id)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key, SignatureAlgorithm.HS512).compact();
    }

    public String getUsernameFromToken(String token){
        return parseClaims(token).getSubject();
    }

    public int getUserIdFromToken(String token){
        Object uid = parseClaims(token).get("uid");
        if(uid instanceof Long){
            return ((Long) uid).intValue();
        }
        if(uid instanceof Integer){
            return (Integer) uid;
        }
        if(uid instanceof String){
            return Integer.parseInt((String) uid);
        }
        return 0;
    }

    public boolean validateToken(String token){
        try{
            parseClaims(token);
            return true;
        }
        catch(ExpiredJwtException e){

        }
        catch(JwtException e){

        }
        return false;
    }

    private Claims parseClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

}
