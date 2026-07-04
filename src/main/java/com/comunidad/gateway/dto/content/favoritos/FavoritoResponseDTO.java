package com.comunidad.gateway.dto.content.favoritos;

public record FavoritoResponseDTO(
        Long id,
        String tipo,
        Long noticia,
        Long evento,
        String noticia_titulo,
        String evento_titulo,
        String fecha_agregado
) {
}