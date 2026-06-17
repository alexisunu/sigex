package com.sigex.sigex.application.ports.in;

import com.sigex.sigex.infrastructure.adapter.in.rest.dto.SolicitudResponse;

public interface CambiarEstadoSolicitudUseCase {
    SolicitudResponse cambiarEstado (Long solicitudId, Long funcionarioId, String nuevoEstado);
}
