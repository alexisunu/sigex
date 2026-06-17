package com.sigex.sigex.infrastructure.adapter.out.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sigex.sigex.infrastructure.adapter.out.Entity.EstadoSolicitudEntity;


public interface JpaEstadoSolicitudRepository extends JpaRepository<EstadoSolicitudEntity, Long> {
    EstadoSolicitudEntity findByNombre(String nombre);
}
