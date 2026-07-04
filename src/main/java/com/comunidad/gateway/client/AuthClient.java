package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.auth.LoginRequestDTO;
import com.comunidad.gateway.dto.auth.LoginResponseDTO;
import com.comunidad.gateway.dto.auth.RefreshTokenRequestDTO;
import com.comunidad.gateway.dto.auth.RefreshTokenResponseDTO;
import com.comunidad.gateway.dto.usuarios.UsuarioV2DTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import com.comunidad.gateway.dto.auth.registro.RegistroIniciarRequestDTO;
import com.comunidad.gateway.dto.auth.registro.RegistroIniciarResponseDTO;
import com.comunidad.gateway.dto.auth.registro.VerificarOtpRequestDTO;
import com.comunidad.gateway.dto.auth.registro.VerificarOtpResponseDTO;
import com.comunidad.gateway.dto.auth.registro.ReenviarOtpRequestDTO;
import com.comunidad.gateway.dto.auth.registro.ReenviarOtpResponseDTO;
import com.comunidad.gateway.dto.auth.password.PasswordResetRequestDTO;
import com.comunidad.gateway.dto.auth.password.PasswordResetConfirmRequestDTO;
import com.comunidad.gateway.dto.auth.password.CambiarPasswordV2RequestDTO;
import com.comunidad.gateway.dto.auth.twofa.TwoFaSetupResponseDTO;
import com.comunidad.gateway.dto.auth.twofa.TwoFaConfirmRequestDTO;
import com.comunidad.gateway.dto.auth.twofa.TwoFaConfirmResponseDTO;
import com.comunidad.gateway.dto.auth.twofa.TwoFaDisableRequestDTO;
import com.comunidad.gateway.dto.auth.twofa.TwoFaDisableResponseDTO;
import com.comunidad.gateway.dto.auth.twofa.Verify2FALoginRequestDTO;
import com.comunidad.gateway.dto.auth.LogoutRequestDTO;

@Component
@RequiredArgsConstructor
public class AuthClient {

    private final WebClient djangoWebClient;

    /**
     * POST /api/v1/login/
     * Django decide internamente si el usuario tiene 2FA o no.
     * La respuesta puede traer tokens directos o requires_2fa + token_temp.
     */
    public LoginResponseDTO login(LoginRequestDTO request) {
        return djangoWebClient.post()
                .uri("/api/v1/login/")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(LoginResponseDTO.class)
                .block();
    }

    public RefreshTokenResponseDTO refresh(RefreshTokenRequestDTO request) {
        return djangoWebClient.post()
                .uri("/api/v1/token/refresh/")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(RefreshTokenResponseDTO.class)
                .block();
    }

    /**
     * POST /api/v1/registro/iniciar/
     * Crea el Usuario en estado PENDIENTE_OTP y envía código por email.
     */
    public RegistroIniciarResponseDTO registroIniciar(RegistroIniciarRequestDTO request) {
        return djangoWebClient.post()
                .uri("/api/v1/registro/iniciar/")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(RegistroIniciarResponseDTO.class)
                .block();
    }

    /**
     * POST /api/v1/registro/verificar-otp/
     * Verifica el código; pasa al estado PENDIENTE_APROBACION.
     */
    public VerificarOtpResponseDTO registroVerificarOtp(VerificarOtpRequestDTO request) {
        return djangoWebClient.post()
                .uri("/api/v1/registro/verificar-otp/")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(VerificarOtpResponseDTO.class)
                .block();
    }

    /**
     * POST /api/v1/registro/reenviar-otp/
     * Reenvía el código si pasó el cooldown.
     */
    public ReenviarOtpResponseDTO registroReenviarOtp(ReenviarOtpRequestDTO request) {
        return djangoWebClient.post()
                .uri("/api/v1/registro/reenviar-otp/")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(ReenviarOtpResponseDTO.class)
                .block();
    }

