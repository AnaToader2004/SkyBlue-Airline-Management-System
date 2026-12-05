package com.agentie.flightservice.service.dto;

public class FlightResponseDTO {

    private int id;

    private String numarZbor;

    private String aeroportPlecare;

    private String aeroportSosire;

    private String oraPlecare;

    private String oraSosire;

    private double pret;

    private int locuriDisponibile;
    private int numarTotalLocuri;

    private String status;

    public FlightResponseDTO() {
    }

    public FlightResponseDTO(
            int id,
            String numarZbor,
            String aeroportPlecare,
            String aeroportSosire,
            String oraPlecare,
            String oraSosire,
            double pret,
            int locuriDisponibile,
            int numarTotalLocuri,
            String status
    ) {
        this.id = id;
        this.numarZbor = numarZbor;
        this.aeroportPlecare = aeroportPlecare;
        this.aeroportSosire = aeroportSosire;
        this.oraPlecare = oraPlecare;
        this.oraSosire = oraSosire;
        this.pret = pret;
        this.locuriDisponibile = locuriDisponibile;
        this.numarTotalLocuri =
                numarTotalLocuri;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getNumarZbor() {
        return numarZbor;
    }

    public String getAeroportPlecare() {
        return aeroportPlecare;
    }

    public String getAeroportSosire() {
        return aeroportSosire;
    }

    public String getOraPlecare() {
        return oraPlecare;
    }

    public String getOraSosire() {
        return oraSosire;
    }

    public double getPret() {
        return pret;
    }

    public int getLocuriDisponibile() {
        return locuriDisponibile;
    }

    public String getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNumarZbor(String numarZbor) {
        this.numarZbor = numarZbor;
    }

    public void setAeroportPlecare(String aeroportPlecare) {
        this.aeroportPlecare = aeroportPlecare;
    }

    public void setAeroportSosire(String aeroportSosire) {
        this.aeroportSosire = aeroportSosire;
    }

    public void setOraPlecare(String oraPlecare) {
        this.oraPlecare = oraPlecare;
    }

    public void setOraSosire(String oraSosire) {
        this.oraSosire = oraSosire;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public void setLocuriDisponibile(int locuriDisponibile) {
        this.locuriDisponibile = locuriDisponibile;
    }

    public void setStatus(String status) {
        this.status = status;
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