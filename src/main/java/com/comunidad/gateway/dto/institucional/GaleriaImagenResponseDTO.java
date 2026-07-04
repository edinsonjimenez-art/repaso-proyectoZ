package com.comunidad.gateway.dto.institucional;

public record GaleriaImagenResponseDTO(
        Long id,
        String titulo,
        String descripcion,
        String imagen_url,
        String categoria,
        String categoria_display,
        String fecha,
        Integer orden,
        Long noticia,
        String noticia_titulo,
        Long evento,
        String evento_titulo
) {
}