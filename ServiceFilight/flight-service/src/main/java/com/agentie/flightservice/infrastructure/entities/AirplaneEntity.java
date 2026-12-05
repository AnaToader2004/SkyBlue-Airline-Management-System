package com.agentie.flightservice.infrastructure.entities;

import com.agentie.flightservice.domain.Airplane;

import jakarta.persistence.*;

@Entity
@Table(name = "Avion")
public class AirplaneEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "avionId")
    private int id;

    @Column(name = "model")
    private String model;

    @Column(name = "numarTotalLocuri")
    private int numarTotalLocuri;

    public AirplaneEntity() {
        id = 0;
        model = "";
        numarTotalLocuri = 0;
    }

    public AirplaneEntity(
            int id,
            String model,
            int numarTotalLocuri
    ) {
        this.id = id;
        this.model = model;
        this.numarTotalLocuri = numarTotalLocuri;
    }

    public AirplaneEntity(Airplane airplane) {
        this.id = airplane.getId();
        this.model = airplane.getModel();
        this.numarTotalLocuri = airplane.getNumarTotalLocuri();
    }

    public Airplane toAirplane() {
        return new Airplane(
                id,
                model,
                numarTotalLocuri
        );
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