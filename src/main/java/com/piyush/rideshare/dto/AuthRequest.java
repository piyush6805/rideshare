package com.piyush.rideshare.dto;

import lombok.Data;

@Data
public class AuthRequest {
    // This class handles inputs for both login and register
    private String username;
    private String password;
    private String role; // e.g., "ROLE_USER" or "ROLE_DRIVER"
}