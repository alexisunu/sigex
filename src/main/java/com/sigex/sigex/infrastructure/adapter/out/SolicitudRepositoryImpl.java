package com.sigex.sigex.infrastructure.adapter.out;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.sigex.sigex.application.ports.out.SolicitudRepository;
import com.sigex.sigex.domain.model.EstadoSolicitud;
import com.sigex.sigex.domain.model.Solicitud;
import com.sigex.sigex.domain.model.TipoRol;
import com.sigex.sigex.domain.model.TipoSolicitud;
import com.sigex.sigex.domain.model.Usuario;
import com.sigex.sigex.infrastructure.adapter.out.Entity.EstadoSolicitudEntity;
import com.sigex.sigex.infrastructure.adapter.out.Entity.SolicitudEntity;
import com.sigex.sigex.infrastructure.adapter.out.Entity.TipoSolicitudEntity;
import com.sigex.sigex.infrastructure.adapter.out.Entity.UsuarioEntity;
import com.sigex.sigex.infrastructure.adapter.out.jpa.JpaEstadoSolicitudRepository;
import com.sigex.sigex.infrastructure.adapter.out.jpa.JpaSolicitudRepository;
import com.sigex.sigex.infrastructure.adapter.out.jpa.JpaTipoSolicitudRepository;
import com.sigex.sigex.infrastructure.adapter.out.jpa.JpaUsuarioRepository;


@Component
public class SolicitudRepositoryImpl implements SolicitudRepository{

    private final JpaSolicitudRepository jpaSolicitudRepository;
    private final JpaUsuarioRepository jpaUsuarioRepository;
    private final JpaTipoSolicitudRepository jpaTipoSolicitudRepository;
    private final JpaEstadoSolicitudRepository jpaEstadoSolicitudRepository;

    public SolicitudRepositoryImpl(JpaSolicitudRepository jpaSolicitudRepository,
            JpaUsuarioRepository jpaUsuarioRepository, JpaTipoSolicitudRepository jpaTipoSolicitudRepository,
            JpaEstadoSolicitudRepository jpaEstadoSolicitudRepository) {
        this.jpaSolicitudRepository = jpaSolicitudRepository;
        this.jpaUsuarioRepository = jpaUsuarioRepository;
        this.jpaTipoSolicitudRepository = jpaTipoSolicitudRepository;
        this.jpaEstadoSolicitudRepository = jpaEstadoSolicitudRepository;
    }

    @Override
    public Solicitud save(Solicitud solicitud) {

        SolicitudEntity entity = mapToEntity(solicitud);
        return mapToDomain(jpaSolicitudRepository.save(entity));
        
    }

    @Override
    public Solicitud findById(Long id) {
        return mapToDomain(jpaSolicitudRepository.findById(id).orElse(null));
    }

    @Override
    public List<Solicitud> findByEstado(EstadoSolicitud estado) {

        EstadoSolicitudEntity entity = new EstadoSolicitudEntity();
        entity.setId(estado.getId());
        entity.setNombre(estado.getNombre());

        return jpaSolicitudRepository.findByEstado(entity).stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Solicitud> findAll() {
        return jpaSolicitudRepository.findAll().stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }


    private SolicitudEntity mapToEntity(Solicitud solicitud){

        if(solicitud == null){
            return null;
        }

        SolicitudEntity entity = new SolicitudEntity();
        entity.setId(solicitud.getId());
        entity.setDescripcion(solicitud.getDescripcion());
        entity.setFechaCreacion(solicitud.getFechaCreacion());

        UsuarioEntity user = jpaUsuarioRepository.findById(solicitud.getUsuario().getId()).orElse(null);
        TipoSolicitudEntity tp = jpaTipoSolicitudRepository.findById(solicitud.getTipoSolicitud().getId()).orElse(null);
        EstadoSolicitudEntity es = jpaEstadoSolicitudRepository.findById(solicitud.getEstado().getId()).orElse(null);

        entity.setUsuario(user);
        entity.setEstado(es);
        entity.setTipoSolicitud(tp);
        
        return entity;

    }

    private Solicitud mapToDomain(SolicitudEntity entity) {

        if(entity == null){
            return null;
        }

        TipoRol rol = new TipoRol (entity.getUsuario().getRol().getId(),entity.getUsuario().getRol().getNombre());

        Usuario usuario = new Usuario(
            entity.getUsuario().getId(),
            entity.getUsuario().getNombre(),
            entity.getUsuario().getCorreo(),
            rol
        );

        TipoSolicitud tipo = new TipoSolicitud(
            entity.getTipoSolicitud().getId(),
            entity.getTipoSolicitud().getNombre(),
            entity.getTipoSolicitud().getDescripcion(),
            entity.getTipoSolicitud().getTiempoEstimadoDias()
        );

        EstadoSolicitud estado = new EstadoSolicitud(entity.getEstado().getId(), entity.getEstado().getNombre());
        return new Solicitud(
            entity.getId(),
            usuario,
            tipo,
            entity.getDescripcion(),
            entity.getFechaCreacion(),
            estado
        );
    }

    

    


}
