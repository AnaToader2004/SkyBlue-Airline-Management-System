package com.agentie.flightservice.domain.DAOContracts;

import com.agentie.flightservice.domain.Airport;

import java.util.List;

public interface IAirportDAO {

    List<Airport> getAll();

    Airport getById(int id);

    void insert(Airport airport);

    void update(Airport airport);

    void delete(int id);
}