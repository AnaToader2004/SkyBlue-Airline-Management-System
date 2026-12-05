package com.agentie.statisticsexportservice.infrastructure.statistics.dto;

public class TicketDTO {

    private int flightId;

    private String numePasager;

    private String status;

    public TicketDTO() {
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

    public void setNumePasager(
            String numePasager
    ) {
        this.numePasager = numePasager;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status
    ) {
        this.status = status;
    }
}