package com.comunidad.gateway.dto.content.relacionados;

public record NoticiaRelacionadaDTO(
        Long id,
        String titulo,
        String resumen,
        String imagen_url,
        String fecha_publicacion,
        String estado,
        Long vistas,
        Object reacciones,
        Long categoria,
        String categoria_nombre
) {
}