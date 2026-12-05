package com.agentie.statisticsexportservice.infrastructure.export.formats.ticket;

import com.agentie.statisticsexportservice.domain.export.ExportData;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.TicketExport;

import com.agentie.statisticsexportservice.domain.export.dto.TicketDTO;

public class TicketDocExportFormat
        implements ExportFormat {

    @Override
    public ExportType getType() {

        return ExportType.DOC;
    }

    @Override
    public String export(
            ExportData data
    ) {

        TicketExport export =
                (TicketExport) data;

        StringBuilder doc =
                new StringBuilder();

        doc.append(
                "===== LISTA BILETE =====\n\n"
        );

        for (
                TicketDTO ticket :
                export.getTickets()
        ) {

            doc.append(
                    "Ticket ID: "
            ).append(
                    ticket.getTicketId()
            ).append("\n");

            doc.append(
                    "Flight ID: "
            ).append(
                    ticket.getFlightId()
            ).append("\n");

            doc.append(
                    "Nume Pasager: "
            ).append(
                    ticket.getNumePasager()
            ).append("\n");

            doc.append(
                    "Rand Loc: "
            ).append(
                    ticket.getRandLoc()
            ).append("\n");

            doc.append(
                    "Litera Loc: "
            ).append(
                    ticket.getLiteraLoc()
            ).append("\n");

            doc.append(
                    "Status: "
            ).append(
                    ticket.getStatus()
            ).append("\n");

            doc.append(
                    "--------------------------\n"
            );
        }

        return doc.toString();
    }
}