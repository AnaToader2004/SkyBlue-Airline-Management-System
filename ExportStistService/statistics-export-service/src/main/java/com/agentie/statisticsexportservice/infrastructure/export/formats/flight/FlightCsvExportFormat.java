package com.agentie.statisticsexportservice.infrastructure.export.formats.flight;

import com.agentie.statisticsexportservice.domain.export.ExportData;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.FlightExport;

import com.agentie.statisticsexportservice.domain.export.dto.FlightDTO;

public class FlightCsvExportFormat implements ExportFormat {

    @Override
    public ExportType getType() {

        return ExportType.CSV;
    }

    //implementari concrete

    @Override
    public String export(
            ExportData data
    ) {

        FlightExport export =
                (FlightExport) data;

        StringBuilder csv =
                new StringBuilder();

        csv.append(
                "ID,Numar Zbor,Plecare,Sosire,Pret,Locuri\n"
        );

        for (
                FlightDTO flight :
                export.getFlights()
        ) {

            csv.append(
                            flight.getId()
                    ).append(",")

                    .append(
                            flight.getNumarZbor()
                    ).append(",")

                    .append(
                            flight.getAeroportPlecare()
                    ).append(",")

                    .append(
                            flight.getAeroportSosire()
                    ).append(",")

                    .append(
                            flight.getPret()
                    ).append(",")

                    .append(
                            flight.getLocuriDisponibile()
                    ).append("\n");
        }

        return csv.toString();
    }
}