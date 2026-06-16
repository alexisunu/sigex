package com.sigex.sigex.infrastructure.adapter.out.Entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class UsuarioEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name= "nombre", nullable = false)
    private String nombre;

    @Column(name= "correo", nullable = false)
    private String correo;

    @ManyToOne
    @JoinColumn(name= "rol", nullable = false)
    private TipoRolEntity rol;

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

    public TipoRolEntity getRol() {
        return rol;
    }

    public void setRol(TipoRolEntity rol) {
        this.rol = rol;
    }
}