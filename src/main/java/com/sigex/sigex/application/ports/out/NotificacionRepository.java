package com.sigex.sigex.application.ports.out;

import com.sigex.sigex.domain.model.Notificacion;

public interface NotificacionRepository {
    
    Notificacion save(Notificacion notificacion);
}
