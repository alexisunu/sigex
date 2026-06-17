package com.sigex.sigex.infrastructure.adapter.out;

import org.springframework.stereotype.Component;

import com.sigex.sigex.application.ports.out.NotificacionRepository;
import com.sigex.sigex.domain.model.Notificacion;
import com.sigex.sigex.infrastructure.adapter.out.Entity.NotificacionEntity;
import com.sigex.sigex.infrastructure.adapter.out.Entity.SolicitudEntity;
import com.sigex.sigex.infrastructure.adapter.out.jpa.JpaNotificacionRepository;
import com.sigex.sigex.infrastructure.adapter.out.jpa.JpaSolicitudRepository;


@Component
public class NotificacionRepositoryImpl implements NotificacionRepository {

    private final JpaNotificacionRepository jpaNotificacionRepository;
    private final JpaSolicitudRepository jpaSolicitudRepository;

    

    public NotificacionRepositoryImpl(JpaNotificacionRepository jpaNotificacionRepository,
            JpaSolicitudRepository jpaSolicitudRepository) {
        this.jpaNotificacionRepository = jpaNotificacionRepository;
        this.jpaSolicitudRepository = jpaSolicitudRepository;
    }



    @Override
    public Notificacion save(Notificacion notificacion) {

        NotificacionEntity entity = new NotificacionEntity();

        SolicitudEntity solicitudEntity = jpaSolicitudRepository
            .findById(notificacion.getSolicitud().getId())
            .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));

        entity.setSolicitud(solicitudEntity);
        entity.setMensaje(notificacion.getMensaje());
        entity.setFecha(notificacion.getFecha());
        entity.setEstadoSolicitud(notificacion.getEstadoSolicitud());

        jpaNotificacionRepository.save(entity);
        return notificacion;
    }

}
