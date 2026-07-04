package com.comunidad.gateway.dto.reports;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LibroReclamacionRequestDTO(
        @NotBlank @Size(min = 3) String nombre,
        @NotBlank @Email String email,
        String telefono,
        String direccion,
        @NotBlank String tipo,
        @NotBlank @Size(min = 10) String descripcion
) {
}