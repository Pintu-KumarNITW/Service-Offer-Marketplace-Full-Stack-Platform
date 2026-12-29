package app.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

  private final SecretKey key;

  public JwtService(@Value("${jwt.secret}") String s) {
    key = Keys.hmacShaKeyFor(s.getBytes());
  }

  public String create(String user, String role) {
    return Jwts.builder()
      .subject(user)
      .claim("role", role)
      .expiration(new Date(System.currentTimeMillis() + 3600_000))
      .signWith(key)
      .compact();
  }

  public Claims read(String t) {
    return Jwts.parser().verifyWith(key).build().parseSignedClaims(t).getPayload();
  }
}
