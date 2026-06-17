package com.sigex.sigex.infrastructure.adapter.out.jpa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sigex.sigex.infrastructure.adapter.out.Entity.EstadoSolicitudEntity;
import com.sigex.sigex.infrastructure.adapter.out.Entity.SolicitudEntity;

public interface JpaSolicitudRepository extends JpaRepository<SolicitudEntity, Long> {
    List<SolicitudEntity> findByEstado(EstadoSolicitudEntity estado);
}
