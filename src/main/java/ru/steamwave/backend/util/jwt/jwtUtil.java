package ru.steamwave.backend.util.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import ru.steamwave.backend.model.User;

import java.security.Key;
import java.util.Date;
// ЭТО сложнее всего было писать тк первый раз так работаю с ним до этого только фреймворком
@Component
public class jwtUtil {

    private final String secret = "SuperSecretPasswordThisShouldBeEnough";
    Key key = Keys.hmacShaKeyFor(secret.getBytes());
    private final long AccesExperation = 1000 * 60 * 60 * 24;
    private final long RefreshExperation = 1000 * 60 * 60 * 24 * 180;

    public String  generateAccessToken(User user){
       return Jwts.builder()
               .setSubject(user.getUsername())
               .claim("role", user.getRole())
               .setIssuedAt(new Date())
               .setExpiration(new Date(System.currentTimeMillis() + AccesExperation))
               .signWith(SignatureAlgorithm.HS256, key)
               .compact();

    }
    public String generateRefreshToken(User user){
        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("role", user.getRole())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + RefreshExperation))
                .signWith(SignatureAlgorithm.HS256, key)
                .compact();
    }
    public boolean validateToken(String token){
       try {
           Jwts.parser()
                   .setSigningKey(key)
                   .parseClaimsJws(token);
           return true;

       } catch (JwtException | IllegalArgumentException e) {
           return false;
       }
    }
    public String extractUsername(String token){
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
    public String extractRole(String token){
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .get("role", String.class);
    }
}
