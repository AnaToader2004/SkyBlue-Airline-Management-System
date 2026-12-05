package com.agentie.flightservice.infrastructure.entities;

import com.agentie.flightservice.domain.Airport;

import jakarta.persistence.*;

@Entity
@Table(name = "Aeroport")
public class AirportEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "aeroportId")
    private int id;

    @Column(name = "nume")
    private String nume;

    @Column(name = "oras")
    private String oras;

    @Column(name = "codIata")
    private String codIata;

    public AirportEntity() {
        id = 0;
        nume = "";
        oras = "";
        codIata = "";
    }

    public AirportEntity(
            int id,
            String nume,
            String oras,
            String codIata
    ) {
        this.id = id;
        this.nume = nume;
        this.oras = oras;
        this.codIata = codIata;
    }

    public AirportEntity(Airport airport) {
        this.id = airport.getId();
        this.nume = airport.getNume();
        this.oras = airport.getOras();
        this.codIata = airport.getCodIata();
    }

    public Airport toAirport() {
        return new Airport(
                id,
                nume,
                oras,
                codIata
        );
    }

    public int getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public String getOras() {
        return oras;
    }

    public String getCodIata() {
        return codIata;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public void setOras(String oras) {
        this.oras = oras;
    }

    public void setCodIata(String codIata) {
        this.codIata = codIata;
    }
}