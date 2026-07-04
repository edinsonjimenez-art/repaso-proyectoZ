package com.comunidad.gateway.dto.comunidad;

public record ComiteMiembroDTO(
        Long id,
        String cargo,
        String nombre_completo,
        String dni
) {
}