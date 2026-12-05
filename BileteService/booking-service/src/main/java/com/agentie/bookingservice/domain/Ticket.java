package com.agentie.bookingservice.domain;

public class Ticket {

    private TicketID id;

    private int flightId;

    private String numePasager;

    private Seat loc;

    private TicketStatus status;

    // CONSTRUCTOR GOL
    public Ticket() {
    }

    public Ticket(
            TicketID id,
            int flightId,
            String numePasager,
            Seat loc,
            TicketStatus status
    ) {
        this.id = id;
        this.flightId = flightId;
        this.numePasager = numePasager;
        this.loc = loc;
        this.status = status;
    }

    public TicketID getId() {
        return id;
    }

    public void setId(TicketID id) {
        this.id = id;
    }

    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }

    public String getNumePasager() {
        return numePasager;
    }

    public void setNumePasager(String numePasager) {
        this.numePasager = numePasager;
    }

    public Seat getLoc() {
        return loc;
    }

    public void setLoc(Seat loc) {
        this.loc = loc;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public void anuleazaBilet() {
        this.status = TicketStatus.ANULAT;
    }
}