package com.example.mini_profile_app.service.impl;

import com.example.mini_profile_app.service.ThemeService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class ThemeServiceImpl implements ThemeService
{
    private static final String COOKIE_NAME  = "theme";
    private static final int    MAX_AGE      = 600;
    private static final String DEFAULT_THEME = "light";
    private static final Set<String> VALID_THEMES = Set.of("light", "dark");

    @Override
    public boolean isValidTheme(String theme) {
        return VALID_THEMES.contains(theme);
    }

    @Override
    public void setThemeCookie(String theme, HttpServletResponse response) {
        Cookie cookie = new Cookie(COOKIE_NAME, theme);
        cookie.setMaxAge(MAX_AGE);
        cookie.setPath("/");
        cookie.setHttpOnly(false);
        response.addCookie(cookie);
    }

    @Override
    public String getThemeFromRequest(HttpServletRequest request) {
        if (request.getCookies() == null) return DEFAULT_THEME;

        for (Cookie cookie : request.getCookies()) {
            if (COOKIE_NAME.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }
        return DEFAULT_THEME;
    }
}
