package br.pucrs.lucasmachadog.demo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Robot {

    @Id
    private String id;
    private String model;
    private double valueUsd;
    private double autonomyKm;
    private double loadKg;
    private double maxTempC;

    @Enumerated(EnumType.STRING)
    private RobotStatus status;

    private LocalDate registeredAt;
    private LocalDate soldAt;

    public Robot() {
    }

    public Robot(String id, String model, double valueUsd, double autonomyKm, double loadKg, double maxTempC) {
        this.id = id;
        this.model = model;
        this.valueUsd = valueUsd;
        this.autonomyKm = autonomyKm;
        this.loadKg = loadKg;
        this.maxTempC = maxTempC;
        this.status = RobotStatus.AVAILABLE;
        this.registeredAt = LocalDate.now();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getValueUsd() {
        return valueUsd;
    }

    public void setValueUsd(double valueUsd) {
        this.valueUsd = valueUsd;
    }

    public double getAutonomyKm() {
        return autonomyKm;
    }

    public void setAutonomyKm(double autonomyKm) {
        this.autonomyKm = autonomyKm;
    }

    public double getLoadKg() {
        return loadKg;
    }

    public void setLoadKg(double loadKg) {
        this.loadKg = loadKg;
    }

    public double getMaxTempC() {
        return maxTempC;
    }

    public void setMaxTempC(double maxTempC) {
        this.maxTempC = maxTempC;
    }

    public RobotStatus getStatus() {
        return status;
    }

    public void setStatus(RobotStatus status) {
        this.status = status;
    }

    public LocalDate getRegisteredAt() {
        return registeredAt;
    }

    public void setRegisteredAt(LocalDate registeredAt) {
        this.registeredAt = registeredAt;
    }

    public LocalDate getSoldAt() {
        return soldAt;
    }

    public void setSoldAt(LocalDate soldAt) {
        this.soldAt = soldAt;
    }
}
