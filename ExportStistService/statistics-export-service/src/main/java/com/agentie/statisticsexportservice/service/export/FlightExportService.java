package com.agentie.statisticsexportservice.service.export;

import com.agentie.statisticsexportservice.domain.export.ExportEntity;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.FlightExport;

import com.agentie.statisticsexportservice.domain.export.dto.FlightDTO;

import com.agentie.statisticsexportservice.domain.export.factory.ExportFormatFactory;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class FlightExportService {

    private final RestTemplate restTemplate =
            new RestTemplate();

    private final ExportFormatFactory
            exportFormatFactory;

    public FlightExportService(
            ExportFormatFactory exportFormatFactory
    ) {

        this.exportFormatFactory =
                exportFormatFactory;
    }

    // =========================
    // GET FLIGHTS
    // =========================
    public List<FlightDTO> getFlights() {

        try {

            String url =
                    "http://localhost:8081/api/flights";

            FlightDTO[] flights =
                    restTemplate.getForObject(
                            url,
                            FlightDTO[].class
                    );

            if (flights == null) {

                return List.of();
            }

            return Arrays.asList(flights);

        } catch (Exception e) {

            e.printStackTrace();

            return List.of();
        }
    }

    // =========================
    // EXPORT FLIGHTS
    // =========================
    public String exportFlights(
            ExportType type
    ) {

        ExportFormat format =
                exportFormatFactory.createFormat(

                        ExportEntity.FLIGHT,

                        type
                );

        FlightExport export =
                new FlightExport(
                        format,
                        getFlights()
                );

        return export.export();
    }
}