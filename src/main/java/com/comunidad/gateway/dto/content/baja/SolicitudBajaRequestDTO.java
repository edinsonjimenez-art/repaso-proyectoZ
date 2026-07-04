package com.comunidad.gateway.dto.content.baja;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SolicitudBajaRequestDTO(
        @NotBlank @Size(min = 20, message = "El motivo debe tener al menos 20 caracteres")
        String motivo
) {
}