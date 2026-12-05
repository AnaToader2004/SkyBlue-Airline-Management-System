package com.agentie.statisticsexportservice.infrastructure.statistics.dto;

public class FlightDTO {

    private int id;

    private String numarZbor;

    private String aeroportPlecare;

    private String aeroportSosire;

    private int locuriDisponibile;

    private int numarTotalLocuri;

    private double pret;

    public FlightDTO() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumarZbor() {
        return numarZbor;
    }

    public void setNumarZbor(
            String numarZbor
    ) {
        this.numarZbor = numarZbor;
    }

    public String getAeroportPlecare() {
        return aeroportPlecare;
    }

    public void setAeroportPlecare(
            String aeroportPlecare
    ) {
        this.aeroportPlecare = aeroportPlecare;
    }

    public String getAeroportSosire() {
        return aeroportSosire;
    }

    public void setAeroportSosire(
            String aeroportSosire
    ) {
        this.aeroportSosire = aeroportSosire;
    }

    public int getLocuriDisponibile() {
        return locuriDisponibile;
    }

    public void setLocuriDisponibile(
            int locuriDisponibile
    ) {
        this.locuriDisponibile =
                locuriDisponibile;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }
    public int getNumarTotalLocuri() {
        return numarTotalLocuri;
    }

    public void setNumarTotalLocuri(
            int numarTotalLocuri
    ) {
        this.numarTotalLocuri =
                numarTotalLocuri;
    }
}