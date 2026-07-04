package com.comunidad.gateway.dto.usuarios;

import java.util.List;

public record PendingUsersResponseDTO(
        List<PendingUserDTO> results,
        Integer count
) {
}