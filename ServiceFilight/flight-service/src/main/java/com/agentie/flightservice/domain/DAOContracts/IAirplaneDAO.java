package com.agentie.flightservice.domain.DAOContracts;

import com.agentie.flightservice.domain.Airplane;

import java.util.List;

public interface IAirplaneDAO {

    List<Airplane> getAll();

    Airplane getById(int id);

    boolean insert(Airplane airplane);

    boolean update(Airplane airplane);

    boolean delete(int id);
}