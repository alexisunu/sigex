package com.sigex.sigex.application.ports.in;

import com.sigex.sigex.infrastructure.adapter.in.rest.dto.TipoSolicitudRequest;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.TipoSolicitudResponse;

public interface RegistrarTipoSolicitudUseCase {
    TipoSolicitudResponse registrarTipoSolicitud (TipoSolicitudRequest request);
}
