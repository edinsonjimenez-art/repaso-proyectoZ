package com.comunidad.gateway.dto.content;

public record ComentarioRequestDTO(
        Long noticia,
        Long evento,
        String contenido,
        Long respuesta_a
) {
}