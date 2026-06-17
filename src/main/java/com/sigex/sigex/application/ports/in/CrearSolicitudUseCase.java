package com.sigex.sigex.application.ports.in;



import com.sigex.sigex.infrastructure.adapter.in.rest.dto.SolicitudRequest;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.SolicitudResponse;

public interface CrearSolicitudUseCase {
    SolicitudResponse crearSolicitud (SolicitudRequest request);
}
