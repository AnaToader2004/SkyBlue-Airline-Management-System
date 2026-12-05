package com.agentie.statisticsexportservice.infrastructure.export.formats.flight;

import com.agentie.statisticsexportservice.domain.export.ExportData;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.FlightExport;

import com.agentie.statisticsexportservice.domain.export.dto.FlightDTO;

public class FlightJsonExportFormat
        implements ExportFormat {

    @Override
    public ExportType getType() {

        return ExportType.JSON;
    }

    @Override
    public String export(
            ExportData data
    ) {

        FlightExport export =
                (FlightExport) data;

        StringBuilder json =
                new StringBuilder();

        json.append("[\n");

        for (
                int i = 0;
                i < export.getFlights().size();
                i++
        ) {

            FlightDTO flight =
                    export.getFlights().get(i);

            json.append("  {\n");

            json.append(
                    "    \"id\": "
            ).append(
                    flight.getId()
            ).append(",\n");

            json.append(
                    "    \"numarZbor\": \""
            ).append(
                    flight.getNumarZbor()
            ).append("\",\n");

            json.append(
                    "    \"aeroportPlecare\": \""
            ).append(
                    flight.getAeroportPlecare()
            ).append("\",\n");

            json.append(
                    "    \"aeroportSosire\": \""
            ).append(
                    flight.getAeroportSosire()
            ).append("\",\n");

            json.append(
                    "    \"pret\": "
            ).append(
                    flight.getPret()
            ).append(",\n");

            json.append(
                    "    \"locuriDisponibile\": "
            ).append(
                    flight.getLocuriDisponibile()
            ).append("\n");

            json.append("  }");

            if (
                    i <
                            export.getFlights().size() - 1
            ) {

                json.append(",");
            }

            json.append("\n");
        }

        json.append("]");

        return json.toString();
    }
}