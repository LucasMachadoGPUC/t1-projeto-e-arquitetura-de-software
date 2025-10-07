package br.pucrs.lucasmachadog.demo.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CreateRobotMetricRequest(
    @NotBlank String id,
    @NotBlank String model,
    @Positive double valueUsd,
    @Positive double autonomyKm,
    @Positive double loadKg,
    @Positive double maxTempC
) {}
