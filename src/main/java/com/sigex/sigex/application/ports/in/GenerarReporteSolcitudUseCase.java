package com.sigex.sigex.application.ports.in;

import java.util.List;

import com.sigex.sigex.infrastructure.adapter.in.rest.dto.ReporteResponse;

public interface GenerarReporteSolcitudUseCase {
    List<ReporteResponse> generar(Long funcionario);
}
