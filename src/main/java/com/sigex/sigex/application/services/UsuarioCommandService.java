package com.sigex.sigex.application.services;

import org.springframework.stereotype.Service;

import com.sigex.sigex.application.ports.in.RegistrarUsuarioUseCase;
import com.sigex.sigex.application.ports.out.TipoRolRepository;
import com.sigex.sigex.application.ports.out.UsuarioRepository;
import com.sigex.sigex.domain.model.TipoRol;
import com.sigex.sigex.domain.model.Usuario;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.UsuarioRequest;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.UsuarioResponse;

@Service
public class UsuarioCommandService implements RegistrarUsuarioUseCase{

    private final UsuarioRepository usuarioRepository;
    private final TipoRolRepository tipoRolRepository;

    public UsuarioCommandService(UsuarioRepository usuarioRepository, TipoRolRepository tipoRolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.tipoRolRepository = tipoRolRepository;
    }

    @Override
    public UsuarioResponse registrarUsuario(UsuarioRequest request){

        if (request.getUsuarioIdCreador() == null || request.getUsuarioIdCreador() <= 0){
            throw new IllegalArgumentException("El ID del usuario creador es obligatorio y debe ser positivo");
        }
        if (request.getNombre() == null || request.getNombre().trim().isEmpty()){
            throw new IllegalArgumentException("El nombre es obligatorio");
        }  
        if (request.getCorreo() == null || request.getCorreo().trim().isEmpty()){
            throw new IllegalArgumentException("El correo es obligatorio");
        }
        if (request.getRol() == null || request.getRol() <= 0){
            throw new IllegalArgumentException("El rol es obligatorio y debe ser positivo");
        }

        Usuario usercreator = usuarioRepository.findById(request.getUsuarioIdCreador());
        if (usercreator == null){
            throw new IllegalArgumentException("Usuario creador no encontrado con ID: " + request.getUsuarioIdCreador());
        }
        
        if (usuarioRepository.existsByCorreo(request.getCorreo())){
            throw new IllegalArgumentException("Ya existe un usuario con el correo: " + request.getCorreo());
        }

        TipoRol rol = tipoRolRepository.findById(request.getRol());
        if (rol == null){
            throw new IllegalArgumentException("Rol no encontrado con ID: " + request.getRol());
        }

        if (!usercreator.esFuncionario()){
            throw new IllegalArgumentException("Solo los funcionarios pueden registrar usuarios");
        }
            

        Usuario user = new Usuario();
        user.setNombre(request.getNombre());
        user.setCorreo(request.getCorreo());
        user.setRol(rol);

        Usuario guardado = usuarioRepository.save(user);


        return new UsuarioResponse(guardado.getId(), guardado.getNombre(), guardado.getCorreo(), guardado.getRol().getNombre());
    }


  


}
