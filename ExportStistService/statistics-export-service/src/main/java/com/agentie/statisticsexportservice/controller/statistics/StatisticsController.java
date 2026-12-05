package com.agentie.statisticsexportservice.controller.statistics;

import com.agentie.statisticsexportservice.domain.statistics.StatisticsType;

import com.agentie.statisticsexportservice.service.statistics.StatisticsService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    private final StatisticsService statisticsService;

    public StatisticsController(
            StatisticsService statisticsService
    ) {
        this.statisticsService =
                statisticsService;
    }

    @GetMapping("/{type}")
    public Object getStatistics(
            @PathVariable
            StatisticsType type
    ) {

        return statisticsService
                .generateStatistics(type);
    }
}