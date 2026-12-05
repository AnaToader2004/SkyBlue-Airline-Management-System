package com.agentie.statisticsexportservice.infrastructure.export.formats.ticket;

import com.agentie.statisticsexportservice.domain.export.ExportData;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.TicketExport;

import com.agentie.statisticsexportservice.domain.export.dto.TicketDTO;

public class TicketJsonExportFormat
        implements ExportFormat {

    @Override
    public ExportType getType() {

        return ExportType.JSON;
    }

    @Override
    public String export(
            ExportData data
    ) {

        TicketExport export =
                (TicketExport) data;

        StringBuilder json =
                new StringBuilder();

        json.append("[\n");

        for (
                int i = 0;
                i < export.getTickets().size();
                i++
        ) {

            TicketDTO ticket =
                    export.getTickets().get(i);

            json.append("  {\n");

            json.append(
                    "    \"ticketId\": "
            ).append(
                    ticket.getTicketId()
            ).append(",\n");

            json.append(
                    "    \"flightId\": "
            ).append(
                    ticket.getFlightId()
            ).append(",\n");

            json.append(
                    "    \"numePasager\": \""
            ).append(
                    ticket.getNumePasager()
            ).append("\",\n");

            json.append(
                    "    \"randLoc\": "
            ).append(
                    ticket.getRandLoc()
            ).append(",\n");

            json.append(
                    "    \"literaLoc\": \""
            ).append(
                    ticket.getLiteraLoc()
            ).append("\",\n");

            json.append(
                    "    \"status\": \""
            ).append(
                    ticket.getStatus()
            ).append("\"\n");

            json.append("  }");

            if (
                    i <
                            export.getTickets().size() - 1
            ) {

                json.append(",");
            }

            json.append("\n");
        }

        json.append("]");

        return json.toString();
    }
}