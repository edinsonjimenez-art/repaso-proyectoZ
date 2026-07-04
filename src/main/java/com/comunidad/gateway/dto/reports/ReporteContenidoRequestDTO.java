package com.comunidad.gateway.dto.reports;

import jakarta.validation.constraints.NotBlank;

public record ReporteContenidoRequestDTO(
        Long noticia,
        Long evento,
        Long comentario,
        @NotBlank String tipo,
        String descripcion
) {
}