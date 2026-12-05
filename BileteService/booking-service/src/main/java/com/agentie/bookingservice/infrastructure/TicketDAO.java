package com.agentie.bookingservice.infrastructure;

import com.agentie.bookingservice.domain.Ticket;
import com.agentie.bookingservice.domain.DAOContracts.ITicketDAO;

import com.agentie.bookingservice.infrastructure.entities.TicketEntity;
import com.agentie.bookingservice.infrastructure.repositories.TicketRepository;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

//ADAPTER

@Repository
@Transactional
public class TicketDAO implements ITicketDAO {

    private final TicketRepository ticketRepository;

    public TicketDAO(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public List<Ticket> getAll() {

        try {

            return ticketRepository
                    .findAll()
                    .stream()
                    .map(TicketEntity::toTicket)
                    .toList();

        } catch (Exception e) {

            return new ArrayList<>();
        }
    }

    @Override
    public Ticket getById(int id) {

        try {

            return ticketRepository
                    .findById(id)
                    .map(TicketEntity::toTicket)
                    .orElse(null);

        } catch (Exception e) {

            return null;
        }
    }

    @Override
    public List<Ticket> getByFlightId(int flightId) {

        try {

            return ticketRepository
                    .findByFlightId(flightId)
                    .stream()
                    .map(TicketEntity::toTicket)
                    .toList();

        } catch (Exception e) {

            return new ArrayList<>();
        }
    }

    @Override
    public boolean insert(Ticket ticket) {

        try {

            TicketEntity entity =
                    TicketEntity.fromTicket(ticket);

            ticketRepository.save(entity);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    @Override
    public boolean update(Ticket ticket) {

        try {

            TicketEntity entity =
                    TicketEntity.fromTicket(ticket);

            ticketRepository.save(entity);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    @Override
    public boolean delete(int id) {

        try {

            if (!ticketRepository.existsById(id)) {
                return false;
            }

            ticketRepository.deleteById(id);

            return true;

        } catch (Exception e) {

            return false;
        }
    }
}