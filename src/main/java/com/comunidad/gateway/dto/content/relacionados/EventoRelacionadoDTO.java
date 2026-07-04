package com.comunidad.gateway.dto.content.relacionados;

public record EventoRelacionadoDTO(
        Long id,
        String titulo,
        String descripcion,
        String fecha,
        String fecha_evento,
        String lugar,
        String ubicacion,
        String imagen_url,
        Long vistas,
        Long categoria,
        String categoria_nombre
) {
}