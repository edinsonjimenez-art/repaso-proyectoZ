package com.comunidad.gateway.dto.donaciones;

import jakarta.validation.constraints.NotNull;

public record ProcesarPagoSimuladoRequestDTO(
        @NotNull Long donation_id,
        String ultimos_4,
        String tipo_tarjeta
) {
}