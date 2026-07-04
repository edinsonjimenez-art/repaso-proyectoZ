package com.comunidad.gateway.dto.content;

public record ReaccionRequestDTO(
        Long noticia,
        Long evento,
        Long comentario,
        String tipo
) {
}