package com.sigex.sigex.infrastructure.adapter.in.rest.dto;

public class UsuarioRequest {

    private Long UsuarioIdCreador;
    
    private String nombre;
    private String correo;
    private Long rol;
    
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public Long getRol() {
        return rol;
    }
    public void setRol(Long rol) {
        this.rol = rol;
    }
    public Long getUsuarioIdCreador() {
        return UsuarioIdCreador;
    }
    public void setUsuarioIdCreador(Long usuarioIdCreador) {
        UsuarioIdCreador = usuarioIdCreador;
    }

}
