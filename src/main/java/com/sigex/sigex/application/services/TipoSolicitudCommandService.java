package com.sigex.sigex.application.services;

import org.springframework.stereotype.Service;

import com.sigex.sigex.application.ports.in.RegistrarTipoSolicitudUseCase;
import com.sigex.sigex.application.ports.out.TipoSolicitudRepository;
import com.sigex.sigex.application.ports.out.UsuarioRepository;
import com.sigex.sigex.domain.model.TipoSolicitud;
import com.sigex.sigex.domain.model.Usuario;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.TipoSolicitudRequest;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.TipoSolicitudResponse;

@Service
public class TipoSolicitudCommandService implements RegistrarTipoSolicitudUseCase {
    
    private final TipoSolicitudRepository tipoSolicitudRepository;
    private final UsuarioRepository usuarioRepository;

    public TipoSolicitudCommandService(TipoSolicitudRepository tipoSolicitudRepository, UsuarioRepository UsuarioRepository) {
        this.tipoSolicitudRepository = tipoSolicitudRepository;
        this.usuarioRepository = UsuarioRepository;
    }

    @Override
    public TipoSolicitudResponse registrarTipoSolicitud(TipoSolicitudRequest request) {

        if (request.getUsuarioid() == null || request.getUsuarioid() <= 0){
            throw new IllegalArgumentException("El ID del usuario es obligatorio y debe ser positivo");
        } 
        if (request.getNombre() == null || request.getNombre().trim().isEmpty()){
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (request.getDescripcion() == null || request.getDescripcion().trim().isEmpty()){
            throw new IllegalArgumentException("La descripción es obligatoria");
        } 
        if (request.getTiempoEstimadoDias() <= 0){
            throw new IllegalArgumentException("El tiempo estimado debe ser mayor a 0");
        }
            
        Usuario usuario = usuarioRepository.findById(request.getUsuarioid());
        if (usuario == null)
            throw new IllegalArgumentException("Usuario no encontrado con ID: " + request.getUsuarioid());

        if (tipoSolicitudRepository.existsByNombre(request.getNombre()))
            throw new IllegalArgumentException("Ya existe un tipo de solicitud con el nombre: " + request.getNombre());

        if (!usuario.esFuncionario())
            throw new IllegalArgumentException("Solo los funcionarios pueden registrar tipos de solicitud");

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
