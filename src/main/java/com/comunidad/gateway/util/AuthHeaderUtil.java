package com.comunidad.gateway.util;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Utilidad para leer el encabezado Authorization de la petición HTTP.
 */
public final class AuthHeaderUtil {

    private AuthHeaderUtil() {
    }

    /**
     * Devuelve el encabezado completo "Bearer xxx" o null si no existe / no es Bearer.
     */
    public static String getBearerToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");

        if (header == null || header.isBlank()) {
            return null;
        }

        if (!header.startsWith("Bearer ")) {
            return null;
        }

        return header;
    }
}
