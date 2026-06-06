package com.example.baitap03_ss20.service;

import com.example.baitap03_ss20.config.JwtService;
import com.example.baitap03_ss20.dto.AuthResponse;
import com.example.baitap03_ss20.dto.LoginRequest;
import com.example.baitap03_ss20.dto.RefreshRequest;
import com.example.baitap03_ss20.entity.AppUser;
import com.example.baitap03_ss20.entity.UserToken;
import com.example.baitap03_ss20.repository.AppUserRepository;
import com.example.baitap03_ss20.repository.UserTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.
        UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager
            authenticationManager;

    private final AppUserRepository
            appUserRepository;

    private final UserTokenRepository
            tokenRepository;

    private final JwtService jwtService;

    public AuthResponse login(
            LoginRequest request
    ) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        AppUser user =
                appUserRepository
                        .findByUsername(
                                request.getUsername()
                        )
                        .orElseThrow();

        String accessToken =
                jwtService.generateAccessToken(
                        user
                );

        String refreshToken =
                jwtService.generateRefreshToken(
                        user
                );

        UserToken token =
                new UserToken();

        token.setRefreshToken(
                refreshToken
        );

        token.setIsExpired(false);

        token.setIsRevoked(false);

        token.setUser(user);

        tokenRepository.save(token);

        return new AuthResponse(
                accessToken,
                refreshToken
        );
    }

    public AuthResponse refresh(
            RefreshRequest request
    ) {

        UserToken token =
                tokenRepository
                        .findByRefreshToken(
                                request.getRefreshToken()
                        )
                        .orElseThrow();

        if (token.getIsRevoked()
                || token.getIsExpired()) {

            throw new RuntimeException(
                    "Refresh token invalid"
            );
        }

        String accessToken =
                jwtService.generateAccessToken(
                        token.getUser()
                );

        return new AuthResponse(
                accessToken,
                request.getRefreshToken()
        );
    }

    public void logout(
            String username
    ) {

        AppUser user =
                appUserRepository
                        .findByUsername(
                                username
                        )
                        .orElseThrow();

        tokenRepository.findAll()

                .stream()

                .filter(token ->
                        token.getUser()
                                .getId()
                                .equals(user.getId()))

                .forEach(token -> {

                    token.setIsRevoked(true);

                    tokenRepository.save(token);
                });
    }
}