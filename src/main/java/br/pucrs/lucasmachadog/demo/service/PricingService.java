package br.pucrs.lucasmachadog.demo.service;

import org.springframework.stereotype.Service;

@Service
public class PricingService {

    public double computeFinalUsd(double robotBaseValueUsd, double autonomyKm, double loadKg, double maxTempC) {
        double total = robotBaseValueUsd + autonomyKm * 1.0 + loadKg * 1.0 + maxTempC * 0.5;
        if (total > 1000.0) {
            total *= 0.95; // 5% de desconto
        }
        return Math.round(total * 100.0) / 100.0;
    }
}
