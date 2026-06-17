package com.sigex.sigex.application.ports.out;

import com.sigex.sigex.domain.model.EstadoSolicitud;

public interface EstadoSolicitudRepository{
    EstadoSolicitud findById (Long id);
    EstadoSolicitud findByNombre(String nombre);
}
