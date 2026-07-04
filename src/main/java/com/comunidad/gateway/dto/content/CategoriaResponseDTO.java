package com.comunidad.gateway.dto.content;

public record CategoriaResponseDTO(
        Long id,
        String nombre,
        String descripcion,
        String fecha_creacion,
        Integer total_noticias
) {
}