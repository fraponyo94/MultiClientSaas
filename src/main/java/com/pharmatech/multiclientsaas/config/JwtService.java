package com.pharmatech.multiclientsaas.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import ke.co.coop.eventmanagement.utils.EventMiniProjection;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Service
@Slf4j
public class JwtService {

    String SECRET_KEY = "your-very-long-secret-key-that-is-at-least-32-bytes";
    String REFRESH_KEY = "your-very-long-secret-key-that-is-at-least-32-bytes-extra";


    public String extractUsername(String token, boolean isRefresh) {

        try {
            final Claims claims = isRefresh ? getRefreshClaims(token) : extractAllClaims(token);

            if (claims != null) {


                return claims.getSubject();
            }
        } catch (Exception e) {

        }

        return null;// extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> resolver) {
        final Claims claims = extractAllClaims(token);


        return resolver.apply(claims);
    }

    public <T> T extractRefreshClaim(String token, Function<Claims, T> resolver) {
        final Claims claims = getRefreshClaims(token);


        return resolver.apply(claims);
    }

    public String generateToken(List<String> privileges, Long expiration, String username,
                                List<EventMiniProjection> assignedEvents, Map<String, Object> user) throws JsonProcessingException {
        SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        return Jwts.builder()
                .setSubject(username)
//                .claim("authorities", authentication.getAuthorities())
                .addClaims(Map.of("authorities", privileges, "assignedEvents", mapper.writeValueAsString(assignedEvents), "user", user))
                .setIssuedAt(new Date())
                .setExpiration(new Date(expiration)) // 2 hours
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String generateRefreshToken(String username, Date expiration) {
        SecretKey key = Keys.hmacShaKeyFor(REFRESH_KEY.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .setSubject(username)
                .setExpiration(expiration) // # HOURS
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token, false);

        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    public String validateRefreshToken(String token) {
        final String username = extractUsername(token, true);
        if (StringUtils.hasText(username) && !isRefreshTokenValid(token))
            return username;

        return null;


    }


    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    private boolean isRefreshTokenValid(String refreshToken) {
        return extractRefreshClaim(refreshToken, Claims::getExpiration).before(new Date());

    }

    public Claims getRefreshClaims(String token) {
        SecretKey key = Keys.hmacShaKeyFor(REFRESH_KEY.getBytes(StandardCharsets.UTF_8));


        Claims claims = null;

        try {
            claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (ExpiredJwtException | UnsupportedJwtException | MalformedJwtException |
                 IllegalArgumentException xe) {


        }

        return claims;
    }

    private Claims extractAllClaims(String token) {
        String token2 = token.toUpperCase().contains("BEARER") ? token.substring(7).trim() : token;
        SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token2)
                    .getBody();
        } catch (ExpiredJwtException | UnsupportedJwtException | MalformedJwtException |
                 IllegalArgumentException xe) {


            return null;

        }


    }
}
