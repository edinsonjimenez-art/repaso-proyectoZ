package com.comunidad.gateway.dto.auth.twofa;

import jakarta.validation.constraints.NotBlank;

public record Verify2FALoginRequestDTO(
        @NotBlank String token_temp,
        @NotBlank String codigo
) {
}