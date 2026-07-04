package com.comunidad.gateway.dto.auth.twofa;

import jakarta.validation.constraints.NotBlank;

public record TwoFaDisableRequestDTO(
        @NotBlank String password
) {
}