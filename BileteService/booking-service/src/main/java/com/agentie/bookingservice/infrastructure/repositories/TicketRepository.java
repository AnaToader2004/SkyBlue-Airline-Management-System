package com.agentie.bookingservice.infrastructure.repositories;

import com.agentie.bookingservice.infrastructure.entities.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<TicketEntity, Integer> {

    List<TicketEntity> findByFlightId(int flightId);
}