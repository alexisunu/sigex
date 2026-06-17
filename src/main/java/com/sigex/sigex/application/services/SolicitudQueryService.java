package com.sigex.sigex.application.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sigex.sigex.application.ports.in.ConsultarSolicitudesPorEstadoUseCase;
import com.sigex.sigex.application.ports.in.GenerarReporteSolcitudUseCase;
import com.sigex.sigex.application.ports.out.EstadoSolicitudRepository;
import com.sigex.sigex.application.ports.out.SolicitudRepository;
import com.sigex.sigex.application.ports.out.UsuarioRepository;
import com.sigex.sigex.domain.model.EstadoSolicitud;
import com.sigex.sigex.domain.model.Solicitud;
import com.sigex.sigex.domain.model.Usuario;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.ReporteResponse;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.SolicitudResponse;

@Service
public class SolicitudQueryService implements ConsultarSolicitudesPorEstadoUseCase, GenerarReporteSolcitudUseCase{

    private final SolicitudRepository solicitudRepository;
    private final UsuarioRepository usuarioRepository;
    private final EstadoSolicitudRepository estadoSolicitudRepository;

    public SolicitudQueryService(SolicitudRepository solicitudRepository, UsuarioRepository usuarioRepository, EstadoSolicitudRepository estadoSolicitudRepository) {
        this.solicitudRepository = solicitudRepository;
        this.usuarioRepository = usuarioRepository;
        this.estadoSolicitudRepository = estadoSolicitudRepository;
    }

    @Override
    public List<SolicitudResponse> consultarPorEstado(Long funcionarioId, String estado) {

        if (funcionarioId == null || funcionarioId <= 0){
            throw new IllegalArgumentException("El ID del funcionario es obligatorio y debe ser positivo");
        }  
        if (estado == null || estado.trim().isEmpty()){
            throw new IllegalArgumentException("El estado es obligatorio");
        }
            
        Usuario funcionario = usuarioRepository.findById(funcionarioId);
        if(funcionario == null){
            throw new IllegalArgumentException("Usuario no encontrado con ID: " + funcionarioId);
        }
        
        EstadoSolicitud estadoSolicitud = estadoSolicitudRepository.findByNombre(estado);
        if(estadoSolicitud == null){
            throw new IllegalArgumentException("Estado no encontrado: " + estado);
        }

        if(!funcionario.esFuncionario()){
            throw new IllegalArgumentException("Solo los funcionarios pueden consultar solicitudes");
        }

        return solicitudRepository.findByEstado(estadoSolicitud).stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    @Override
    public List<ReporteResponse> generar(Long funcionarioId) {

        if (funcionarioId == null || funcionarioId <= 0){
            throw new IllegalArgumentException("El ID del funcionario es obligatorio y debe ser positivo");
        } 

        Usuario funcionario = usuarioRepository.findById(funcionarioId);
        
        if (funcionario == null){
            throw new IllegalArgumentException("Usuario no encontrado con ID: " + funcionarioId);
        }

         if(!funcionario.esFuncionario()){
            throw new IllegalArgumentException("Solo los funcionarios pueden consultar solicitudes");
        }



        return solicitudRepository.findAll().stream()
            .map(s -> new ReporteResponse.Builder()
                .solicitudId(s.getId())
                .descripcion(s.getDescripcion())
                .fechaCreacion(s.getFechaCreacion())
                .nombreUsuario(s.getUsuario().getNombre())
                .correoUsuario(s.getUsuario().getCorreo())
                .rolUsuario(s.getUsuario().getRol().getNombre())
                .tipoSolicitud(s.getTipoSolicitud().getNombre())
                .descripcionTipo(s.getTipoSolicitud().getDescripcion())
                .tiempoEstimadoDias(s.getTipoSolicitud().getTiempoEstimadoDias())
                .estado(s.getEstado().getNombre())
                .build()
            )
            .collect(Collectors.toList());
    }

    private SolicitudResponse toResponse(Solicitud solicitud) {
        return new SolicitudResponse(
            solicitud.getId(),
            solicitud.getUsuario().getNombre(),
            solicitud.getTipoSolicitud().getNombre(),
            solicitud.getDescripcion(),
            solicitud.getFechaCreacion(),
            solicitud.getEstado().getNombre()
        );
    }
    
}
