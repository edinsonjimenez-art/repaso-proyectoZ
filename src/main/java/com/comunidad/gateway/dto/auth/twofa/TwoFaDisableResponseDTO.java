package com.comunidad.gateway.dto.auth.twofa;

public record TwoFaDisableResponseDTO(
        Boolean success,
        Boolean two_factor_enabled
) {
}