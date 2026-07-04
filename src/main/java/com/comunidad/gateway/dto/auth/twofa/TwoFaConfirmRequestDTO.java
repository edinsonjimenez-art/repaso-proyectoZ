package com.comunidad.gateway.dto.auth.twofa;

import jakarta.validation.constraints.NotBlank;

public record TwoFaConfirmRequestDTO(
        @NotBlank String secret,
        @NotBlank String codigo
) {
}