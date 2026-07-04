package com.comunidad.gateway.dto.institucional;

public record PaginaLegalResponseDTO(
        String slug,
        String titulo,
        String resumen_corto,
        String contenido,
        String version,
        String fecha_vigencia,
        String fecha_actualizacion
) {
}