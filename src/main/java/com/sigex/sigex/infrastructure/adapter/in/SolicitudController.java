package com.sigex.sigex.infrastructure.adapter.in;

import org.springframework.web.bind.annotation.RestController;

import com.sigex.sigex.application.ports.in.CambiarEstadoSolicitudUseCase;
import com.sigex.sigex.application.ports.in.ConsultarSolicitudesPorEstadoUseCase;
import com.sigex.sigex.application.ports.in.CrearSolicitudUseCase;
import com.sigex.sigex.application.ports.in.GenerarReporteSolcitudUseCase;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.CambiarEstadoRequest;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.ReporteResponse;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.SolicitudRequest;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.SolicitudResponse;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {

    private final CrearSolicitudUseCase crearSolicitudUseCase;
    private final CambiarEstadoSolicitudUseCase cambiarEstadoSolicitudUseCase;
    private final ConsultarSolicitudesPorEstadoUseCase consultarSolicitudesPorEstadoUseCase;
    private final GenerarReporteSolcitudUseCase generarReporteSolcitudUseCase;


    public SolicitudController(CrearSolicitudUseCase crearSolicitudUseCase,
            CambiarEstadoSolicitudUseCase cambiarEstadoSolicitudUseCase,
            ConsultarSolicitudesPorEstadoUseCase consultarSolicitudesPorEstadoUseCase,
            GenerarReporteSolcitudUseCase generarReporteSolcitudUseCase) {
        this.crearSolicitudUseCase = crearSolicitudUseCase;
        this.cambiarEstadoSolicitudUseCase = cambiarEstadoSolicitudUseCase;
        this.consultarSolicitudesPorEstadoUseCase = consultarSolicitudesPorEstadoUseCase;
        this.generarReporteSolcitudUseCase = generarReporteSolcitudUseCase;
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody SolicitudRequest request){
        try{
            SolicitudResponse response = crearSolicitudUseCase.crearSolicitud(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }catch(IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable Long id, @RequestBody CambiarEstadoRequest request) {
        try {
            SolicitudResponse response = cambiarEstadoSolicitudUseCase.cambiarEstado(
                id,
                request.getFuncionarioId(),
                request.getNuevoEstado()
            );
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> consultarPorEstado(@RequestParam Long funcionarioId,@RequestParam String estado) {
        try{
            List<SolicitudResponse> response = consultarSolicitudesPorEstadoUseCase.consultarPorEstado(funcionarioId, estado);
            return ResponseEntity.ok(response);
        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    @GetMapping("/reporte")
    public ResponseEntity<?> generarReporte(@RequestParam Long funcionarioId) {
        try{
            List<ReporteResponse> response = generarReporteSolcitudUseCase.generar(funcionarioId);
            return ResponseEntity.ok(response);
        }catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }
}
