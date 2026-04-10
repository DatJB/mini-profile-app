package com.example.mini_profile_app.controller;

import com.example.mini_profile_app.dto.response.ErrorResponse;
import com.example.mini_profile_app.dto.response.ThemeResponse;
import com.example.mini_profile_app.service.ThemeService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ThemeController {

    private final ThemeService themeService;

    @GetMapping("/set-theme/{theme}")
    public ResponseEntity<?> setTheme(@PathVariable String theme,
                                      HttpServletResponse response) {
        if (!themeService.isValidTheme(theme)) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Invalid theme. Accepted values: light, dark"));
        }

        themeService.setThemeCookie(theme, response);

        return ResponseEntity.ok(new ThemeResponse("Theme set successfully", theme));
    }
}