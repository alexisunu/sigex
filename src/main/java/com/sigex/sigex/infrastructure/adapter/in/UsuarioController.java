package com.sigex.sigex.infrastructure.adapter.in;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sigex.sigex.application.ports.in.RegistrarUsuarioUseCase;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.UsuarioRequest;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.UsuarioResponse;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final RegistrarUsuarioUseCase registrarUsuarioUseCase;

    public UsuarioController(RegistrarUsuarioUseCase registrarUsuarioUseCase) {
        this.registrarUsuarioUseCase = registrarUsuarioUseCase;
    }

    @PostMapping
    public ResponseEntity<?> registrarUsuario(@RequestBody UsuarioRequest request){
        try{
            UsuarioResponse response = registrarUsuarioUseCase.registrarUsuario(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }
    
}
