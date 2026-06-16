package com.sigex.sigex.infrastructure.adapter.out.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sigex.sigex.infrastructure.adapter.out.Entity.TipoSolicitudEntity;

public interface JpaTipoSolicitudRepository extends JpaRepository<TipoSolicitudEntity, Long> {
    boolean existsByNombre(String nombre);
    
}
