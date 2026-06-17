package com.sigex.sigex.domain.model;

public class TipoRol {

    private Long id;
    private String nombre;

    public TipoRol() {
    }

    

    public TipoRol(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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

}
