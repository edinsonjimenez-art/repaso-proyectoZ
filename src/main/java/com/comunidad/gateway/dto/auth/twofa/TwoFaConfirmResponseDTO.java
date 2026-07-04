package com.comunidad.gateway.dto.auth.twofa;

import java.util.List;

public record TwoFaConfirmResponseDTO(
        Boolean success,
        Boolean two_factor_enabled,
        List<String> backup_codes,
        String mensaje
) {
}