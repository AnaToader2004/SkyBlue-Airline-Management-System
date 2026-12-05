package com.agentie.statisticsexportservice.service.statistics.strategies;

import com.agentie.statisticsexportservice.domain.statistics.StatisticsStrategy;

import com.agentie.statisticsexportservice.domain.statistics.dto.DestinationStatisticsDTO;

import com.agentie.statisticsexportservice.infrastructure.statistics.FlightClient;
import com.agentie.statisticsexportservice.infrastructure.statistics.TicketClient;

import com.agentie.statisticsexportservice.infrastructure.statistics.dto.FlightDTO;
import com.agentie.statisticsexportservice.infrastructure.statistics.dto.TicketDTO;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class PopularDestinationsStrategy
        implements StatisticsStrategy {

    private final FlightClient flightClient;

    private final TicketClient ticketClient;

    public PopularDestinationsStrategy(

            FlightClient flightClient,

            TicketClient ticketClient
    ) {

        this.flightClient = flightClient;

        this.ticketClient = ticketClient;
    }

    @Override
    public Object generateStatistics() {

        List<FlightDTO> flights =
                flightClient.getFlights();

        List<TicketDTO> tickets =
                ticketClient.getTickets();

        Map<String, Integer> destinationMap =
                new HashMap<>();

        for (TicketDTO ticket : tickets) {

            FlightDTO flight = null;

            for (FlightDTO f : flights) {

                if (

                        f.getId()
                                == ticket.getFlightId()

                                &&

                                "VANDUT".equals(
                                        ticket.getStatus()
                                )
                ) {

                    flight = f;

                    break;
                }
            }

            if (flight != null) {

                String destination =
                        flight.getAeroportSosire();

                destinationMap.put(

                        destination,

                        destinationMap.getOrDefault(
                                destination,
                                0
                        ) + 1
                );
            }
        }

        List<DestinationStatisticsDTO>
                statistics =
                new ArrayList<>();

        for (
                Map.Entry<String, Integer>
                        entry
                : destinationMap.entrySet()
        ) {

            statistics.add(

                    new DestinationStatisticsDTO(

                            entry.getKey(),

                            entry.getValue()
                    )
            );
        }

        return statistics;
    }
}