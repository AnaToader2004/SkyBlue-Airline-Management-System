package com.agentie.bookingservice.service;

import com.agentie.bookingservice.domain.Ticket;
import com.agentie.bookingservice.domain.DAOContracts.ITicketDAO;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

//singleton
//există o singură instanță a clasei în aplicație.

@Service
public class TicketService {

    private final ITicketDAO ticketDAO;

    private final RestTemplate restTemplate =
            new RestTemplate();

    public TicketService(ITicketDAO ticketDAO) {

        this.ticketDAO = ticketDAO;
    }

    public List<Ticket> getTickets() {

        return ticketDAO.getAll();
    }

    public Ticket getTicketById(int id) {

        if(id <= 0) {
            return null;
        }

        return ticketDAO.getById(id);
    }

    public List<Ticket> getTicketsByFlightId(int flightId) {

        if(flightId <= 0) {
            return List.of();
        }

        return ticketDAO.getByFlightId(flightId);
    }

    public boolean addTicket(Ticket ticket) {

        if(ticket == null) {
            return false;
        }

        if(!existsFlight(ticket.getFlightId())) {
            return false;
        }

        boolean inserted =
                ticketDAO.insert(ticket);

        if (inserted) {

            decreaseFlightSeat(
                    ticket.getFlightId()
            );
        }

        return inserted;
    }

    public boolean updateTicket(Ticket ticket) {

        if(ticket == null) {
            return false;
        }

        if(!existsFlight(ticket.getFlightId())) {
            return false;
        }

        return ticketDAO.update(ticket);
    }

    public boolean deleteTicket(int id) {

        if(id <= 0) {
            return false;
        }

        Ticket ticket =
                ticketDAO.getById(id);

        if(ticket == null) {
            return false;
        }

        ticket.anuleazaBilet();

        increaseFlightSeat(
                ticket.getFlightId()
        );

        return ticketDAO.update(ticket);
    }

    private boolean existsFlight(int flightId) {

        try {

            String url =
                    "http://localhost:8081/api/flights/"
                            + flightId;

            Object response =
                    restTemplate.getForObject(
                            url,
                            Object.class
                    );

            return response != null;

        } catch (Exception e) {

            return false;
        }
    }

    private void decreaseFlightSeat(
            int flightId
    ) {

        try {

            String url =

                    "http://localhost:8081/api/flights/"
                            + flightId
                            + "/decrease-seat";

            restTemplate.put(url, null);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    private void increaseFlightSeat(
            int flightId
    ) {

        try {

            String url =

                    "http://localhost:8081/api/flights/"
                            + flightId
                            + "/increase-seat";

            restTemplate.put(url, null);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}