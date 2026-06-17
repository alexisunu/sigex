package com.sigex.sigex.infrastructure.adapter.out;


import org.springframework.stereotype.Component;

import com.sigex.sigex.application.ports.out.UsuarioRepository;
import com.sigex.sigex.domain.model.TipoRol;
import com.sigex.sigex.domain.model.Usuario;
import com.sigex.sigex.infrastructure.adapter.out.Entity.TipoRolEntity;
import com.sigex.sigex.infrastructure.adapter.out.Entity.UsuarioEntity;
import com.sigex.sigex.infrastructure.adapter.out.jpa.JpaUsuarioRepository;

@Component
public class UsuarioReposirotyImpl  implements UsuarioRepository {

    private final JpaUsuarioRepository jpaUsuarioRepository;

    public UsuarioReposirotyImpl(JpaUsuarioRepository jpaUsuarioRepository) {
        this.jpaUsuarioRepository = jpaUsuarioRepository;
    }

    @Override
    public Usuario save(Usuario usuario) {

        TipoRolEntity rol = new TipoRolEntity();
        rol.setId(usuario.getRol().getId());
        rol.setNombre(usuario.getRol().getNombre());

        UsuarioEntity entity = new UsuarioEntity();
        entity.setNombre(usuario.getNombre());
        entity.setCorreo(usuario.getCorreo());
        entity.setRol(rol);

        return mapToDomain(jpaUsuarioRepository.save(entity));
    }

    @Override
    public boolean existsByCorreo(String correo) {
        return jpaUsuarioRepository.existsByCorreo(correo);
    }

    @Override
    public Usuario findById(Long id) {
        return mapToDomain(jpaUsuarioRepository.findById(id).orElse(null));
    }

    private Usuario mapToDomain(UsuarioEntity entity) {

        if(entity == null){
            return null;
        }
        
        TipoRol rol = new TipoRol();
        rol.setId(entity.getRol().getId());
        rol.setNombre(entity.getRol().getNombre());

        Usuario usuario = new Usuario();
        usuario.setId(entity.getId());
        usuario.setNombre(entity.getNombre());
        usuario.setCorreo(entity.getCorreo());
        usuario.setRol(rol);
        return usuario;
    }



}
