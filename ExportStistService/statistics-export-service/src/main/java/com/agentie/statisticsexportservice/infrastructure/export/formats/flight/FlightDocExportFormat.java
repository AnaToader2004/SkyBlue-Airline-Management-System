package com.agentie.statisticsexportservice.infrastructure.export.formats.flight;

import com.agentie.statisticsexportservice.domain.export.ExportData;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.FlightExport;

import com.agentie.statisticsexportservice.domain.export.dto.FlightDTO;

public class FlightDocExportFormat
        implements ExportFormat {

    @Override
    public ExportType getType() {

        return ExportType.DOC;
    }

    @Override
    public String export(
            ExportData data
    ) {

        FlightExport export =
                (FlightExport) data;

        StringBuilder doc =
                new StringBuilder();

        doc.append(
                "===== LISTA ZBORURI =====\n\n"
        );

        for (
                FlightDTO flight :
                export.getFlights()
        ) {

            doc.append(
                    "ID: "
            ).append(
                    flight.getId()
            ).append("\n");

            doc.append(
                    "Numar Zbor: "
            ).append(
                    flight.getNumarZbor()
            ).append("\n");

            doc.append(
                    "Aeroport Plecare: "
            ).append(
                    flight.getAeroportPlecare()
            ).append("\n");

            doc.append(
                    "Aeroport Sosire: "
            ).append(
                    flight.getAeroportSosire()
            ).append("\n");

            doc.append(
                    "Pret: "
            ).append(
                    flight.getPret()
            ).append("\n");

            doc.append(
                    "Locuri Disponibile: "
            ).append(
                    flight.getLocuriDisponibile()
            ).append("\n");

            doc.append(
                    "--------------------------\n"
            );
        }

        return doc.toString();
    }
}