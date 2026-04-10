package com.example.mini_profile_app.controller;

import com.example.mini_profile_app.dto.response.ErrorResponse;
import com.example.mini_profile_app.dto.response.ProfileResponse;
import com.example.mini_profile_app.service.AuthService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ProfileController {

    private final AuthService authService;

    @GetMapping("/profile")
    public ResponseEntity<?> profile(HttpSession session) {
        if (!authService.isLoggedIn(session)) {
            return ResponseEntity.status(401)
                    .body(new ErrorResponse("Unauthorized"));
        }

        int visitCount = authService.incrementAndGetVisitCount(session);

        return ResponseEntity.ok(ProfileResponse.builder()
                .username(authService.getUsername(session))
                .loginTime(authService.getLoginTime(session))
                .profileVisitCount(visitCount)
                .build());
    }
}