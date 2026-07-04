package com.comunidad.gateway.dto.usuarios;

public record UsuarioV2DTO(
        Long id,
        String email,
        String tipo_usuario,
        String estado,
        String foto_perfil,
        String foto_perfil_url,
        String nombre_completo,
        String iniciales,
        String nombres,
        String apellidos,
        String dni,
        String fecha_registro,
        Boolean is_active,
        Boolean is_staff,
        Boolean is_superuser,
        Long comunero,
        Boolean email_verificado,
        String telefono,
        Boolean telefono_verificado,
        Boolean two_factor_enabled,
        Long aprobado_por,
        String fecha_aprobacion,
        Boolean es_admin,
        Boolean es_autoridad,
        String autoridad_cargo
) {
}