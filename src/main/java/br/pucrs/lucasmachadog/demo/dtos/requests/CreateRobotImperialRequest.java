package br.pucrs.lucasmachadog.demo.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CreateRobotImperialRequest(
    @NotBlank String id,
    @NotBlank String model,
    @Positive double valueUsd,
    @Positive double autonomyMiles,
    @Positive double loadLb,
    @Positive double maxTempF
) {}
