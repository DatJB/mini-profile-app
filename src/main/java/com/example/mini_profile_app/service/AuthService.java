package com.example.mini_profile_app.service;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {
    String login(String username, HttpSession session);
    boolean isLoggedIn(HttpSession session);
    String getUsername(HttpSession session);
    String getLoginTime(HttpSession session);
    int incrementAndGetVisitCount(HttpSession session);
    void logout(HttpSession session);
}