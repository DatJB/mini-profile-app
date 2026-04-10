package com.example.mini_profile_app.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

@Service
public interface ThemeService
{
    boolean isValidTheme(String theme);
    void setThemeCookie(String theme, HttpServletResponse response);
    String getThemeFromRequest(HttpServletRequest request);
}
