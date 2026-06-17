package com.sigex.sigex.infrastructure.adapter.out;

import org.springframework.stereotype.Component;

import com.sigex.sigex.application.ports.out.EstadoSolicitudRepository;
import com.sigex.sigex.domain.model.EstadoSolicitud;
import com.sigex.sigex.infrastructure.adapter.out.Entity.EstadoSolicitudEntity;
import com.sigex.sigex.infrastructure.adapter.out.jpa.JpaEstadoSolicitudRepository;

@Component
public class EstadoSolicitudRepositoryImpl implements EstadoSolicitudRepository{

    private final JpaEstadoSolicitudRepository jpaEstadoSolicitudRepository;
    
    public EstadoSolicitudRepositoryImpl(JpaEstadoSolicitudRepository jpaEstadoSolicitudRepository) {
        this.jpaEstadoSolicitudRepository = jpaEstadoSolicitudRepository;
    }

    @Override
    public EstadoSolicitud findById(Long id) {
        return mapToDomain(jpaEstadoSolicitudRepository.findById(id).orElse(null));
    }

    private EstadoSolicitud mapToDomain(EstadoSolicitudEntity entity){
        if(entity == null){return null;}
        EstadoSolicitud estado = new EstadoSolicitud(entity.getId(), entity.getNombre());
        return estado;
    }

    @Override
    public EstadoSolicitud findByNombre(String nombre) {
        return mapToDomain(jpaEstadoSolicitudRepository.findByNombre(nombre));
    }


    
}
