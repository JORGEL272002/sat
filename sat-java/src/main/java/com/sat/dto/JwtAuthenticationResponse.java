package com.sat.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO para respuesta de autenticación JWT
 */
@Data
@AllArgsConstructor
public class JwtAuthenticationResponse {
    private String accessToken;
    private String tokenType = "Bearer";
    private Long expiresIn;

    public JwtAuthenticationResponse(String accessToken, Long expiresIn) {
        this.accessToken = accessToken;
        this.expiresIn = expiresIn;
    }
}
