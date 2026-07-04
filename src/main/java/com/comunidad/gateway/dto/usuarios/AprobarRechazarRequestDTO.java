package com.comunidad.gateway.dto.usuarios;

public record AprobarRechazarRequestDTO(
        String motivo,
        String notas_admin
) {
}