package com.agentie.flightservice.domain;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Flight {

    private FlightID flightID;
    private String numarZbor;
    private Airport aeroportPlecare;
    private Airport aeroportSosire;
    private Airplane avion;
    private String oraPlecare;
    private String oraSosire;
    private FlightStatus status;
    private double pret;
    private int locuriDisponibile;

    public Flight() {
    }

    public Flight(
            FlightID flightID,
            String numarZbor,
            Airport aeroportPlecare,
            Airport aeroportSosire,
            Airplane avion,
            String oraPlecare,
            String oraSosire,
            FlightStatus status,
            double pret,
            int locuriDisponibile
    ) {
        this.flightID = flightID;
        this.numarZbor = numarZbor;
        this.aeroportPlecare = aeroportPlecare;
        this.aeroportSosire = aeroportSosire;
        this.avion = avion;
        this.oraPlecare = oraPlecare;
        this.oraSosire = oraSosire;
        this.status = status;
        this.pret = pret;
        this.locuriDisponibile = locuriDisponibile;
    }

    public FlightID getFlightID() {
        return flightID;
    }
    @JsonProperty("id")
    public Integer getId() {

        if (flightID == null) {
            return null;
        }

        return flightID.getId();
    }

    public void setFlightID(FlightID flightID) {
        this.flightID = flightID;
    }
    @JsonProperty("id")
    public void setId(Integer id) {

        if (id != null) {
            this.flightID = new FlightID(id);
        }
    }

    public String getNumarZbor() {
        return numarZbor;
    }

    public void setNumarZbor(String numarZbor) {
        this.numarZbor = numarZbor;
    }

    public Airport getAeroportPlecare() {
        return aeroportPlecare;
    }

    public void setAeroportPlecare(Airport aeroportPlecare) {
        this.aeroportPlecare = aeroportPlecare;
    }

    public Airport getAeroportSosire() {
        return aeroportSosire;
    }

    public void setAeroportSosire(Airport aeroportSosire) {
        this.aeroportSosire = aeroportSosire;
    }

    public Airplane getAvion() {
        return avion;
    }

    public void setAvion(Airplane avion) {
        this.avion = avion;
    }

    public String getOraPlecare() {
        return oraPlecare;
    }

    public void setOraPlecare(String oraPlecare) {
        this.oraPlecare = oraPlecare;
    }

    public String getOraSosire() {
        return oraSosire;
    }

    public void setOraSosire(String oraSosire) {
        this.oraSosire = oraSosire;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public void setStatus(FlightStatus status) {
        this.status = status;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public void anuleazaZbor() {
        this.status = FlightStatus.ANULAT;
    }

    public void finalizeazaZbor() {
        this.status = FlightStatus.FINALIZAT;
    }

    public void intarzieZbor() {
        this.status = FlightStatus.INTARZIAT;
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
}