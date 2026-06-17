package com.sigex.sigex.infrastructure.adapter.in;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sigex.sigex.application.ports.in.RegistrarTipoSolicitudUseCase;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.TipoSolicitudRequest;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.TipoSolicitudResponse;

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
    public ResponseEntity<?> registrarTipoSolicitud(@RequestBody TipoSolicitudRequest request) {
        try{
            TipoSolicitudResponse response = registrarTipoSolicitudUseCase.registrarTipoSolicitud(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }
    
}
