package com.agentie.bookingservice.domain.DAOContracts;

import com.agentie.bookingservice.domain.Ticket;

import java.util.List;

public interface ITicketDAO {

    List<Ticket> getAll();

    Ticket getById(int id);

    List<Ticket> getByFlightId(int flightId);

    boolean insert(Ticket ticket);

    boolean update(Ticket ticket);

    boolean delete(int id);
}