package com.sigex.sigex.infrastructure.adapter.out;



import org.springframework.stereotype.Component;

import com.sigex.sigex.application.ports.out.TipoSolicitudRepository;
import com.sigex.sigex.domain.model.TipoSolicitud;
import com.sigex.sigex.infrastructure.adapter.out.Entity.TipoSolicitudEntity;
import com.sigex.sigex.infrastructure.adapter.out.jpa.JpaTipoSolicitudRepository;


@Component
public class TipoSolicitudRepositoryImpl implements TipoSolicitudRepository{

    private final JpaTipoSolicitudRepository jpaTipoSolicitudRepository;

    public TipoSolicitudRepositoryImpl(JpaTipoSolicitudRepository jpaTipoSolicitudRepository) {
        this.jpaTipoSolicitudRepository = jpaTipoSolicitudRepository;
    }

    @Override
    public TipoSolicitud save(TipoSolicitud tipoSolicitud) {
    
        TipoSolicitudEntity entity = new TipoSolicitudEntity();
        entity.setNombre(tipoSolicitud.getNombre());
        entity.setDescripcion(tipoSolicitud.getDescripcion());
        entity.setTiempoEstimadoDias(tipoSolicitud.getTiempoEstimadoDias());

        TipoSolicitudEntity guardado = jpaTipoSolicitudRepository.save(entity);

        return mapToDomain(guardado);
    }

    @Override
    public boolean existsByNombre(String nombre) {
        return jpaTipoSolicitudRepository.existsByNombre(nombre);
    }


    @Override
    public TipoSolicitud findById(Long id){
        return mapToDomain(jpaTipoSolicitudRepository.findById(id).orElse(null));
    }


    private TipoSolicitud mapToDomain(TipoSolicitudEntity entity) {

        if(entity == null){
            return null;
        }

        TipoSolicitud tipoSolicitud = new TipoSolicitud();
        tipoSolicitud.setId(entity.getId());
        tipoSolicitud.setNombre(entity.getNombre());
        tipoSolicitud.setDescripcion(entity.getDescripcion());
        tipoSolicitud.setTiempoEstimadoDias(entity.getTiempoEstimadoDias());
        return tipoSolicitud;
    }






}
