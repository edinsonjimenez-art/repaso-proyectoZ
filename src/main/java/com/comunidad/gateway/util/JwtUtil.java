package com.comunidad.gateway.util;

import com.comunidad.gateway.exception.TokenInvalidoException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * Utilidad para parsear el payload de un JWT sin verificar la firma.
 *
 * La validación de firma se delega a Django (que emitió el token).
 * Este componente solo extrae datos del payload para uso local (Favoritos CRUD).
 *
 * Nota: En un sistema donde Spring Boot es el emisor del JWT,
 * se usaría JJWT/nimbus para validar también la firma aquí.
 */
public final class JwtUtil {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JwtUtil() {
    }

    /**
     * Extrae el user_id del payload del JWT.
     *
     * @param bearerToken encabezado completo "Bearer xxx.yyy.zzz"
     * @return ID del usuario como Long
     * @throws TokenInvalidoException si el token es nulo, mal formado o sin user_id
     */
    public static Long extraerUsuarioId(String bearerToken) {
        if (bearerToken == null || !bearerToken.startsWith("Bearer ")) {
            throw new TokenInvalidoException("Token de autenticación no enviado o con formato incorrecto");
        }

        String token = bearerToken.substring("Bearer ".length()).trim();

        if (token.isBlank() || token.equalsIgnoreCase("null")) {
            throw new TokenInvalidoException("El token no puede estar vacío");
        }

        String[] partes = token.split("\\.");
        if (partes.length < 2) {
            throw new TokenInvalidoException("El token JWT no tiene el formato correcto (header.payload.signature)");
        }

        try {
            byte[] payloadBytes = Base64.getUrlDecoder().decode(partes[1]);
            String payload = new String(payloadBytes, StandardCharsets.UTF_8);
            JsonNode json = MAPPER.readTree(payload);

            if (!json.has("user_id")) {
                throw new TokenInvalidoException("El token no contiene el campo user_id");
            }

            return json.get("user_id").asLong();

        } catch (TokenInvalidoException e) {
            throw e;
        } catch (Exception e) {
            throw new TokenInvalidoException("No se pudo leer el token: " + e.getMessage());
        }
    }
}
