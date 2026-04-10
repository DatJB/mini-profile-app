package com.example.mini_profile_app.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HomeResponse {
    private String title;
    private boolean loggedIn;
    private String message;
    private String theme;
}
