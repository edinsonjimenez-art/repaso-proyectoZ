package com.comunidad.gateway.dto.content;

import java.util.List;
import java.util.Map;

public record NoticiaResponseDTO(
        Long id,
        String titulo,
        String contenido,
        String resumen,
        String imagen_url,
        String fecha_publicacion,
        String estado,
        Long vistas,
        Long categoria,
        String categoria_nombre,
        List<MultimediaResponseDTO> multimedia,
        List<ComentarioResponseDTO> comentarios,
        List<ReaccionResponseDTO> reacciones,
        Map<String, Integer> total_reacciones
) {
}