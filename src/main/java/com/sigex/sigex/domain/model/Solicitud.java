package com.sigex.sigex.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Solicitud {

    private Long id;
    private Usuario usuario;
    private TipoSolicitud tipoSolicitud;
    private String descripcion;
    private LocalDateTime fechaCreacion;
    private EstadoSolicitud estado;
    private List<SolicitudObserver> observers = new ArrayList<>();

    
    public Solicitud() {
    }


    public Solicitud(Long id, Usuario usuario, TipoSolicitud tipoSolicitud, String descripcion,
            LocalDateTime fechaCreacion, EstadoSolicitud estado) {
        this.id = id;
        this.usuario = usuario;
        this.tipoSolicitud = tipoSolicitud;
        this.descripcion = descripcion;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }

    public void agregarObserver(SolicitudObserver observer) {
        this.observers.add(observer);
    }

    public boolean cambiarEstado(EstadoSolicitud nuevoEstado) {

        if(!transicionValida(nuevoEstado)){
            return false;
        }
        this.estado = nuevoEstado;
        observers.forEach(o -> o.estadoCambiado(this));
        return true;
    }

    private boolean transicionValida(EstadoSolicitud nuevoEstado) {
        String actual = this.estado.getNombre().toUpperCase();
        String nuevo = nuevoEstado.getNombre().toUpperCase();

        switch (actual) {
            case "CREADA":
                return nuevo.equals("EN_REVISION");
            case "EN_REVISION":
                return nuevo.equals("APROBADA") || nuevo.equals("RECHAZADA");
            case "APROBADA":
            case "RECHAZADA":
                return nuevo.equals("CERRADA");
            case "CERRADA":
                return false;
            default:
                return false;
        }
    }

   

    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public Usuario getUsuario() {
        return usuario;
    }


    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }


    public TipoSolicitud getTipoSolicitud() {
        return tipoSolicitud;
    }


    public void setTipoSolicitud(TipoSolicitud tipoSolicitud) {
        this.tipoSolicitud = tipoSolicitud;
    }


    public String getDescripcion() {
        return descripcion;
    }


    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }


    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }


    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }


    public EstadoSolicitud getEstado() {
        return estado;
    }


    public void setEstado(EstadoSolicitud estado) {
        this.estado = estado;
    }


    public List<SolicitudObserver> getObservers() {
        return observers;
    }


    public void setObservers(List<SolicitudObserver> observers) {
        this.observers = observers;
    }


}
