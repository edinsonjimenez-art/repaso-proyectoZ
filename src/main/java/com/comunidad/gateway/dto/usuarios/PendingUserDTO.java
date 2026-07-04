package com.comunidad.gateway.dto.usuarios;

import java.util.Map;

public record PendingUserDTO(
        Long usuario_id,
        String email,
        String dni,
        String nombre_completo,
        String tipo_usuario,
        String fecha_registro,
        String oauth_provider,
        Map<String, Object> datos_registro,
        String ip_registro
) {
}