package com.comunidad.gateway.dto.content;

public record MultimediaResponseDTO(
        Long id,
        String tipo,
        String archivo_url,
        Long noticia,
        Long evento,
        String fecha_subida
) {
}