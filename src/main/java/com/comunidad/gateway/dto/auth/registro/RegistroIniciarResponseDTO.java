package com.comunidad.gateway.dto.auth.registro;

public record RegistroIniciarResponseDTO(
        Long usuario_id,
        String canal,
        String mensaje,
        String dev_otp_code,
        Integer cooldown_reenvio,
        Boolean resend
) {
}