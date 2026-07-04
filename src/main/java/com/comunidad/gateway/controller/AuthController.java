package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.auth.LoginRequestDTO;
import com.comunidad.gateway.dto.auth.LoginResponseDTO;
import com.comunidad.gateway.dto.auth.RefreshTokenRequestDTO;
import com.comunidad.gateway.dto.auth.RefreshTokenResponseDTO;
import com.comunidad.gateway.dto.usuarios.UsuarioV2DTO;
import com.comunidad.gateway.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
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

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponseDTO login(@Valid @RequestBody LoginRequestDTO request) {
        return authService.login(request);
    }
    
    @PostMapping("/refresh")
    public RefreshTokenResponseDTO refresh(@Valid @RequestBody RefreshTokenRequestDTO request) {
        return authService.refresh(request);
    }

    @PostMapping("/registro/iniciar")
    public RegistroIniciarResponseDTO registroIniciar(
            @Valid @RequestBody RegistroIniciarRequestDTO request
    ) {
        return authService.registroIniciar(request);
    }

    @PostMapping("/registro/verificar-otp")
    public VerificarOtpResponseDTO registroVerificarOtp(
            @Valid @RequestBody VerificarOtpRequestDTO request
    ) {
        return authService.registroVerificarOtp(request);
    }

    @PostMapping("/registro/reenviar-otp")
    public ReenviarOtpResponseDTO registroReenviarOtp(
            @Valid @RequestBody ReenviarOtpRequestDTO request
    ) {
        return authService.registroReenviarOtp(request);
    }

    @PostMapping("/password-reset/request")
    public void passwordResetRequest(@Valid @RequestBody PasswordResetRequestDTO request) {
        authService.passwordResetRequest(request);
    }

    @PostMapping("/password-reset/confirm")
    public void passwordResetConfirm(@Valid @RequestBody PasswordResetConfirmRequestDTO request) {
        authService.passwordResetConfirm(request);
    }

    @PostMapping("/usuarios/{id}/cambiar-password")
    public void cambiarPassword(
            @PathVariable("id") Long usuarioId,
            @Valid @RequestBody CambiarPasswordV2RequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        authService.cambiarPassword(usuarioId, request, authorizationHeader);
    }

    @PostMapping("/2fa/setup")
    public TwoFaSetupResponseDTO twoFaSetup(HttpServletRequest httpRequest) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return authService.twoFaSetup(authorizationHeader);
    }

    @PostMapping("/2fa/confirm")
    public TwoFaConfirmResponseDTO twoFaConfirm(
            @Valid @RequestBody TwoFaConfirmRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return authService.twoFaConfirm(request, authorizationHeader);
    }

    @PostMapping("/2fa/disable")
    public TwoFaDisableResponseDTO twoFaDisable(
            @Valid @RequestBody TwoFaDisableRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return authService.twoFaDisable(request, authorizationHeader);
    }

    @PostMapping("/2fa/verify-login")
    public LoginResponseDTO verify2FALogin(@Valid @RequestBody Verify2FALoginRequestDTO request) {
        return authService.verify2FALogin(request);
    }

    @PostMapping("/logout")
    public void logout(
            @Valid @RequestBody LogoutRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        authService.logout(request, authorizationHeader);
    }
}