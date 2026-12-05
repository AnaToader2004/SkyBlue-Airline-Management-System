package com.agentie.flightservice.service;

import com.agentie.flightservice.domain.Airport;
import com.agentie.flightservice.domain.DAOContracts.IAirportDAO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AirportService {

    private final IAirportDAO airportDAO;

    public AirportService(IAirportDAO airportDAO) {
        this.airportDAO = airportDAO;
    }

    public List<Airport> getAirports() {
        return airportDAO.getAll();
    }

    public Airport getAirportById(int id) {

        if (id <= 0) {
            return null;
        }

        return airportDAO.getById(id);
    }

    public boolean addAirport(Airport airport) {

        if (airport == null) {
            return false;
        }

        airportDAO.insert(airport);
        return true;
    }

    public boolean updateAirport(Airport airport) {

        if (airport == null) {
            return false;
        }

        airportDAO.update(airport);
        return true;
    }

    public boolean deleteAirport(int id) {

        if (id <= 0) {
            return false;
        }

        airportDAO.delete(id);
        return true;
    }
}