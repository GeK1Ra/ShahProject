package com.shahsecurity.securitysystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class LoginRequest {
    @NotBlank(message = "username is required")
    public String username;

    @NotBlank(message = "pin is required")
    @Pattern(regexp = "\\d{4}", message = "pin must be exactly 4 digits")
    public String pin;
}