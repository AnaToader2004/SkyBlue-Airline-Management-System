package com.agentie.flightservice.controller;

import com.agentie.flightservice.service.dto.FlightResponseDTO;
import com.agentie.flightservice.service.FlightService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @GetMapping
    public List<FlightResponseDTO> getFlights() {
        return flightService.getFlightDTOs();
    }

    @GetMapping("/{id}")
    public FlightResponseDTO getFlightById(
            @PathVariable int id
    ) {
        return flightService.getFlightDTOById(id);
    }

    @GetMapping("/search")
    public List<FlightResponseDTO> getFlightsByRoute(
            @RequestParam String plecare,
            @RequestParam String sosire
    ) {

        return flightService.getFlightDTOsByRoute(
                plecare,
                sosire
        );
    }

    @PostMapping
    public boolean createFlight(
            @RequestBody com.agentie.flightservice.domain.Flight flight
    ) {
        return flightService.addFlight(flight);
    }

    @PutMapping
    public boolean updateFlight(
            @RequestBody com.agentie.flightservice.domain.Flight flight
    ) {
        return flightService.updateFlight(flight);
    }

    @DeleteMapping("/{id}")
    public boolean deleteFlight(
            @PathVariable int id
    ) {
        return flightService.deleteFlight(id);
    }

    @PutMapping("/{id}/decrease-seat")
    public boolean decreaseSeat(
            @PathVariable int id
    ) {

        return flightService
                .decreaseAvailableSeat(id);
    }

    @PutMapping("/{id}/increase-seat")
    public boolean increaseSeat(
            @PathVariable int id
    ) {

        return flightService
                .increaseAvailableSeat(id);
    }
}