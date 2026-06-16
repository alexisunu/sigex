package com.sigex.sigex.application.services;

import org.springframework.stereotype.Service;

import com.sigex.sigex.application.dto.TipoSolicitudRequest;
import com.sigex.sigex.application.dto.TipoSolicitudResponse;
import com.sigex.sigex.application.ports.in.RegistrarTipoSolicitudUseCase;
import com.sigex.sigex.application.ports.out.TipoSolicitudRepository;
import com.sigex.sigex.application.ports.out.UsuarioRepository;
import com.sigex.sigex.domain.model.TipoSolicitud;
import com.sigex.sigex.domain.model.Usuario;

@Service
public class TipoSolicitudService implements RegistrarTipoSolicitudUseCase {
    
    private final TipoSolicitudRepository tipoSolicitudRepository;
    private final UsuarioRepository UsuarioRepository;

    public TipoSolicitudService(TipoSolicitudRepository tipoSolicitudRepository, UsuarioRepository UsuarioRepository) {
        this.tipoSolicitudRepository = tipoSolicitudRepository;
        this.UsuarioRepository = UsuarioRepository;
    }

    @Override
    public TipoSolicitudResponse registrarTipoSolicitud(TipoSolicitudRequest request) {

        Usuario usuario = UsuarioRepository.findById(request.getUsuarioid());

        if(usuario == null || usuario.getRol().getId() != 2 || tipoSolicitudRepository.existsByNombre(request.getNombre())) {
            return null;
        }

        TipoSolicitud tipoSolicitud = new TipoSolicitud();
        tipoSolicitud.setNombre(request.getNombre());
        tipoSolicitud.setDescripcion(request.getDescripcion());
        tipoSolicitud.setTiempoEstimadoDias(request.getTiempoEstimadoDias());


        TipoSolicitud guardado = tipoSolicitudRepository.save(tipoSolicitud);

        return new TipoSolicitudResponse(
                    guardado.getId(), 
                    guardado.getNombre(), 
                    guardado.getDescripcion(), 
                    guardado.getTiempoEstimadoDias());

    }
 
}
