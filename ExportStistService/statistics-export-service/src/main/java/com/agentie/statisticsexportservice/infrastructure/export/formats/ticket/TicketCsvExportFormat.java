package com.agentie.statisticsexportservice.infrastructure.export.formats.ticket;

import com.agentie.statisticsexportservice.domain.export.ExportData;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.TicketExport;

import com.agentie.statisticsexportservice.domain.export.dto.TicketDTO;

public class TicketCsvExportFormat
        implements ExportFormat {

    @Override
    public ExportType getType() {

        return ExportType.CSV;
    }

    @Override
    public String export(
            ExportData data
    ) {

        TicketExport export =
                (TicketExport) data;

        StringBuilder csv =
                new StringBuilder();

        csv.append(
                "TicketID,FlightID,NumePasager,RandLoc,LiteraLoc,Status\n"
        );

        for (
                TicketDTO ticket :
                export.getTickets()
        ) {

            csv.append(
                            ticket.getTicketId()
                    ).append(",")

                    .append(
                            ticket.getFlightId()
                    ).append(",")

                    .append(
                            ticket.getNumePasager()
                    ).append(",")

                    .append(
                            ticket.getRandLoc()
                    ).append(",")

                    .append(
                            ticket.getLiteraLoc()
                    ).append(",")

                    .append(
                            ticket.getStatus()
                    ).append("\n");
        }

        return csv.toString();
    }
}