package com.agentie.statisticsexportservice.domain.export;

import com.agentie.statisticsexportservice.domain.export.dto.TicketDTO;

import java.util.List;

public class TicketExport extends ExportData {

    private List<TicketDTO> tickets;

    public TicketExport(
            ExportFormat exportFormat,
            List<TicketDTO> tickets
    ) {
        super(exportFormat);
        this.tickets = tickets;
    }

    public List<TicketDTO> getTickets() {
        return tickets;
    }

    @Override
    public String export() {

        return exportFormat.export(this);
    }
}