    /**
     * POST /api/v1/password-reset/request/
     * Anti-enumeración: siempre responde 200 con el mismo mensaje genérico,
     * exista o no el email, para no revelar si una cuenta existe.
     */
    public void passwordResetRequest(PasswordResetRequestDTO request) {
        djangoWebClient.post()
                .uri("/api/v1/password-reset/request/")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }

    /**
     * POST /api/v1/password-reset/confirm/
     * Verifica el código OTP y cambia la contraseña.
     */
    public void passwordResetConfirm(PasswordResetConfirmRequestDTO request) {
        djangoWebClient.post()
                .uri("/api/v1/password-reset/confirm/")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }

    /**
     * POST /api/v1/usuarios/{id}/cambiar-password/
     * Cambia la contraseña del usuario ya logueado (requiere la actual).
     */
    public void cambiarPassword(Long usuarioId, CambiarPasswordV2RequestDTO request, String authorizationHeader) {
        djangoWebClient.post()
                .uri("/api/v1/usuarios/{id}/cambiar-password/", usuarioId)
                .headers(headers -> {
                    if (authorizationHeader != null) {
                        headers.set("Authorization", authorizationHeader);
                    }
                })
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }

    /**
     * POST /api/v1/auth/2fa/setup/
     * Inicia el setup: genera secreto, QR y backup codes. NO activa todavía.
     * Requiere usuario autenticado.
     */
    public TwoFaSetupResponseDTO twoFaSetup(String authorizationHeader) {
        return djangoWebClient.post()
                .uri("/api/v1/auth/2fa/setup/")
                .headers(headers -> {
                    if (authorizationHeader != null) {
                        headers.set("Authorization", authorizationHeader);
                    }
                })
                .retrieve()
                .bodyToMono(TwoFaSetupResponseDTO.class)
                .block();
    }

    /**
     * POST /api/v1/auth/2fa/confirm/
     * Confirma el primer código del authenticator y activa 2FA.
     */
    public TwoFaConfirmResponseDTO twoFaConfirm(TwoFaConfirmRequestDTO request, String authorizationHeader) {
        return djangoWebClient.post()
                .uri("/api/v1/auth/2fa/confirm/")
                .headers(headers -> {
                    if (authorizationHeader != null) {
                        headers.set("Authorization", authorizationHeader);
                    }
                })
                .bodyValue(request)
                .retrieve()
                .bodyToMono(TwoFaConfirmResponseDTO.class)
                .block();
    }

    /**
     * POST /api/v1/auth/2fa/disable/
     * Desactiva 2FA, requiere la contraseña actual del usuario.
     */
    public TwoFaDisableResponseDTO twoFaDisable(TwoFaDisableRequestDTO request, String authorizationHeader) {
        return djangoWebClient.post()
                .uri("/api/v1/auth/2fa/disable/")
                .headers(headers -> {
                    if (authorizationHeader != null) {
                        headers.set("Authorization", authorizationHeader);
                    }
                })
                .bodyValue(request)
                .retrieve()
                .bodyToMono(TwoFaDisableResponseDTO.class)
                .block();
    }

    /**
     * POST /api/v1/auth/2fa/verify-login/
     * Paso 2 del login: el usuario ya recibió token_temp desde /login/
     * (porque tiene 2FA activado) y ahora envía su código del authenticator.
     */
    public LoginResponseDTO verify2FALogin(Verify2FALoginRequestDTO request) {
        return djangoWebClient.post()
                .uri("/api/v1/auth/2fa/verify-login/")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(LoginResponseDTO.class)
                .block();
    }

    /**
     * POST /api/v1/auth/logout/
     * Invalida el refresh token (blacklist). Requiere usuario autenticado.
     */
    public void logout(LogoutRequestDTO request, String authorizationHeader) {
        djangoWebClient.post()
                .uri("/api/v1/auth/logout/")
                .headers(headers -> {
                    if (authorizationHeader != null) {
                        headers.set("Authorization", authorizationHeader);
                    }
                })
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }
}