package com.example.mini_profile_app.controller;

import com.example.mini_profile_app.dto.response.HomeResponse;
import com.example.mini_profile_app.service.AuthService;
import com.example.mini_profile_app.service.ThemeService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class HomeController {

    private final AuthService authService;
    private final ThemeService themeService;

    @GetMapping("/")
    public ResponseEntity<HomeResponse> home(HttpSession session,
                                             HttpServletRequest request) {
        String theme = themeService.getThemeFromRequest(request);
        boolean loggedIn = authService.isLoggedIn(session);

        String message = loggedIn
                ? "Xin chào, " + authService.getUsername(session)
                : "Bạn chưa đăng nhập";

        HomeResponse response = HomeResponse.builder()
                .title("Mini Profile App")
                .loggedIn(loggedIn)
                .message(message)
                .theme(theme)
                .build();

        return ResponseEntity.ok(response);
    }
}
