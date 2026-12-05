package com.agentie.statisticsexportservice.service.statistics;

import com.agentie.statisticsexportservice.domain.statistics.StatisticsStrategy;
import com.agentie.statisticsexportservice.domain.statistics.StatisticsType;

import com.agentie.statisticsexportservice.service.statistics.factory.StatisticsFactory;

import org.springframework.stereotype.Service;

@Service
public class StatisticsService {

    private final StatisticsFactory
            statisticsFactory;

    public StatisticsService(
            StatisticsFactory statisticsFactory
    ) {

        this.statisticsFactory =
                statisticsFactory;
    }

    public Object generateStatistics(
            StatisticsType type
    ) {

        StatisticsStrategy strategy =
                statisticsFactory
                        .createStrategy(type);

        return strategy
                .generateStatistics();
    }
}