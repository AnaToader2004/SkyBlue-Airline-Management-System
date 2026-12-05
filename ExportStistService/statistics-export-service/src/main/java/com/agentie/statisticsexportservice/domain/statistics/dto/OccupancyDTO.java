package com.agentie.statisticsexportservice.domain.statistics.dto;

public class OccupancyDTO {

    private String flightNumber;

    private double occupancyRate;

    public OccupancyDTO() {
    }

    public OccupancyDTO(
            String flightNumber,
            double occupancyRate
    ) {
        this.flightNumber = flightNumber;
        this.occupancyRate = occupancyRate;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(
            String flightNumber
    ) {
        this.flightNumber = flightNumber;
    }

    public double getOccupancyRate() {
        return occupancyRate;
    }

    public void setOccupancyRate(
            double occupancyRate
    ) {
        this.occupancyRate = occupancyRate;
    }
}