package com.agentie.statisticsexportservice.domain.statistics.dto;

public class DestinationStatisticsDTO {

    private String destination;

    private int ticketsSold;

    public DestinationStatisticsDTO() {
    }

    public DestinationStatisticsDTO(
            String destination,
            int ticketsSold
    ) {
        this.destination = destination;
        this.ticketsSold = ticketsSold;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(
            String destination
    ) {
        this.destination = destination;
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