package com.comunidad.gateway.dto.auth.registro;

import jakarta.validation.constraints.NotNull;

public record ReenviarOtpRequestDTO(
        @NotNull Long usuario_id
) {
}