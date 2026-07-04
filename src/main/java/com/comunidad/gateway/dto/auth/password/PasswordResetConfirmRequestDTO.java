package com.comunidad.gateway.dto.auth.password;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record PasswordResetConfirmRequestDTO(
        @NotBlank @Email String email,
        @NotBlank String codigo,
        @NotBlank String nueva_password
) {
}