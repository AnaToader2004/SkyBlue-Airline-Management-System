package com.agentie.flightservice.controller;

import com.agentie.flightservice.domain.Airport;
import com.agentie.flightservice.service.AirportService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/airports")
public class AirportController {

    private final AirportService airportService;

    public AirportController(AirportService airportService) {
        this.airportService = airportService;
    }

    @GetMapping
    public List<Airport> getAirports() {
        return airportService.getAirports();
    }

    @GetMapping("/{id}")
    public Airport getAirportById(@PathVariable int id) {
        return airportService.getAirportById(id);
    }

    @PostMapping
    public boolean createAirport(@RequestBody Airport airport) {
        return airportService.addAirport(airport);
    }

    @PutMapping
    public boolean updateAirport(@RequestBody Airport airport) {
        return airportService.updateAirport(airport);
    }

    @DeleteMapping("/{id}")
    public boolean deleteAirport(@PathVariable int id) {
        return airportService.deleteAirport(id);
    }
}