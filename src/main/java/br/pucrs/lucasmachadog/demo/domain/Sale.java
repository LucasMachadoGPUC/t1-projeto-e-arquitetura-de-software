package br.pucrs.lucasmachadog.demo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;

@Entity
public class Sale {

    @Id
    private String number;
    private LocalDate date;
    private double finalValueUsd;

    @ManyToOne(optional = false)
    private Client client;

    @ManyToOne(optional = false)
    private Robot robot;

    public Sale() {
    }

    public Sale(String number, LocalDate date, double finalValueUsd, Client client, Robot robot) {
        this.number = number;
        this.date = date;
        this.finalValueUsd = finalValueUsd;
        this.client = client;
        this.robot = robot;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getFinalValueUsd() {
        return finalValueUsd;
    }

    public void setFinalValueUsd(double finalValueUsd) {
        this.finalValueUsd = finalValueUsd;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Robot getRobot() {
        return robot;
    }

    public void setRobot(Robot robot) {
        this.robot = robot;
    }
}

