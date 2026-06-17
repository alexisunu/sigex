package com.sigex.sigex.application.ports.out;



import com.sigex.sigex.domain.model.TipoSolicitud;

public interface TipoSolicitudRepository {
    TipoSolicitud save(TipoSolicitud tipoSolicitud);
    boolean existsByNombre(String nombre);
    TipoSolicitud findById(Long id);
}
