package com.sigex.sigex.application.ports.in;

import com.sigex.sigex.application.dto.TipoSolicitudRequest;
import com.sigex.sigex.application.dto.TipoSolicitudResponse;

public interface RegistrarTipoSolicitudUseCase {
    TipoSolicitudResponse registrarTipoSolicitud (TipoSolicitudRequest request);
}
