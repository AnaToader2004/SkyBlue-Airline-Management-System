package com.agentie.statisticsexportservice.domain.statistics.dto;

public class TicketsSoldDTO {

    private String flightNumber;

    private int ticketsSold;

    public TicketsSoldDTO() {
    }

    public TicketsSoldDTO(
            String flightNumber,
            int ticketsSold
    ) {
        this.flightNumber = flightNumber;
        this.ticketsSold = ticketsSold;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(
            String flightNumber
    ) {
        this.flightNumber = flightNumber;
    }

    public int getTicketsSold() {
        return ticketsSold;
    }

    public void setTicketsSold(
            int ticketsSold
    ) {
        this.ticketsSold = ticketsSold;
    }
}