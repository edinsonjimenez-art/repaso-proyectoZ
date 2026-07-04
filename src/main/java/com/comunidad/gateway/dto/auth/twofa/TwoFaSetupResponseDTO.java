package com.comunidad.gateway.dto.auth.twofa;

import java.util.List;

public record TwoFaSetupResponseDTO(
        String secret,
        String otpauth_url,
        String qr_code_base64,
        List<String> backup_codes
) {
}