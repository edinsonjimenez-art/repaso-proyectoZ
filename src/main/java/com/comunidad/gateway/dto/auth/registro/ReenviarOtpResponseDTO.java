package com.comunidad.gateway.dto.auth.registro;

public record ReenviarOtpResponseDTO(
        Boolean success,
        String canal,
        String dev_otp_code,
        Integer cooldown_reenvio
) {
}