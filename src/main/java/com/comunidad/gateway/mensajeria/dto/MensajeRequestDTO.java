package com.comunidad.gateway.mensajeria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MensajeRequestDTO(
        @NotNull(message = "Debe especificar el destinatario")
        Long destinatarioId,

        @NotBlank(message = "El contenido no puede estar vacío")
        @Size(max = 2000, message = "El mensaje no puede superar los 2000 caracteres")
        String contenido
) {
}