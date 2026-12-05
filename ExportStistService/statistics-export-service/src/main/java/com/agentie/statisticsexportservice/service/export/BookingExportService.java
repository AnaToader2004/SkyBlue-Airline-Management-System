package com.agentie.statisticsexportservice.service.export;

import com.agentie.statisticsexportservice.domain.export.ExportEntity;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.TicketExport;

import com.agentie.statisticsexportservice.domain.export.dto.TicketDTO;

import com.agentie.statisticsexportservice.domain.export.factory.ExportFormatFactory;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class BookingExportService {

    private final RestTemplate restTemplate =
            new RestTemplate();

    private final ExportFormatFactory
            exportFormatFactory;

    public BookingExportService(
            ExportFormatFactory exportFormatFactory
    ) {

        this.exportFormatFactory =
                exportFormatFactory;
    }

    public List<TicketDTO> getTickets() {

        try {

            String url =
                    "http://localhost:8082/api/tickets";

            TicketDTO[] tickets =
                    restTemplate.getForObject(
                            url,
                            TicketDTO[].class
                    );

            if (tickets == null) {
                return List.of();
            }

            return Arrays.asList(tickets);

        } catch (Exception e) {

            return List.of();
        }
    }

    public String exportTickets(
            ExportType type
    ) {

        ExportFormat format =
                exportFormatFactory.createFormat(

                        ExportEntity.TICKET,

                        type
                );

        TicketExport export =
                new TicketExport(
                        format,
                        getTickets()
                );

        return export.export();
    }
}