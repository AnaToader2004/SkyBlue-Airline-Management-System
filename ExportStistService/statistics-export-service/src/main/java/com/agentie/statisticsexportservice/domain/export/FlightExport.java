package com.agentie.statisticsexportservice.domain.export;

import com.agentie.statisticsexportservice.domain.export.dto.FlightDTO;

import java.util.List;

public class FlightExport extends ExportData {

    private List<FlightDTO> flights;

    public FlightExport(
            ExportFormat exportFormat,
            List<FlightDTO> flights
    ) {

        super(exportFormat);

        this.flights = flights;
    }

    public List<FlightDTO> getFlights() {
        return flights;
    }

    @Override
    public String export() {

        return exportFormat.export(this);
    }
}