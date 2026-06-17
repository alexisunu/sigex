package com.sigex.sigex.domain.model;

import java.time.LocalDateTime;

public class Notificacion {
    
    private Solicitud solicitud;
    private String mensaje;
    private LocalDateTime fecha;
    private String estadoSolicitud;

    
    public Notificacion() {
    }

    public Notificacion(Solicitud solicitud, String mensaje, LocalDateTime fecha,
            String estadoSolicitud) {
        
        this.solicitud = solicitud;
        this.mensaje = mensaje;
        this.fecha = fecha;
        this.estadoSolicitud = estadoSolicitud;
    }

    public Solicitud getSolicitud() {
        return solicitud;
    }
    public void setSolicitud(Solicitud solicitud) {
        this.solicitud = solicitud;
    }
    public String getMensaje() {
        return mensaje;
    }
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    public LocalDateTime getFecha() {
        return fecha;
    }
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
    public String getEstadoSolicitud() {
        return estadoSolicitud;
    }
    public void setEstadoSolicitud(String estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    
}
