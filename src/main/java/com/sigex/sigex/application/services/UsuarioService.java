package com.sigex.sigex.application.services;

import org.springframework.stereotype.Service;

import com.sigex.sigex.application.dto.UsuarioRequest;
import com.sigex.sigex.application.dto.UsuarioResponse;
import com.sigex.sigex.application.ports.in.RegistrarUsuarioUseCase;
import com.sigex.sigex.application.ports.out.TipoRolRepository;
import com.sigex.sigex.application.ports.out.UsuarioRepository;
import com.sigex.sigex.domain.model.TipoRol;
import com.sigex.sigex.domain.model.Usuario;

@Service
public class UsuarioService implements RegistrarUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final TipoRolRepository tipoRolRepository;

    public UsuarioService(UsuarioRepository usuarioRepository, TipoRolRepository tipoRolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.tipoRolRepository = tipoRolRepository;
    }

    @Override
    public UsuarioResponse registrarUsuario(UsuarioRequest request){

        Usuario usercreator = usuarioRepository.findById(request.getUsuarioIdCreador());

        if (usercreator == null || usercreator.getRol().getId() != 2 || usuarioRepository.existsByCorreo(request.getCorreo())) {
            return null;
        }

        TipoRol rol = tipoRolRepository.findById(request.getRol());

        Usuario user = new Usuario();
        user.setNombre(request.getNombre());
        user.setCorreo(request.getCorreo());
        user.setRol(rol);

        Usuario guardado = usuarioRepository.save(user);


        return new UsuarioResponse(guardado.getId(), guardado.getNombre(), guardado.getCorreo(), guardado.getRol().getNombre());
    }


}
