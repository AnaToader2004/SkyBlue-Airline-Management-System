package com.agentie.statisticsexportservice.service.statistics.strategies;

import com.agentie.statisticsexportservice.domain.statistics.StatisticsStrategy;

import com.agentie.statisticsexportservice.domain.statistics.dto.TicketsSoldDTO;

import com.agentie.statisticsexportservice.infrastructure.statistics.FlightClient;
import com.agentie.statisticsexportservice.infrastructure.statistics.TicketClient;

import com.agentie.statisticsexportservice.infrastructure.statistics.dto.FlightDTO;
import com.agentie.statisticsexportservice.infrastructure.statistics.dto.TicketDTO;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TicketsSoldStrategy
        implements StatisticsStrategy {

    private final FlightClient flightClient;

    private final TicketClient ticketClient;

    public TicketsSoldStrategy(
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

        List<TicketsSoldDTO> statistics =
                new ArrayList<>();

        for (FlightDTO flight : flights) {

            int ticketsSold = 0;

            for (TicketDTO ticket : tickets) {

                if (

                        ticket.getFlightId()
                                == flight.getId()

                                &&

                                "VANDUT".equals(
                                        ticket.getStatus()
                                )
                ) {

                    ticketsSold++;
                }
            }

            statistics.add(

                    new TicketsSoldDTO(

                            flight.getNumarZbor(),

                            ticketsSold
                    )
            );
        }

        return statistics;
    }
}