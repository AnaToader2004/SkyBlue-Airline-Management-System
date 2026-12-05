package com.agentie.flightservice.domain.DAOContracts;

import com.agentie.flightservice.domain.Flight;

import java.time.LocalDate;
import java.util.List;

public interface IFlightDAO {

    List<Flight> getAll();

    Flight getById(int id);

    List<Flight> getByRoute(String plecare, String sosire, LocalDate data);

    boolean insert(Flight flight);

    boolean update(Flight flight);

    boolean delete(int id);
}