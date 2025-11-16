package com.example.reactspringboot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO representing the response returned after successful authentication or token refresh.
 */
@Data
@AllArgsConstructor
public class TokenResponse {
    private String accessToken;
    private String refreshToken;
}