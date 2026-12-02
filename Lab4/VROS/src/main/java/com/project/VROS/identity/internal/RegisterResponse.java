package com.project.VROS.identity.internal;

import com.project.VROS.identity.Role;

public record RegisterResponse(
        Long userId,
        String email,
        Role role,
        String message
) {
}
