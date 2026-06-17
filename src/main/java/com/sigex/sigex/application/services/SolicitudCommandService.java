package com.sigex.sigex.application.services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.sigex.sigex.application.ports.in.CambiarEstadoSolicitudUseCase;
import com.sigex.sigex.application.ports.in.CrearSolicitudUseCase;
import com.sigex.sigex.application.ports.out.EstadoSolicitudRepository;
import com.sigex.sigex.application.ports.out.SolicitudRepository;
import com.sigex.sigex.application.ports.out.TipoSolicitudRepository;
import com.sigex.sigex.application.ports.out.UsuarioRepository;
import com.sigex.sigex.domain.model.EstadoSolicitud;
import com.sigex.sigex.domain.model.Solicitud;
import com.sigex.sigex.domain.model.TipoSolicitud;
import com.sigex.sigex.domain.model.Usuario;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.SolicitudRequest;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.SolicitudResponse;

@Service
public class SolicitudCommandService implements CrearSolicitudUseCase, CambiarEstadoSolicitudUseCase {

    private final UsuarioRepository usuarioRepository;
    private final NotificacionObserver notificacionObserver;
    private final TipoSolicitudRepository tipoSolicitudRepository;
    private final SolicitudRepository solicitudRepository;
    private final EstadoSolicitudRepository estadoSolicitudRepository;

    

    public SolicitudCommandService(UsuarioRepository usuarioRepository, NotificacionObserver notificacionObserver,
            TipoSolicitudRepository tipoSolicitudRepository, SolicitudRepository solicitudRepository,
            EstadoSolicitudRepository estadoSolicitudRepository) {
        this.usuarioRepository = usuarioRepository;
        this.notificacionObserver = notificacionObserver;
        this.tipoSolicitudRepository = tipoSolicitudRepository;
        this.solicitudRepository = solicitudRepository;
        this.estadoSolicitudRepository = estadoSolicitudRepository;
    }

    @Override
    public SolicitudResponse crearSolicitud(SolicitudRequest request) {

        if (request.getUsuarioId() == null || request.getUsuarioId() <= 0) {
            throw new IllegalArgumentException("El ID de usuario es obligatorio y debe ser un número positivo.");
        }
    
        if (request.getTipoSolicitudId() == null || request.getTipoSolicitudId() <= 0) {
            throw new IllegalArgumentException("El ID de tipo de solicitud es obligatorio y debe ser un número positivo.");
        }
    
        if (request.getDescripcion() == null || request.getDescripcion().trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción es obligatoria y no puede estar vacía.");
        }   

        Usuario user = usuarioRepository.findById(request.getUsuarioId());
        TipoSolicitud tipoSolicitud = tipoSolicitudRepository.findById(request.getTipoSolicitudId());
        EstadoSolicitud estado = estadoSolicitudRepository.findById((long) 1);

        if (user == null) {
            throw new IllegalArgumentException("Usuario no encontrado con ID: " + request.getUsuarioId());
        }
        if (tipoSolicitud == null) {
            throw new IllegalArgumentException("Tipo de solicitud no encontrado con ID: " + request.getTipoSolicitudId());
        }

        Solicitud solicitudNueva = new Solicitud();
        solicitudNueva.setUsuario(user);
        solicitudNueva.setDescripcion(request.getDescripcion());
        solicitudNueva.setEstado(estado);
        solicitudNueva.setFechaCreacion(LocalDateTime.now());
        solicitudNueva.setTipoSolicitud(tipoSolicitud);
        solicitudNueva.agregarObserver(notificacionObserver);

        Solicitud guardado = solicitudRepository.save(solicitudNueva);

        notificacionObserver.estadoCambiado(guardado);
        
        
        return new SolicitudResponse(
                    guardado.getId(), 
                    guardado.getUsuario().getNombre(), 
                    guardado.getTipoSolicitud().getNombre(), 
                    guardado.getDescripcion(), 
                    guardado.getFechaCreacion(),
                    guardado.getEstado().getNombre());

                    
    }

    @Override
    public SolicitudResponse cambiarEstado(Long solicitudId, Long funcionarioId, String nuevoEstado){

        if(funcionarioId == null || funcionarioId <= 0){
            throw new IllegalArgumentException("El ID del funcionario es obligatorio y debe ser positivo");
        }
        if (solicitudId == null || solicitudId <= 0){
            throw new IllegalArgumentException("El ID de la solicitud es obligatorio y debe ser positivo");
        }
        if (nuevoEstado == null || nuevoEstado.trim().isEmpty()){
            throw new IllegalArgumentException("El nuevo estado es obligatorio");
        }
        

        Usuario user = usuarioRepository.findById(funcionarioId);
        if (user == null){
            throw new IllegalArgumentException("Usuario no encontrado con ID: " + funcionarioId);
        }
        Solicitud solicitud = solicitudRepository.findById(solicitudId);
        if (solicitud == null){
            throw new IllegalArgumentException("Solicitud no encontrada con ID: " + solicitudId);
        }
        EstadoSolicitud estado = estadoSolicitudRepository.findByNombre(nuevoEstado);
        if (estado == null){
            throw new IllegalArgumentException("Estado no encontrado: " + nuevoEstado);
        }

        if(!user.esFuncionario()){
            throw new IllegalArgumentException("Solo los funcionarios pueden cambiar el estado");
        }

        solicitud.agregarObserver(notificacionObserver);
        if(!solicitud.cambiarEstado(estado)){
            throw new IllegalArgumentException("No se puede cambiar de " + solicitud.getEstado().getNombre() + " a " + nuevoEstado);
        };

        Solicitud guardada = solicitudRepository.save(solicitud);

        return new SolicitudResponse(
                    guardada.getId(),
                    guardada.getUsuario().getNombre(),
                    guardada.getTipoSolicitud().getNombre(),
                    guardada.getDescripcion(),
                    guardada.getFechaCreacion(),
                    guardada.getEstado().getNombre()
                    );

    }
    
}
