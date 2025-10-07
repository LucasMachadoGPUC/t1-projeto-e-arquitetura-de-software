package br.pucrs.lucasmachadog.demo.service;

import org.springframework.stereotype.Service;

@Service
public class UnitConversionService {

    private static final double MILES_TO_KM = 1.609344;
    private static final double LB_TO_KG = 0.45359237;

    public double milesToKm(double miles) {
        return miles * MILES_TO_KM;
    }

    public double lbToKg(double lb) {
        return lb * LB_TO_KG;
    }

    public double fToC(double f) {
        return (f - 32.0) * (5.0 / 9.0);
    }
}
