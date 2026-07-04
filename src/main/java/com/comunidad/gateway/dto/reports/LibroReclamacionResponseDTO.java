package com.comunidad.gateway.dto.reports;

public record LibroReclamacionResponseDTO(
        Long id,
        String nombre,
        String email,
        String telefono,
        String direccion,
        String tipo,
        String descripcion,
        String fecha,
        String estado,
        String numero_reclamo,
        String plazo_respuesta,
        String prioridad
) {
}