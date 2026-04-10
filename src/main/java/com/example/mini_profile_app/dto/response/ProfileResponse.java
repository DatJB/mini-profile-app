package com.example.mini_profile_app.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProfileResponse {
    private String username;
    private String loginTime;
    private int profileVisitCount;
}