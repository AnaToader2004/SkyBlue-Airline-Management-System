package com.agentie.statisticsexportservice.domain.export.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public class TicketDTO {

    private int ticketId;

    private int flightId;

    private String numePasager;

    private int randLoc;

    private String literaLoc;

    private String status;

    // =========================
    // RAW OBJECTS
    // =========================

    @JsonProperty("id")
    private Map<String, Object> id;

    @JsonProperty("loc")
    private Map<String, Object> loc;

    public TicketDTO() {
    }

    // =========================
    // GETTERS CUSTOM
    // =========================

    public int getTicketId() {

        if (
                id != null &&
                        id.containsKey("id")
        ) {

            Object value =
                    id.get("id");

            if (value instanceof Integer) {

                return (Integer) value;
            }
        }

        return 0;
    }

    public int getRandLoc() {

        if (
                loc != null &&
                        loc.containsKey("rand")
        ) {

            Object value =
                    loc.get("rand");

            if (value instanceof Integer) {

                return (Integer) value;
            }
        }

        return 0;
    }

    public String getLiteraLoc() {

        if (
                loc != null &&
                        loc.containsKey("litera")
        ) {

            Object value =
                    loc.get("litera");

            if (value instanceof String) {

                return (String) value;
            }
        }

        return null;
    }

    // =========================
    // NORMAL GETTERS / SETTERS
    // =========================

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

    public void setStatus(String status) {
        this.status = status;
    }
}