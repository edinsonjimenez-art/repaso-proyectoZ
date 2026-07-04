package com.comunidad.gateway.service;

import com.comunidad.gateway.client.AuthClient;
import com.comunidad.gateway.dto.auth.LoginRequestDTO;
import com.comunidad.gateway.dto.auth.LoginResponseDTO;
import com.comunidad.gateway.dto.auth.RefreshTokenRequestDTO;
import com.comunidad.gateway.dto.auth.RefreshTokenResponseDTO;
import com.comunidad.gateway.dto.usuarios.UsuarioV2DTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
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

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthClient authClient;

    public LoginResponseDTO login(LoginRequestDTO request) {
        return authClient.login(request);
    }

    public RefreshTokenResponseDTO refresh(RefreshTokenRequestDTO request) {
        return authClient.refresh(request);
    }

    public RegistroIniciarResponseDTO registroIniciar(RegistroIniciarRequestDTO request) {
        return authClient.registroIniciar(request);
    }

    public VerificarOtpResponseDTO registroVerificarOtp(VerificarOtpRequestDTO request) {
        return authClient.registroVerificarOtp(request);
    }

    public ReenviarOtpResponseDTO registroReenviarOtp(ReenviarOtpRequestDTO request) {
        return authClient.registroReenviarOtp(request);
    }
    public void passwordResetRequest(PasswordResetRequestDTO request) {
        authClient.passwordResetRequest(request);
    }

    public void passwordResetConfirm(PasswordResetConfirmRequestDTO request) {
        authClient.passwordResetConfirm(request);
    }

    public void cambiarPassword(Long usuarioId, CambiarPasswordV2RequestDTO request, String authorizationHeader) {
        authClient.cambiarPassword(usuarioId, request, authorizationHeader);
    }

    public TwoFaSetupResponseDTO twoFaSetup(String authorizationHeader) {
        return authClient.twoFaSetup(authorizationHeader);
    }

    public TwoFaConfirmResponseDTO twoFaConfirm(TwoFaConfirmRequestDTO request, String authorizationHeader) {
        return authClient.twoFaConfirm(request, authorizationHeader);
    }

    public TwoFaDisableResponseDTO twoFaDisable(TwoFaDisableRequestDTO request, String authorizationHeader) {
        return authClient.twoFaDisable(request, authorizationHeader);
    }

    public LoginResponseDTO verify2FALogin(Verify2FALoginRequestDTO request) {
        return authClient.verify2FALogin(request);
    }

    public void logout(LogoutRequestDTO request, String authorizationHeader) {
        authClient.logout(request, authorizationHeader);
    }
}