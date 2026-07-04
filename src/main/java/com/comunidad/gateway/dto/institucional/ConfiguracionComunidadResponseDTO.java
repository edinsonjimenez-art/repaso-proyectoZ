package com.comunidad.gateway.dto.institucional;

public record ConfiguracionComunidadResponseDTO(
        Long id,
        String nombre_oficial,
        String nombre_corto,
        String eslogan,
        String descripcion_corta,
        String descripcion_larga,
        String mision,
        String vision,
        String distrito,
        String provincia,
        String region,
        String direccion_casa_comunal,
        Double coordenadas_lat,
        Double coordenadas_lng,
        String telefono_fijo,
        String telefono_emergencias,
        String whatsapp_numero,
        String email_contacto,
        String horario_atencion,
        String logo_url,
        String foto_casa_comunal_url
) {
}