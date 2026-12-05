package com.agentie.statisticsexportservice.domain.statistics;

public interface StatisticsStrategy {

    //orice strategie trebuie să știe
    //să genereze statistici
    Object generateStatistics();
}