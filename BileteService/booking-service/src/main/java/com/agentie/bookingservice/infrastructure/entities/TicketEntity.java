package com.agentie.bookingservice.infrastructure.entities;

import com.agentie.bookingservice.domain.Seat;
import com.agentie.bookingservice.domain.Ticket;
import com.agentie.bookingservice.domain.TicketID;
import com.agentie.bookingservice.domain.TicketStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "bilet")
public class TicketEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ticket_id")
    private int id;

    @Column(name = "flight_id", nullable = false)
    private int flightId;

    @Column(name = "nume_pasager", nullable = false)
    private String numePasager;

    @Column(name = "rand_loc", nullable = false)
    private int randLoc;

    @Column(name = "litera_loc", nullable = false)
    private String literaLoc;

    @Column(name = "status", nullable = false)
    private String status;

    public TicketEntity() {
    }

    public TicketEntity(Ticket ticket) {

        if (ticket.getId() != null) {
            this.id = ticket.getId().getId();
        }

        this.flightId = ticket.getFlightId();

        this.numePasager = ticket.getNumePasager();

        this.randLoc = ticket.getLoc().getRand();

        this.literaLoc = ticket.getLoc().getLitera();

        this.status = ticket.getStatus().name();
    }

    public static TicketEntity fromTicket(Ticket ticket) {

        return new TicketEntity(ticket);
    }

    public Ticket toTicket() {

        return new Ticket(
                new TicketID(id),
                flightId,
                numePasager,
                new Seat(
                        randLoc,
                        literaLoc
                ),
                TicketStatus.valueOf(status)
        );
    }

    public int getId() {
        return id;
    }

    public int getFlightId() {
        return flightId;
    }

    public String getNumePasager() {
        return numePasager;
    }

    public int getRandLoc() {
        return randLoc;
    }

    public String getLiteraLoc() {
        return literaLoc;
    }

    public String getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }

    public void setNumePasager(String numePasager) {
        this.numePasager = numePasager;
    }

    public void setRandLoc(int randLoc) {
        this.randLoc = randLoc;
    }

    public void setLiteraLoc(String literaLoc) {
        this.literaLoc = literaLoc;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}