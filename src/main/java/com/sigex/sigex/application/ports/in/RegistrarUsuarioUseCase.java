package com.sigex.sigex.application.ports.in;

import com.sigex.sigex.application.dto.UsuarioRequest;
import com.sigex.sigex.application.dto.UsuarioResponse;

public interface RegistrarUsuarioUseCase {

    UsuarioResponse registrarUsuario(UsuarioRequest request);

}
