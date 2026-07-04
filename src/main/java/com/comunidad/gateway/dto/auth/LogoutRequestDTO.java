package com.comunidad.gateway.dto.auth;

import jakarta.validation.constraints.NotBlank;

public record LogoutRequestDTO(
        @NotBlank String refresh
) {
}