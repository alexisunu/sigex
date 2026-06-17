package com.sigex.sigex.infrastructure.adapter.in.rest.dto;

import java.time.LocalDateTime;

public class SolicitudResponse {
    
    private Long id;
    private String usuarioNombre;
    private String  tipoSolicitudNombre;
    private String descripcion;
    private LocalDateTime fechaCreacion;
    private String estadoNombre;

    public SolicitudResponse(Long id, String usuarioNombre, String tipoSolicitudNombre, String descripcion,
            LocalDateTime fechaCreacion, String estadoNombre) {
        this.id = id;
        this.usuarioNombre = usuarioNombre;
        this.tipoSolicitudNombre = tipoSolicitudNombre;
        this.descripcion = descripcion;
        this.fechaCreacion = fechaCreacion;
        this.estadoNombre = estadoNombre;
    }

    public Long getId() {
        return id;
    }

    public String getUsuarioNombre() {
        return usuarioNombre;
    }

    public String getTipoSolicitudNombre() {
        return tipoSolicitudNombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public String getEstadoNombre() {
        return estadoNombre;
    }
    
    


}
