package com.agentie.flightservice.service;

import com.agentie.flightservice.domain.Flight;
import com.agentie.flightservice.domain.DAOContracts.IFlightDAO;
import com.agentie.flightservice.service.dto.FlightResponseDTO;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {

    private final IFlightDAO flightDAO;

    public FlightService(IFlightDAO flightDAO) {
        this.flightDAO = flightDAO;
    }

    public List<FlightResponseDTO> getFlightDTOs() {

        List<Flight> flights = flightDAO.getAll();

        return flights.stream()
                .map(this::convertToDTO)
                .toList();
    }

    public FlightResponseDTO getFlightDTOById(int id) {

        if (id <= 0) {
            return null;
        }

        Flight flight = flightDAO.getById(id);

        if (flight == null) {
            return null;
        }

        return convertToDTO(flight);
    }

    public List<FlightResponseDTO> getFlightDTOsByRoute(
            String plecare,
            String sosire
    ) {

        List<Flight> flights = flightDAO.getByRoute(
                plecare,
                sosire,
                null
        );

        return flights.stream()
                .map(this::convertToDTO)
                .toList();
    }

    public boolean addFlight(Flight flight) {

        if (flight == null) {
            return false;
        }

        flight.setLocuriDisponibile(

                flight
                        .getAvion()
                        .getNumarTotalLocuri()
        );

        return flightDAO.insert(flight);
    }

    public boolean updateFlight(Flight flight) {

        if (flight == null) {
            return false;
        }

        return flightDAO.update(flight);
    }

    public boolean deleteFlight(int id) {

        if (id <= 0) {
            return false;
        }

        return flightDAO.delete(id);
    }

    private FlightResponseDTO convertToDTO(
            Flight flight
    ) {

        FlightResponseDTO dto =
                new FlightResponseDTO();

        dto.setId(
                flight.getFlightID().getId()
        );

        dto.setNumarZbor(
                flight.getNumarZbor()
        );

        dto.setAeroportPlecare(
                flight.getAeroportPlecare().getNume()
        );

        dto.setAeroportSosire(
                flight.getAeroportSosire().getNume()
        );

        dto.setOraPlecare(
                flight.getOraPlecare()
        );

        dto.setOraSosire(
                flight.getOraSosire()
        );

        dto.setPret(
                flight.getPret()
        );

        dto.setLocuriDisponibile(
                flight.getLocuriDisponibile()
        );

        dto.setNumarTotalLocuri(

                flight
                        .getAvion()
                        .getNumarTotalLocuri()
        );

        dto.setStatus(
                flight.getStatus().name()
        );

        return dto;
    }

    public boolean decreaseAvailableSeat(
            int flightId
    ) {

        Flight flight =
                flightDAO.getById(flightId);

        if (flight == null) {
            return false;
        }

        if (
                flight.getLocuriDisponibile()
                        <= 0
        ) {

            return false;
        }

        flight.setLocuriDisponibile(

                flight.getLocuriDisponibile()
                        - 1
        );

        return flightDAO.update(flight);
    }

    public boolean increaseAvailableSeat(
            int flightId
    ) {

        Flight flight =
                flightDAO.getById(flightId);

        if (flight == null) {
            return false;
        }

        int totalSeats =

                flight
                        .getAvion()
                        .getNumarTotalLocuri();

        if (
                flight.getLocuriDisponibile()
                        >= totalSeats
        ) {

            return false;
        }

        flight.setLocuriDisponibile(

                flight.getLocuriDisponibile()
                        + 1
        );

        return flightDAO.update(flight);
    }

}