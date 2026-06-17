package com.sigex.sigex.application.ports.in;

import com.sigex.sigex.infrastructure.adapter.in.rest.dto.UsuarioRequest;
import com.sigex.sigex.infrastructure.adapter.in.rest.dto.UsuarioResponse;

public interface RegistrarUsuarioUseCase {

    UsuarioResponse registrarUsuario(UsuarioRequest request);

}
