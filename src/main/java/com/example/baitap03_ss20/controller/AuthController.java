package com.example.baitap03_ss20.controller;

import com.example.baitap03_ss20.dto.*;
import com.example.baitap03_ss20.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.
        Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request
    ) {

        return authService.login(request);
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(
            @RequestBody RefreshRequest request
    ) {

        return authService.refresh(request);
    }

    @PostMapping("/logout")
    public String logout(
            Authentication authentication
    ) {

        authService.logout(
                authentication.getName()
        );

        return "Logout success";
    }
}