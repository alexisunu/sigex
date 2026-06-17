package com.sigex.sigex.infrastructure.adapter.out.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sigex.sigex.infrastructure.adapter.out.Entity.NotificacionEntity;

public interface JpaNotificacionRepository extends JpaRepository<NotificacionEntity, Long> {
    
}
