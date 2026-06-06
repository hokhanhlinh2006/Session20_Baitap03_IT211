package com.example.baitap03_ss20.config;

import com.example.baitap03_ss20.entity.AppUser;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    private SecretKey getKey() {

        return Keys.hmacShaKeyFor(
                secret.getBytes(
                        StandardCharsets.UTF_8
                )
        );
    }

    public String generateAccessToken(
            AppUser user
    ) {

        return Jwts.builder()

                .setSubject(
                        user.getUsername()
                )

                .setIssuedAt(
                        new Date()
                )

                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 10 * 60 * 1000
                        )
                )

                .signWith(
                        getKey(),
                        SignatureAlgorithm.HS256
                )

                .compact();
    }

    public String generateRefreshToken(
            AppUser user
    ) {

        return Jwts.builder()

                .setSubject(
                        user.getUsername()
                )

                .setIssuedAt(
                        new Date()
                )

                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 3L * 24 * 60 * 60 * 1000
                        )
                )

                .signWith(
                        getKey(),
                        SignatureAlgorithm.HS256
                )

                .compact();
    }

    public String extractUsername(
            String token
    ) {

        return Jwts.parserBuilder()

                .setSigningKey(
                        getKey()
                )

                .build()

                .parseClaimsJws(token)

                .getBody()

                .getSubject();
    }

    public boolean isTokenValid(
            String token
    ) {

        try {

            Jwts.parserBuilder()

                    .setSigningKey(
                            getKey()
                    )

                    .build()

                    .parseClaimsJws(token);

            return true;

        } catch (Exception ex) {

            return false;
        }
    }
}