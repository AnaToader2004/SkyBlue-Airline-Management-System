package com.agentie.flightservice.controller;

import com.agentie.flightservice.domain.Airplane;
import com.agentie.flightservice.service.AirplaneService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/airplanes")
public class AirplaneController {

    private final AirplaneService airplaneService;

    public AirplaneController(AirplaneService airplaneService) {
        this.airplaneService = airplaneService;
    }

    @GetMapping
    public List<Airplane> getAirplanes() {
        return airplaneService.getAirplanes();
    }

    @GetMapping("/{id}")
    public Airplane getAirplaneById(@PathVariable int id) {
        return airplaneService.getAirplaneById(id);
    }

    @PostMapping
    public boolean createAirplane(@RequestBody Airplane airplane) {
        return airplaneService.addAirplane(airplane);
    }

    @PutMapping
    public boolean updateAirplane(@RequestBody Airplane airplane) {
        return airplaneService.updateAirplane(airplane);
    }

    @DeleteMapping("/{id}")
    public boolean deleteAirplane(@PathVariable int id) {
        return airplaneService.deleteAirplane(id);
    }
}