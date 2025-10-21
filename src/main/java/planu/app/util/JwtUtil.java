package planu.app.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import planu.app.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.concurrent.TimeUnit;

@Component
public class JwtUtil {

    private final Key userJwtKey;
    private final RedisTemplate<String, String> redisTemplate;

    public JwtUtil(
            @Value("${jwt.user.secret}") String userJwtSecret,
            RedisTemplate<String, String> redisTemplate) {
        this.userJwtKey = Keys.hmacShaKeyFor(userJwtSecret.getBytes(StandardCharsets.UTF_8));

        this.redisTemplate = redisTemplate;
    }

    public String generateUserToken(User user) {
        // Access Token의 유효 기간을 10초로 설정
        Date expirationDate = Date.from(Instant.now().plus(1, ChronoUnit.HOURS));
        return Jwts.builder()
                .setSubject(user.getEmail())
                .claim("user_reference_id", user.getUserReferenceId())
                .setExpiration(expirationDate)
                .signWith(userJwtKey, SignatureAlgorithm.HS512)
                .compact();
    }


    public String generateUserRefreshToken(User user) {
        Date expirationDate = Date.from(Instant.now().plus(365, ChronoUnit.DAYS));
        String refreshToken = Jwts.builder()
                .setSubject(user.getEmail())
                .claim("user_reference_id", user.getUserReferenceId())
                .setExpiration(expirationDate)
                .signWith(userJwtKey, SignatureAlgorithm.HS512)
                .compact();

        redisTemplate.opsForValue().set(refreshToken, user.getEmail(), 365, TimeUnit.DAYS);
        return refreshToken;
    }

    public boolean validateUserToken(String token) {
        if (isTokenBlacklisted(token.replace("Bearer ", ""))) {
            return false;
        }

        try {
            Jwts.parser().setSigningKey(userJwtKey).parseClaimsJws(token.replace("Bearer ", ""));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean validateUserRefreshToken(String refreshToken) {
        String token = refreshToken.replace("Bearer ", "");

        if (isTokenBlacklisted(token)) {
            return false;
        }

        try {
            Jwts.parser().setSigningKey(userJwtKey).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getUserEmailFromToken(String token) {
        try {
            return Jwts.parser()
                    .setSigningKey(userJwtKey)
                    .parseClaimsJws(token.replace("Bearer ", ""))
                    .getBody()
                    .getSubject();
        } catch (Exception e) {
            throw new RuntimeException("유효하지 않은 사용자 토큰입니다.");
        }
    }

    public String getUserReferenceIdFromToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(userJwtKey)
                    .parseClaimsJws(token.replace("Bearer ", ""))
                    .getBody();
            return claims.get("user_reference_id", String.class);
        } catch (Exception e) {
            throw new RuntimeException("유효하지 않은 사용자 토큰입니다.");
        }
    }

    public void blacklistUserToken(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(userJwtKey)
                .parseClaimsJws(token.replace("Bearer ", ""))
                .getBody();

        Date expirationDate = claims.getExpiration();
        Date currentDate = new Date();

        long remainingValidity = expirationDate.getTime() - currentDate.getTime();

        if (remainingValidity > 0) {
            redisTemplate.opsForValue().set("blacklist:" + token, "blacklisted", remainingValidity, TimeUnit.MILLISECONDS);
        }
    }

    public void blacklistUserRefreshToken(String refreshToken) {
        Claims claims = Jwts.parser()
                .setSigningKey(userJwtKey)
                .parseClaimsJws(refreshToken.replace("Bearer ", ""))
                .getBody();

        Date expirationDate = claims.getExpiration();
        Date currentDate = new Date();

        long remainingValidity = expirationDate.getTime() - currentDate.getTime();

        if (remainingValidity > 0) {
            redisTemplate.opsForValue().set("blacklist:" + refreshToken.replace("Bearer ", ""), "blacklisted", remainingValidity, TimeUnit.MILLISECONDS);
        }
    }

    public boolean isTokenBlacklisted(String token) {
        return redisTemplate.hasKey("blacklist:" + token);
    }
}
