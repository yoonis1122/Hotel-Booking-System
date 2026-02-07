package com.phegondev.Hotelphegon.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;


import jakarta.validation.constraints.NotBlank;

@Data
public class RegisterRequest {
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    @NotBlank(message = "Password is required")
    private String password;

    // Optional: allow sending a role from frontend, or hardcode "USER"
    private String role;
}

