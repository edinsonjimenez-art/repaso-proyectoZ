package com.comunidad.gateway.dto.auth.password;

import jakarta.validation.constraints.NotBlank;

public record CambiarPasswordV2RequestDTO(
        @NotBlank String password_actual,
        @NotBlank String password_nueva
) {
}