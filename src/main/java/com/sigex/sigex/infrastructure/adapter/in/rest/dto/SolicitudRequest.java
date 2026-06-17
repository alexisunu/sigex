package com.sigex.sigex.infrastructure.adapter.in.rest.dto;

public class SolicitudRequest {

    private Long usuarioId;
    private Long tipoSolicitudId;
    private String descripcion;

    
    public Long getUsuarioId() {
        return usuarioId;
    }
    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
    public Long getTipoSolicitudId() {
        return tipoSolicitudId;
    }
    public void setTipoSolicitudId(Long tipoSolicitudId) {
        this.tipoSolicitudId = tipoSolicitudId;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    
    
}
