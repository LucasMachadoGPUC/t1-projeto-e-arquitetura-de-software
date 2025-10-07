package br.pucrs.lucasmachadog.demo.dtos;

import br.pucrs.lucasmachadog.demo.domain.Sale;
import java.time.LocalDate;

public record SaleDTO(String number, LocalDate date, Long clientCode, String robotId, double finalValueUsd) {
    public static SaleDTO from(Sale s) {
        return new SaleDTO(
            s.getNumber(),
            s.getDate(),
            s.getClient().getCode(),
            s.getRobot().getId(),
            s.getFinalValueUsd()
        );
    }
}
