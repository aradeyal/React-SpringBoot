package com.example.reactspringboot.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * DTO for requesting a new access token using a refresh token.
 */
@Data
public class TokenRefreshRequest {
    @NotBlank
    private String refreshToken;
}