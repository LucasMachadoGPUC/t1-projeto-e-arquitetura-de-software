package br.pucrs.lucasmachadog.demo.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateSaleRequest(
    @NotBlank String number,
    @NotNull Long clientCode,
    @NotBlank String robotId
) {}
