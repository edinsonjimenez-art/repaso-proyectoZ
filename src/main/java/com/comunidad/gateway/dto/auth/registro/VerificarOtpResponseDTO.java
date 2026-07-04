package com.comunidad.gateway.dto.auth.registro;

public record VerificarOtpResponseDTO(
        Boolean success,
        String estado,
        Long usuario_id
) {
}