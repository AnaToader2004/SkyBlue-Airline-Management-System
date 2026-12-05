package com.agentie.flightservice.domain;

public class Airport {

    private int id;
    private String nume;
    private String oras;
    private String codIata;

    public Airport() {
    }

    public Airport(int id, String nume, String oras, String codIata) {
        this.id = id;
        this.nume = nume;
        this.oras = oras;
        this.codIata = codIata;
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