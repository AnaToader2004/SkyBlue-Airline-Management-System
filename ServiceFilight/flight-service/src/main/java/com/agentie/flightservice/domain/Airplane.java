package com.agentie.flightservice.domain;

public class Airplane {

    private int id;
    private String model;
    private int numarTotalLocuri;

    public Airplane() {
    }

    public Airplane(
            int id,
            String model,
            int numarTotalLocuri
    ) {
        this.id = id;
        this.model = model;
        this.numarTotalLocuri = numarTotalLocuri;
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public int getNumarTotalLocuri() {
        return numarTotalLocuri;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setNumarTotalLocuri(int numarTotalLocuri) {
        this.numarTotalLocuri = numarTotalLocuri;
    }
}