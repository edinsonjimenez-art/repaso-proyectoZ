package com.comunidad.gateway.exception;

import com.comunidad.gateway.dto.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import com.comunidad.gateway.mensajeria.exception.MensajeNoPermitidoException;
import java.time.LocalDateTime;

/**
 * Manejador global de excepciones.
 * Centraliza el tratamiento de errores según las buenas prácticas REST (S13 y S15).
 * Garantiza respuestas JSON uniformes sin exponer stacktrace al cliente.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // ── Errores de validación Bean Validation (@Valid) ──────────────────────

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidacion(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        String mensaje = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .orElse("Datos inválidos");

        return respuesta(HttpStatus.BAD_REQUEST, "Validation Error", mensaje, request);
    }

    // ── Errores de negocio ───────────────────────────────────────────────────

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<ErrorResponseDTO> handleNotFound(
            RecursoNoEncontradoException ex,
            HttpServletRequest request
    ) {
        return respuesta(HttpStatus.NOT_FOUND, "Not Found", ex.getMessage(), request);
    }

    @ExceptionHandler(AccesoDenegadoException.class)
    public ResponseEntity<ErrorResponseDTO> handleForbidden(
            AccesoDenegadoException ex,
            HttpServletRequest request
    ) {
        return respuesta(HttpStatus.FORBIDDEN, "Forbidden", ex.getMessage(), request);
    }

    @ExceptionHandler(TokenInvalidoException.class)
    public ResponseEntity<ErrorResponseDTO> handleUnauthorized(
            TokenInvalidoException ex,
            HttpServletRequest request
    ) {
        return respuesta(HttpStatus.UNAUTHORIZED, "Unauthorized", ex.getMessage(), request);
    }

    @ExceptionHandler(ValidacionNegocioException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidacionNegocio(
            ValidacionNegocioException ex,
            HttpServletRequest request
    ) {
        return respuesta(HttpStatus.BAD_REQUEST, "Bad Request", ex.getMessage(), request);
    }

    // ── Errores del proxy hacia Django ───────────────────────────────────────

    @ExceptionHandler(WebClientResponseException.class)
    public ResponseEntity<ErrorResponseDTO> handleWebClient(
            WebClientResponseException ex,
            HttpServletRequest request
    ) {
        return respuesta(
                HttpStatus.valueOf(ex.getStatusCode().value()),
                ex.getStatusText(),
                ex.getResponseBodyAsString(),
                request
        );
    }

    // ── Fallback genérico ────────────────────────────────────────────────────

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGeneral(
            Exception ex,
            HttpServletRequest request
    ) {
        return respuesta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error",
                "Error interno del servidor",
                request
        );
    }

    // ── Método auxiliar ──────────────────────────────────────────────────────

    private ResponseEntity<ErrorResponseDTO> respuesta(
            HttpStatus status,
            String error,
            String mensaje,
            HttpServletRequest request
    ) {
        return ResponseEntity.status(status).body(
                new ErrorResponseDTO(
                        LocalDateTime.now().toString(),
                        status.value(),
                        error,
                        mensaje,
                        request.getRequestURI()
                )
        );
    }
    @ExceptionHandler(MensajeNoPermitidoException.class)
        public ResponseEntity<ErrorResponseDTO> handleMensajeNoPermitido(
                MensajeNoPermitidoException ex,
                HttpServletRequest request
        ) {
        return respuesta(HttpStatus.FORBIDDEN, "Forbidden", ex.getMessage(), request);
        }
}
