package com.sigex.sigex.infrastructure.adapter.in;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sigex.sigex.application.dto.UsuarioRequest;
import com.sigex.sigex.application.dto.UsuarioResponse;
import com.sigex.sigex.application.ports.in.RegistrarUsuarioUseCase;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final RegistrarUsuarioUseCase registrarUsuarioUseCase;

    public UsuarioController(RegistrarUsuarioUseCase registrarUsuarioUseCase) {
        this.registrarUsuarioUseCase = registrarUsuarioUseCase;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> registrarUsuario(@RequestBody UsuarioRequest request){
        UsuarioResponse response = registrarUsuarioUseCase.registrarUsuario(request);
        if (response == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
}
