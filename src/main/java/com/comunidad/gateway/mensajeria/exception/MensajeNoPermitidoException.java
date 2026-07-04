package com.comunidad.gateway.mensajeria.exception;

/**
 * Se lanza cuando un usuario intenta acceder, modificar o eliminar
 * un mensaje del que no es remitente ni destinatario, o cuando intenta
 * enviarse un mensaje a sí mismo.
 */
public class MensajeNoPermitidoException extends RuntimeException {
    public MensajeNoPermitidoException(String mensaje) {
        super(mensaje);
    }
}