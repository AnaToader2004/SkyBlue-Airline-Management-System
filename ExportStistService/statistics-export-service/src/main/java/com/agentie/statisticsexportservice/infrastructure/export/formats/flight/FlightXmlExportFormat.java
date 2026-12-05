package com.agentie.statisticsexportservice.infrastructure.export.formats.flight;

import com.agentie.statisticsexportservice.domain.export.ExportData;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.FlightExport;

import com.agentie.statisticsexportservice.domain.export.dto.FlightDTO;

public class FlightXmlExportFormat
        implements ExportFormat {

    @Override
    public ExportType getType() {

        return ExportType.XML;
    }

    @Override
    public String export(
            ExportData data
    ) {

        FlightExport export =
                (FlightExport) data;

        StringBuilder xml =
                new StringBuilder();

        xml.append("<flights>\n");

        for (
                FlightDTO flight :
                export.getFlights()
        ) {

            xml.append("  <flight>\n");

            xml.append(
                    "    <id>"
            ).append(
                    flight.getId()
            ).append(
                    "</id>\n"
            );

            xml.append(
                    "    <numarZbor>"
            ).append(
                    flight.getNumarZbor()
            ).append(
                    "</numarZbor>\n"
            );

            xml.append(
                    "    <aeroportPlecare>"
            ).append(
                    flight.getAeroportPlecare()
            ).append(
                    "</aeroportPlecare>\n"
            );

            xml.append(
                    "    <aeroportSosire>"
            ).append(
                    flight.getAeroportSosire()
            ).append(
                    "</aeroportSosire>\n"
            );

            xml.append(
                    "    <pret>"
            ).append(
                    flight.getPret()
            ).append(
                    "</pret>\n"
            );

            xml.append(
                    "    <locuriDisponibile>"
            ).append(
                    flight.getLocuriDisponibile()
            ).append(
                    "</locuriDisponibile>\n"
            );

            xml.append("  </flight>\n");
        }

        xml.append("</flights>");

        return xml.toString();
    }
}