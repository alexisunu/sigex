package com.sigex.sigex.infrastructure.adapter.in;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sigex.sigex.application.dto.TipoSolicitudRequest;
import com.sigex.sigex.application.dto.TipoSolicitudResponse;
import com.sigex.sigex.application.ports.in.RegistrarTipoSolicitudUseCase;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/tipo-solicitud")
public class TipoSolicitudController {

    private final RegistrarTipoSolicitudUseCase registrarTipoSolicitudUseCase;
    
    public TipoSolicitudController(RegistrarTipoSolicitudUseCase registrarTipoSolicitudUseCase) {
        this.registrarTipoSolicitudUseCase = registrarTipoSolicitudUseCase;
    }

    @PostMapping
    public ResponseEntity<TipoSolicitudResponse> registrarTipoSolicitud(@RequestBody TipoSolicitudRequest request) {
        TipoSolicitudResponse response = registrarTipoSolicitudUseCase.registrarTipoSolicitud(request);
        if (response == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
}
