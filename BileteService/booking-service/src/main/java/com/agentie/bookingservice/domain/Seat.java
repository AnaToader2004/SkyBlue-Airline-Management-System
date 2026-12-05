package com.agentie.bookingservice.domain;

public class Seat {

    private int rand;

    private String litera;

    // CONSTRUCTOR GOL
    public Seat() {
    }

    public Seat(
            int rand,
            String litera
    ) {
        this.rand = rand;
        this.litera = litera;
    }

    public int getRand() {
        return rand;
    }

    public void setRand(int rand) {
        this.rand = rand;
    }

    public String getLitera() {
        return litera;
    }

    public void setLitera(String litera) {
        this.litera = litera;
    }

    public String getEticheta() {
        return rand + litera;
    }
}