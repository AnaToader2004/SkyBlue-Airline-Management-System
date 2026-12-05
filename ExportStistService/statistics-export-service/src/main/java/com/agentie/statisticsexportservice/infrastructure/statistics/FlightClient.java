package com.agentie.statisticsexportservice.infrastructure.statistics;

import com.agentie.statisticsexportservice.infrastructure.statistics.dto.FlightDTO;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component
public class FlightClient {

    private final RestTemplate restTemplate =
            new RestTemplate();

    public List<FlightDTO> getFlights() {

        String url =
                "http://localhost:8081/api/flights";

        FlightDTO[] response =
                restTemplate.getForObject(
                        url,
                        FlightDTO[].class
                );

        return response != null
                ? Arrays.asList(response)
                : List.of();
    }
}