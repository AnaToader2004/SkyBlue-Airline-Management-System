package com.agentie.statisticsexportservice.service.statistics.strategies;

import com.agentie.statisticsexportservice.domain.statistics.StatisticsStrategy;

import com.agentie.statisticsexportservice.domain.statistics.dto.OccupancyDTO;

import com.agentie.statisticsexportservice.infrastructure.statistics.FlightClient;
import com.agentie.statisticsexportservice.infrastructure.statistics.TicketClient;

import com.agentie.statisticsexportservice.infrastructure.statistics.dto.FlightDTO;
import com.agentie.statisticsexportservice.infrastructure.statistics.dto.TicketDTO;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class OccupancyRateStrategy implements StatisticsStrategy {

    private final FlightClient flightClient;

    private final TicketClient ticketClient;

    public OccupancyRateStrategy(

            FlightClient flightClient,

            TicketClient ticketClient
    ) {

        this.flightClient = flightClient;

        this.ticketClient = ticketClient;
    }

    //implementeaza
    @Override
    public Object generateStatistics() {

        List<FlightDTO> flights =
                flightClient.getFlights();

        List<TicketDTO> tickets =
                ticketClient.getTickets();

        List<OccupancyDTO> statistics =
                new ArrayList<>();

        for (FlightDTO flight : flights) {

            int soldTickets = 0;

            for (TicketDTO ticket : tickets) {

                if (

                        ticket.getFlightId()
                                == flight.getId()

                                &&

                                "VANDUT".equals(
                                        ticket.getStatus()
                                )
                ){

                    soldTickets++;
                }
            }

            double occupancyRate = 0;

            int totalSeats =
                    flight.getNumarTotalLocuri();

            int availableSeats =
                    flight.getLocuriDisponibile();

            if (totalSeats > 0) {

                occupancyRate = (

                        (double)

                                (totalSeats - availableSeats)

                                / totalSeats

                ) * 100;
            }

            statistics.add(

                    new OccupancyDTO(

                            flight.getNumarZbor(),

                            occupancyRate
                    )
            );
        }

        return statistics;
    }
}