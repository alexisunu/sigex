package com.sigex.sigex.infrastructure.adapter.in.rest.dto;

public class CambiarEstadoRequest {
    private Long funcionarioId;
    private String nuevoEstado;

    
    public Long getFuncionarioId() {
        return funcionarioId;
    }
    public void setFuncionarioId(Long funcionarioId) {
        this.funcionarioId = funcionarioId;
    }
    public String getNuevoEstado() {
        return nuevoEstado;
    }
    public void setNuevoEstado(String nuevoEstado) {
        this.nuevoEstado = nuevoEstado;
    }

    
}
