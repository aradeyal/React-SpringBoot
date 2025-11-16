package com.example.reactspringboot.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * DTO representing a login request with username and password.
 */
@Data
public class LoginRequest {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
}