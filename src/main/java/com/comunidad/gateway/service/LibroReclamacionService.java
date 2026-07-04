package com.comunidad.gateway.service;

import com.comunidad.gateway.client.LibroReclamacionClient;
import com.comunidad.gateway.dto.reports.LibroReclamacionRequestDTO;
import com.comunidad.gateway.dto.reports.LibroReclamacionResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LibroReclamacionService {

    private final LibroReclamacionClient libroReclamacionClient;

    public LibroReclamacionResponseDTO crearReclamo(LibroReclamacionRequestDTO request) {
        return libroReclamacionClient.crearReclamo(request);
    }
}