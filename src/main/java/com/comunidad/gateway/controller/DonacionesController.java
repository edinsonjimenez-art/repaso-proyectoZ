package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.donaciones.*;
import com.comunidad.gateway.service.DonacionesService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/donaciones")
@RequiredArgsConstructor
public class DonacionesController {

    private final DonacionesService donacionesService;

    @PostMapping("/iniciar")
    public IniciarDonacionResponseDTO iniciarDonacion(
            @Valid @RequestBody IniciarDonacionRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return donacionesService.iniciarDonacion(request, authorizationHeader);
    }

    @PostMapping("/procesar-simulado")
    public ProcesarPagoSimuladoResponseDTO procesarPagoSimulado(
            @Valid @RequestBody ProcesarPagoSimuladoRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return donacionesService.procesarPagoSimulado(request, authorizationHeader);
    }

    @GetMapping("/mis-donaciones")
    public MisDonacionesResponseDTO obtenerMisDonaciones(
            HttpServletRequest request,
            @RequestParam(required = false) String estado
    ) {
        String authorizationHeader = request.getHeader("Authorization");
        return donacionesService.obtenerMisDonaciones(authorizationHeader, estado);
    }

    @GetMapping("/{id}")
    public DonacionResponseDTO obtenerDonacionPorId(
            @PathVariable Long id,
            HttpServletRequest request
    ) {
        String authorizationHeader = request.getHeader("Authorization");
        return donacionesService.obtenerDonacionPorId(id, authorizationHeader);
    }

    @GetMapping("/estadisticas")
    public EstadisticasDonacionesResponseDTO obtenerEstadisticas() {
        return donacionesService.obtenerEstadisticas();
    }

    @GetMapping("/{id}/boleta-pdf")
    public ResponseEntity<byte[]> descargarBoletaPdf(
            @PathVariable Long id,
            HttpServletRequest request
    ) {
        String authorizationHeader = request.getHeader("Authorization");
        byte[] pdfBytes = donacionesService.descargarBoletaPdf(id, authorizationHeader);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header("Content-Disposition", "attachment; filename=\"boleta-donacion.pdf\"")
                .body(pdfBytes);
    }
}