package com.agentie.bookingservice.domain;

public class TicketID {

    private int id;

    // CONSTRUCTOR GOL
    public TicketID() {
    }

    public TicketID(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}