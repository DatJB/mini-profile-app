package com.example.mini_profile_app.controller;

import com.example.mini_profile_app.dto.request.LoginRequest;
import com.example.mini_profile_app.dto.response.ErrorResponse;
import com.example.mini_profile_app.dto.response.LoginResponse;
import com.example.mini_profile_app.service.AuthService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class AuthController
{
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request,
                                   HttpSession session) {
        if (request.getUsername() == null || request.getUsername().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Username is required"));
        }

        String loginTime = authService.login(request.getUsername(), session);

        return ResponseEntity.ok(LoginResponse.builder()
                .message("Login successful")
                .username(request.getUsername())
                .loginTime(loginTime)
                .build());
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        if (!authService.isLoggedIn(session)) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("You are not logged in"));
        }

        authService.logout(session);
        return ResponseEntity.ok(Map.of("message", "Logged out successfully"));
    }
}