package com.agentie.flightservice.infrastructure.entities;

import com.agentie.flightservice.domain.*;

import jakarta.persistence.*;

@Entity
@Table(name = "zbor")
public class FlightEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flight_id")
    private int id;

    @Column(name = "numar_zbor")
    private String numarZbor;

    @ManyToOne
    @JoinColumn(name = "avion_id")
    private AirplaneEntity avion;

    @ManyToOne
    @JoinColumn(name = "aeroport_plecare_id")
    private AirportEntity aeroportPlecare;

    @ManyToOne
    @JoinColumn(name = "aeroport_sosire_id")
    private AirportEntity aeroportSosire;

    @Column(name = "ora_plecare")
    private String oraPlecare;

    @Column(name = "ora_sosire")
    private String oraSosire;

    @Column(name = "status")
    private String status;

    @Column(name = "pret")
    private double pret;

    @Column(name = "locuri_disponibile")
    private int locuriDisponibile;

    public FlightEntity() {
        this.id = 0;
        this.numarZbor = "";
        this.status = "PROGRAMAT";
    }

    public FlightEntity(Flight flight) {

        if (flight.getFlightID() != null) {
            this.id = flight.getFlightID().getId();
        }

        this.numarZbor = flight.getNumarZbor();

        this.aeroportPlecare =
                new AirportEntity(flight.getAeroportPlecare());

        this.aeroportSosire =
                new AirportEntity(flight.getAeroportSosire());

        this.avion =
                new AirplaneEntity(flight.getAvion());

        this.oraPlecare = flight.getOraPlecare();
        this.oraSosire = flight.getOraSosire();

        this.status = flight.getStatus().name();
        this.pret = flight.getPret();
        this.locuriDisponibile =
                flight.getLocuriDisponibile();
    }

    public Flight toFlight() {

        return new Flight(
                new FlightID(id),
                numarZbor,
                aeroportPlecare.toAirport(),
                aeroportSosire.toAirport(),
                avion.toAirplane(),
                oraPlecare,
                oraSosire,
                FlightStatus.valueOf(status),
                pret,
                locuriDisponibile
        );
    }

    public int getId() {
        return id;
    }

    public String getNumarZbor() {
        return numarZbor;
    }

    public AirplaneEntity getAvion() {
        return avion;
    }

    public AirportEntity getAeroportPlecare() {
        return aeroportPlecare;
    }

    public AirportEntity getAeroportSosire() {
        return aeroportSosire;
    }

    public String getOraPlecare() {
        return oraPlecare;
    }

    public String getOraSosire() {
        return oraSosire;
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

    public void setAvion(AirplaneEntity avion) {
        this.avion = avion;
    }

    public void setAeroportPlecare(AirportEntity aeroportPlecare) {
        this.aeroportPlecare = aeroportPlecare;
    }

    public void setAeroportSosire(AirportEntity aeroportSosire) {
        this.aeroportSosire = aeroportSosire;
    }

    public void setOraPlecare(String oraPlecare) {
        this.oraPlecare = oraPlecare;
    }

    public void setOraSosire(String oraSosire) {
        this.oraSosire = oraSosire;
    }

    public void setStatus(String status) {
        this.status = status;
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
}