package com.comunidad.gateway.dto.auth.registro;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegistroIniciarRequestDTO(
        @NotBlank @Email String email,
        @NotBlank String password,
        @NotBlank String dni,
        @NotBlank String nombres,
        @NotBlank String apellidos,
        String telefono,
        String turnstile_token
) {
}