package com.comunidad.gateway.dto.reports;

public record ReporteContenidoResponseDTO(
        Long id,
        Long usuario,
        String usuario_email,
        Long noticia,
        Long evento,
        Long comentario,
        String tipo,
        String descripcion,
        String estado,
        String fecha
) {
}