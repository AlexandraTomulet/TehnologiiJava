package com.project.VROS.dto;

public record AuthResponse(
        String token,
        String tokenType
) {
}
