package com.agentie.statisticsexportservice.infrastructure.export.formats.ticket;

import com.agentie.statisticsexportservice.domain.export.ExportData;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.TicketExport;

import com.agentie.statisticsexportservice.domain.export.dto.TicketDTO;

public class TicketXmlExportFormat
        implements ExportFormat {

    @Override
    public ExportType getType() {

        return ExportType.XML;
    }

    @Override
    public String export(
            ExportData data
    ) {

        TicketExport export =
                (TicketExport) data;

        StringBuilder xml =
                new StringBuilder();

        xml.append("<tickets>\n");

        for (
                TicketDTO ticket :
                export.getTickets()
        ) {

            xml.append("  <ticket>\n");

            xml.append(
                    "    <ticketId>"
            ).append(
                    ticket.getTicketId()
            ).append(
                    "</ticketId>\n"
            );

            xml.append(
                    "    <flightId>"
            ).append(
                    ticket.getFlightId()
            ).append(
                    "</flightId>\n"
            );

            xml.append(
                    "    <numePasager>"
            ).append(
                    ticket.getNumePasager()
            ).append(
                    "</numePasager>\n"
            );

            xml.append(
                    "    <randLoc>"
            ).append(
                    ticket.getRandLoc()
            ).append(
                    "</randLoc>\n"
            );

            xml.append(
                    "    <literaLoc>"
            ).append(
                    ticket.getLiteraLoc()
            ).append(
                    "</literaLoc>\n"
            );

            xml.append(
                    "    <status>"
            ).append(
                    ticket.getStatus()
            ).append(
                    "</status>\n"
            );

            xml.append("  </ticket>\n");
        }

        xml.append("</tickets>");

        return xml.toString();
    }
}