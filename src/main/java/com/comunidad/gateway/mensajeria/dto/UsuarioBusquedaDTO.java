package com.comunidad.gateway.mensajeria.dto;

public record UsuarioBusquedaDTO(
        Long id,
        String nombre_completo,
        String email,
        String iniciales,
        String tipo_usuario
) {}