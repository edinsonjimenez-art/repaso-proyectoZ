package com.comunidad.gateway.service;

import com.comunidad.gateway.client.MultimediaClient;
import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.MultimediaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MultimediaService {

    private final MultimediaClient multimediaClient;

    public PagedResponseDTO<List<MultimediaResponseDTO>> obtenerMultimedia() {
        return multimediaClient.obtenerMultimedia();
    }
}