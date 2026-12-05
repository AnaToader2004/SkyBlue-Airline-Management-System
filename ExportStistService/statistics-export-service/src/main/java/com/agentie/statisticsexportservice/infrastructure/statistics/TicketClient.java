package com.agentie.statisticsexportservice.infrastructure.statistics;

import com.agentie.statisticsexportservice.infrastructure.statistics.dto.TicketDTO;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component
public class TicketClient {

    private final RestTemplate restTemplate =
            new RestTemplate();

    public List<TicketDTO> getTickets() {

        String url =
                "http://localhost:8082/api/tickets";

        TicketDTO[] response =
                restTemplate.getForObject(
                        url,
                        TicketDTO[].class
                );

        return response != null
                ? Arrays.asList(response)
                : List.of();
    }
}