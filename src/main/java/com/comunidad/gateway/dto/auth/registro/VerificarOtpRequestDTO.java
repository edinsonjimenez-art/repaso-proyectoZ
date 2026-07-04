package com.comunidad.gateway.dto.auth.registro;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VerificarOtpRequestDTO(
        @NotNull Long usuario_id,
        @NotBlank String codigo
) {
}