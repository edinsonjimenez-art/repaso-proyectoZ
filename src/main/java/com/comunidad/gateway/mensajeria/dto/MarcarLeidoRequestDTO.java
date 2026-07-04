package com.comunidad.gateway.mensajeria.dto;

import jakarta.validation.constraints.NotNull;

public record MarcarLeidoRequestDTO(
        @NotNull Boolean leido
) {
}