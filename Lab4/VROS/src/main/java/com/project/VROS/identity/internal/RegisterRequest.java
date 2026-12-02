package com.project.VROS.identity.internal;

import com.project.VROS.identity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank
        @Size(max = 150)
        String name,

        @NotBlank
        @Email
        String email,

        @NotBlank
        @Size(min = 8, max = 100)
        String password,

        @Size(max = 30)
        String phone,

        String address,

        String coordinates,

        @NotNull
        Role role

) {
}
