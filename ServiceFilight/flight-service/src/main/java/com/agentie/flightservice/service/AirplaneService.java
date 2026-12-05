package com.agentie.flightservice.service;

import com.agentie.flightservice.domain.Airplane;
import com.agentie.flightservice.domain.DAOContracts.IAirplaneDAO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AirplaneService {

    private final IAirplaneDAO airplaneDAO;

    public AirplaneService(IAirplaneDAO airplaneDAO) {
        this.airplaneDAO = airplaneDAO;
    }

    public List<Airplane> getAirplanes() {
        return airplaneDAO.getAll();
    }

    public Airplane getAirplaneById(int id) {

        if(id <= 0) {
            return null;
        }

        return airplaneDAO.getById(id);
    }

    public boolean addAirplane(Airplane airplane) {

        if(airplane == null) {
            return false;
        }

        return airplaneDAO.insert(airplane);
    }

    public boolean updateAirplane(Airplane airplane) {

        if(airplane == null) {
            return false;
        }

        return airplaneDAO.update(airplane);
    }

    public boolean deleteAirplane(int id) {

        if(id <= 0) {
            return false;
        }

        return airplaneDAO.delete(id);
    }
}