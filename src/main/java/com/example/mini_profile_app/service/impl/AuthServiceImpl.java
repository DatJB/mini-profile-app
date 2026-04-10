package com.example.mini_profile_app.service.impl;

import com.example.mini_profile_app.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class AuthServiceImpl implements AuthService
{
    private static final String KEY_USERNAME    = "username";
    private static final String KEY_LOGIN_TIME  = "loginTime";
    private static final String KEY_VISIT_COUNT = "profileVisitCount";

    @Override
    public String login(String username, HttpSession session) {
        String loginTime = LocalDateTime.now()
                .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        session.setAttribute(KEY_USERNAME, username);
        session.setAttribute(KEY_LOGIN_TIME, loginTime);
        session.setAttribute(KEY_VISIT_COUNT, 0);
        return loginTime;
    }

    @Override
    public boolean isLoggedIn(HttpSession session) {
        return session.getAttribute(KEY_USERNAME) != null;
    }

    @Override
    public String getUsername(HttpSession session) {
        return (String) session.getAttribute(KEY_USERNAME);
    }

    @Override
    public String getLoginTime(HttpSession session) {
        return (String) session.getAttribute(KEY_LOGIN_TIME);
    }

    @Override
    public int incrementAndGetVisitCount(HttpSession session) {
        int count = (int) session.getAttribute(KEY_VISIT_COUNT) + 1;
        session.setAttribute(KEY_VISIT_COUNT, count);
        return count;
    }

    @Override
    public void logout(HttpSession session) {
        session.invalidate();
    }
}