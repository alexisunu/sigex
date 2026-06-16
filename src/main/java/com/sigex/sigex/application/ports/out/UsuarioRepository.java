package com.sigex.sigex.application.ports.out;

import com.sigex.sigex.domain.model.Usuario;


public interface UsuarioRepository {
    Usuario save(Usuario usuario);
    boolean existsByCorreo(String correo);
    Usuario findById(Long id);
}
