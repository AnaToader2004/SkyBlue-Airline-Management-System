package com.agentie.statisticsexportservice.domain.export.dto;

public class FlightDTO {

    private int id;

    private String numarZbor;

    private String aeroportPlecare;
    private String aeroportSosire;

    private String oraPlecare;
    private String oraSosire;

    private double pret;

    private int locuriDisponibile;

    private String status;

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

    public void setNumarZbor(String numarZbor) {
        this.numarZbor = numarZbor;
    }

    public String getAeroportPlecare() {
        return aeroportPlecare;
    }

    public void setAeroportPlecare(
            String aeroportPlecare
    ) {
        this.aeroportPlecare =
                aeroportPlecare;
    }

    public String getAeroportSosire() {
        return aeroportSosire;
    }

    public void setAeroportSosire(
            String aeroportSosire
    ) {
        this.aeroportSosire =
                aeroportSosire;
    }

    public String getOraPlecare() {
        return oraPlecare;
    }

    public void setOraPlecare(
            String oraPlecare
    ) {
        this.oraPlecare =
                oraPlecare;
    }

    public String getOraSosire() {
        return oraSosire;
    }

    public void setOraSosire(
            String oraSosire
    ) {
        this.oraSosire =
                oraSosire;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}