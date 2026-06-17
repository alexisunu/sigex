package com.sigex.sigex.infrastructure.adapter.in.rest.dto;

import java.time.LocalDateTime;

public class ReporteResponse {

    private Long solicitudId;
    private String descripcion;
    private LocalDateTime fechaCreacion;
   
    private String nombreUsuario;
    private String correoUsuario;
    private String rolUsuario;
   
    private String tipoSolicitud;
    private String descripcionTipo;
    private int tiempoEstimadoDias;
    
    private String estado;

    
    private ReporteResponse() {}

    

    public Long getSolicitudId() {
        return solicitudId;
    }



    public String getDescripcion() {
        return descripcion;
    }



    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }



    public String getNombreUsuario() {
        return nombreUsuario;
    }



    public String getCorreoUsuario() {
        return correoUsuario;
    }



    public String getRolUsuario() {
        return rolUsuario;
    }



    public String getTipoSolicitud() {
        return tipoSolicitud;
    }



    public String getDescripcionTipo() {
        return descripcionTipo;
    }



    public int getTiempoEstimadoDias() {
        return tiempoEstimadoDias;
    }



    public String getEstado() {
        return estado;
    }


    public static class Builder {
        private Long solicitudId;
        private String descripcion;
        private LocalDateTime fechaCreacion;
        private String nombreUsuario;
        private String correoUsuario;
        private String rolUsuario;
        private String tipoSolicitud;
        private String descripcionTipo;
        private int tiempoEstimadoDias;
        private String estado;

        public Builder solicitudId(Long solicitudId) {
            this.solicitudId = solicitudId;
            return this;
        }
        public Builder descripcion(String descripcion) {
            this.descripcion = descripcion;
            return this;
        }
        public Builder fechaCreacion(LocalDateTime fechaCreacion) {
            this.fechaCreacion = fechaCreacion;
            return this;
        }
        public Builder nombreUsuario(String nombreUsuario) {
            this.nombreUsuario = nombreUsuario;
            return this;
        }
        public Builder correoUsuario(String correoUsuario) {
            this.correoUsuario = correoUsuario;
            return this;
        }
        public Builder rolUsuario(String rolUsuario) {
            this.rolUsuario = rolUsuario;
            return this;
        }
        public Builder tipoSolicitud(String tipoSolicitud) {
            this.tipoSolicitud = tipoSolicitud;
            return this;
        }
        public Builder descripcionTipo(String descripcionTipo) {
            this.descripcionTipo = descripcionTipo;
            return this;
        }
        public Builder tiempoEstimadoDias(int tiempoEstimadoDias) {
            this.tiempoEstimadoDias = tiempoEstimadoDias;
            return this;
        }
        public Builder estado(String estado) {
            this.estado = estado;
            return this;
        }

        public ReporteResponse build() {
            ReporteResponse response = new ReporteResponse();
            response.solicitudId = this.solicitudId;
            response.descripcion = this.descripcion;
            response.fechaCreacion = this.fechaCreacion;
            response.nombreUsuario = this.nombreUsuario;
            response.correoUsuario = this.correoUsuario;
            response.rolUsuario = this.rolUsuario;
            response.tipoSolicitud = this.tipoSolicitud;
            response.descripcionTipo = this.descripcionTipo;
            response.tiempoEstimadoDias = this.tiempoEstimadoDias;
            response.estado = this.estado;
            return response;
        }
    }
}

