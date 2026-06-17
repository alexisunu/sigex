package com.sigex.sigex.application.services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.sigex.sigex.application.ports.out.NotificacionRepository;
import com.sigex.sigex.domain.model.Notificacion;
import com.sigex.sigex.domain.model.Solicitud;
import com.sigex.sigex.domain.model.SolicitudObserver;

@Service
public class NotificacionObserver implements SolicitudObserver{

    private final NotificacionRepository notificacionRepository;

    

    public NotificacionObserver(NotificacionRepository notificacionRepository) {
        this.notificacionRepository = notificacionRepository;
    }



    @Override
    public void estadoCambiado(Solicitud solicitud) {
        Notificacion notificacion = new Notificacion();
        
        notificacion.setSolicitud(solicitud);
        notificacion.setFecha(LocalDateTime.now());
        notificacion.setMensaje("La solicitud #" + solicitud.getId() + " cambió a estado: " + solicitud.getEstado().getNombre());
        notificacion.setEstadoSolicitud(solicitud.getEstado().getNombre());

        notificacionRepository.save(notificacion);
        System.out.println("Notificacion Enviada");
    }
    
}
