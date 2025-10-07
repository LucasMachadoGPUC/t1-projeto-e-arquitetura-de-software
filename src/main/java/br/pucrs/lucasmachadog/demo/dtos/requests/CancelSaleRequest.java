package br.pucrs.lucasmachadog.demo.dtos.requests;

import jakarta.validation.constraints.NotBlank;

public record CancelSaleRequest(
    @NotBlank String numero
) {}
