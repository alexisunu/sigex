package com.sigex.sigex.domain.model;

public class Usuario {

    private Long id;
    private String nombre;
    private String correo;
    private TipoRol rol;

    public Usuario(){}

    public Usuario(Long id, String nombre, String correo, TipoRol rol) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.rol = rol;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public TipoRol getRol() {
        return rol;
    }

    public void setRol(TipoRol rol) {
        this.rol = rol;
    }

    public boolean esFuncionario(){
        return this.rol.getNombre().equalsIgnoreCase("FUNCIONARIOS");
    }


}
