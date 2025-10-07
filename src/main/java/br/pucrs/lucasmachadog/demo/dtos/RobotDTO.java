package br.pucrs.lucasmachadog.demo.dtos;

import br.pucrs.lucasmachadog.demo.domain.Robot;
import br.pucrs.lucasmachadog.demo.domain.RobotStatus;

public record RobotDTO(String id, String model, double valueUsd,
                       double autonomyKm, double loadKg, double maxTempC,
                       RobotStatus status) {
    public static RobotDTO from(Robot r) {
        return new RobotDTO(
            r.getId(),
            r.getModel(),
            r.getValueUsd(),
            r.getAutonomyKm(),
            r.getLoadKg(),
            r.getMaxTempC(),
            r.getStatus()
        );
    }
}
