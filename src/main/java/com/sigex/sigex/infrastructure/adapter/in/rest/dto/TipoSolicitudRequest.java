package com.sigex.sigex.infrastructure.adapter.in.rest.dto;

public class TipoSolicitudRequest {
    

    private Long UsuarioId;
    
    private String nombre;
    private String descripcion;
    private int tiempoEstimadoDias;

    public TipoSolicitudRequest( Long UsuarioId, String nombre, String descripcion, int tiempoEstimadoDias) {

        this.UsuarioId = UsuarioId;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tiempoEstimadoDias = tiempoEstimadoDias;
    }

    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getTiempoEstimadoDias() {
        return tiempoEstimadoDias;
    }

    public void setTiempoEstimadoDias(int tiempoEstimadoDias) {
        this.tiempoEstimadoDias = tiempoEstimadoDias;
    }

    public Long getUsuarioid() {
        return UsuarioId;
    }

    public void setUsuarioid(Long usuarioid) {
        UsuarioId = usuarioid;
    }
}
