package com.project.VROS.identity.internal;

public record AuthResponse(
        String token,
        String tokenType
) {
}
