package com.sigex.sigex.infrastructure.adapter.out.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sigex.sigex.infrastructure.adapter.out.Entity.UsuarioEntity;

public interface JpaUsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
    boolean existsByCorreo(String correo);
}
