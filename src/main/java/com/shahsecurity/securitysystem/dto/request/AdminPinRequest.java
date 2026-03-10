package com.shahsecurity.securitysystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class AdminPinRequest {
    @NotBlank(message = "adminPin is required")
    @Pattern(regexp = "\\d{4}", message = "adminPin must be exactly 4 digits")
    public String adminPin;
}