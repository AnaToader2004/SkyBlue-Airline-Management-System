package com.agentie.statisticsexportservice.service.statistics.factory;

import com.agentie.statisticsexportservice.domain.statistics.StatisticsStrategy;
import com.agentie.statisticsexportservice.domain.statistics.StatisticsType;

import com.agentie.statisticsexportservice.service.statistics.strategies.TicketsSoldStrategy;
import com.agentie.statisticsexportservice.service.statistics.strategies.OccupancyRateStrategy;
import com.agentie.statisticsexportservice.service.statistics.strategies.PopularDestinationsStrategy;

import org.springframework.stereotype.Component;

@Component
public class StatisticsFactory {

    private final TicketsSoldStrategy
            ticketsSoldStrategy;

    private final OccupancyRateStrategy
            occupancyRateStrategy;

    private final PopularDestinationsStrategy
            popularDestinationsStrategy;

    public StatisticsFactory(

            TicketsSoldStrategy
                    ticketsSoldStrategy,

            OccupancyRateStrategy
                    occupancyRateStrategy,

            PopularDestinationsStrategy
                    popularDestinationsStrategy
    ) {

        this.ticketsSoldStrategy =
                ticketsSoldStrategy;

        this.occupancyRateStrategy =
                occupancyRateStrategy;

        this.popularDestinationsStrategy =
                popularDestinationsStrategy;
    }

    public StatisticsStrategy createStrategy(
            StatisticsType type
    ) {

        if(type == StatisticsType.TICKETS) {

            return ticketsSoldStrategy;
        }

        if(type == StatisticsType.OCCUPANCY) {

            return occupancyRateStrategy;
        }

        if(type == StatisticsType.DESTINATIONS) {

            return popularDestinationsStrategy;
        }

        throw new RuntimeException(
                "Invalid statistics type"
        );
    }
}