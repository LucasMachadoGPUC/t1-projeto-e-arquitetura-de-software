package br.pucrs.lucasmachadog.demo.dtos.requests;

import jakarta.validation.constraints.Positive;

public record ValidateRobotRequest(
    @Positive double autonomia,
    @Positive double carga,
    @Positive double temperatura
) {}
