package com.hr.auth.security.jwt;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

  private final String SECRET = "my-secret-key-my-secret-key-my-secret-key"; // min 32 chars

  private SecretKey getKey() {
    return Keys.hmacShaKeyFor(SECRET.getBytes());
  }

  public String generateToken(UserDetails user) {
    return Jwts.builder()
            .setSubject(user.getUsername())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 86400000))
            .signWith(getKey(), SignatureAlgorithm.HS256)
            .compact();
  }

  public String extractUsername(String token) {
    return getClaims(token).getSubject();
  }

  private Claims getClaims(String token) {
    return Jwts.parserBuilder()
            .setSigningKey(getKey())
            .build()
            .parseClaimsJws(token)
            .getBody();
  }

  public boolean isValid(String token, UserDetails user) {
    return extractUsername(token).equals(user.getUsername());
  }
}
