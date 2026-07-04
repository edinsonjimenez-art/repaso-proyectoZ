package com.comunidad.gateway.dto.auth;

import com.comunidad.gateway.dto.usuarios.UsuarioV2DTO;

public record LoginResponseDTO(
        String access,
        String refresh,
        UsuarioV2DTO usuario,
        Boolean requiere_otp,
        Boolean requires_2fa,
        String token_temp,
        Long usuario_id
) {
}