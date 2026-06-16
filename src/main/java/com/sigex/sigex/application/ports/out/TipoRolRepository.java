package com.sigex.sigex.application.ports.out;

import com.sigex.sigex.domain.model.TipoRol;

public interface TipoRolRepository {
    TipoRol findById (Long id);
}
