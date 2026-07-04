package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.content.ReaccionRequestDTO;
import com.comunidad.gateway.service.ReaccionesService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reacciones")
@RequiredArgsConstructor
public class ReaccionesController {

    private final ReaccionesService reaccionesService;

    @PostMapping
    public Object reaccionar(
            @Valid @RequestBody ReaccionRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return reaccionesService.reaccionar(request, authorizationHeader);
    }
}