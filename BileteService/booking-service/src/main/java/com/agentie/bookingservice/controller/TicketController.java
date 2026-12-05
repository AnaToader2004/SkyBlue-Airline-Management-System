package com.agentie.bookingservice.controller;

import com.agentie.bookingservice.domain.Ticket;
import com.agentie.bookingservice.service.TicketService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public List<Ticket> getTickets() {

        return ticketService.getTickets();
    }

    @GetMapping("/{id}")
    public Ticket getTicketById(@PathVariable int id) {

        return ticketService.getTicketById(id);
    }

    @GetMapping("/flight/{flightId}")
    public List<Ticket> getTicketsByFlightId(
            @PathVariable int flightId
    ) {

        return ticketService.getTicketsByFlightId(flightId);
    }

    @PostMapping
    public boolean createTicket(
            @RequestBody Ticket ticket
    ) {

        return ticketService.addTicket(ticket);
    }

    @PutMapping
    public boolean updateTicket(
            @RequestBody Ticket ticket
    ) {

        return ticketService.updateTicket(ticket);
    }

    @DeleteMapping("/{id}")
    public boolean deleteTicket(
            @PathVariable int id
    ) {

        return ticketService.deleteTicket(id);
    }
}