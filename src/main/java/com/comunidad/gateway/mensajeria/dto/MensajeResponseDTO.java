package com.comunidad.gateway.mensajeria.dto;

import java.time.LocalDateTime;

public record MensajeResponseDTO(
        Long id,
        Long remitenteId,
        Long destinatarioId,
        String contenido,
        LocalDateTime fecha,
        Boolean leido
) {
}