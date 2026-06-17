package com.sigex.sigex.infrastructure.adapter.out;

import org.springframework.stereotype.Component;

import com.sigex.sigex.application.ports.out.TipoRolRepository;
import com.sigex.sigex.domain.model.TipoRol;
import com.sigex.sigex.infrastructure.adapter.out.Entity.TipoRolEntity;
import com.sigex.sigex.infrastructure.adapter.out.jpa.JpaRolRepository;

@Component
public class RolRepositoryImpl implements TipoRolRepository{

    private final JpaRolRepository JpaRolRepository;
    
    public RolRepositoryImpl(JpaRolRepository jpaRolRepository) {
        JpaRolRepository = jpaRolRepository;
    }



    @Override
    public TipoRol findById(Long id){
        return mapToDomain(JpaRolRepository.findById(id).orElse(null));
    }

    private TipoRol mapToDomain (TipoRolEntity entity){

        if (entity  == null){
            return null;
        }

        TipoRol rol = new TipoRol();
        rol.setId(entity.getId());
        rol.setNombre(entity.getNombre());

        return rol;
    }

}
