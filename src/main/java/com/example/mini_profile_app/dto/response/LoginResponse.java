package com.example.mini_profile_app.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {
    private String message;
    private String username;
    private String loginTime;
}