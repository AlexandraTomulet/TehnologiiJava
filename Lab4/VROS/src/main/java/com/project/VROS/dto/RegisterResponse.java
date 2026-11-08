package com.project.VROS.dto;

import com.project.VROS.entity.Role;

public record RegisterResponse(
        Long userId,
        String email,
        Role role,
        String message
) {
}
