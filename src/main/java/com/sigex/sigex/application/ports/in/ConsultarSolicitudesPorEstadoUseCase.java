package com.sigex.sigex.application.ports.in;

import java.util.List;

import com.sigex.sigex.infrastructure.adapter.in.rest.dto.SolicitudResponse;

public interface ConsultarSolicitudesPorEstadoUseCase {

    List<SolicitudResponse> consultarPorEstado (Long funcionarioId, String estado);
    
}
