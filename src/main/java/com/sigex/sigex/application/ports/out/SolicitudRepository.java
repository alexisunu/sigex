package com.sigex.sigex.application.ports.out;

import java.util.List;

import com.sigex.sigex.domain.model.EstadoSolicitud;
import com.sigex.sigex.domain.model.Solicitud;

public interface SolicitudRepository {
    
    Solicitud save (Solicitud solicitud);
    Solicitud findById(Long id);
    List<Solicitud> findByEstado(EstadoSolicitud estado);
    List<Solicitud> findAll();

}
