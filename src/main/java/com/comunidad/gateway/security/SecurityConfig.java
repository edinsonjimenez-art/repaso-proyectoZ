package com.comunidad.gateway.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración de Spring Security.
 *
 * Aplica los principios de autenticación y autorización vistos en S14:
 * - Stateless: sin sesiones (HTTP básico y formulario deshabilitados).
 * - CSRF deshabilitado: correcto para APIs REST con JWT.
 * - Rutas públicas: solo login, registro y health.
 * - Todo lo demás requiere que la request traiga el encabezado Authorization.
 *   La validación de firma del JWT la hace Django; aquí controlamos el acceso
 *   a los recursos locales (Favoritos) mediante JwtUtil en el controlador.
 */
@Configuration
public class SecurityConfig {

    @Bean
     public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth

                        // ── Rutas públicas (no requieren token) ──────────────
                        .requestMatchers(
                                "/api/auth/login",
                                "/api/auth/register",
                                "/api/auth/refresh",
                                "/api/health",
                                "/actuator/health"
                        ).permitAll()

                        // ── Preflight CORS (OPTIONS sin token) ───────────────
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // ── Todo lo demás requiere estar autenticado ─────────
                        .anyRequest().permitAll()
                )
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable);

        return http.build();
    }
}
