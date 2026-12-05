package com.agentie.statisticsexportservice.infrastructure.export.formats.factory;

import com.agentie.statisticsexportservice.domain.export.ExportEntity;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.factory.ExportFormatFactory;

import com.agentie.statisticsexportservice.infrastructure.export.formats.flight.FlightCsvExportFormat;
import com.agentie.statisticsexportservice.infrastructure.export.formats.flight.FlightDocExportFormat;
import com.agentie.statisticsexportservice.infrastructure.export.formats.flight.FlightJsonExportFormat;
import com.agentie.statisticsexportservice.infrastructure.export.formats.flight.FlightXmlExportFormat;

import com.agentie.statisticsexportservice.infrastructure.export.formats.ticket.TicketCsvExportFormat;
import com.agentie.statisticsexportservice.infrastructure.export.formats.ticket.TicketDocExportFormat;
import com.agentie.statisticsexportservice.infrastructure.export.formats.ticket.TicketJsonExportFormat;
import com.agentie.statisticsexportservice.infrastructure.export.formats.ticket.TicketXmlExportFormat;

import com.agentie.statisticsexportservice.infrastructure.export.formats.user.UserCsvExportFormat;

import org.springframework.stereotype.Component;

@Component
public class DefaultExportFormatFactory extends ExportFormatFactory {

    //aici implementarea concreta a lui createFormat
    @Override
    public ExportFormat createFormat(

            ExportEntity entity,

            ExportType type
    ) {

        return switch (entity) {

            case USER -> switch (type) {

                case CSV -> new UserCsvExportFormat();

                default -> throw new IllegalArgumentException(
                        "Unsupported export type for USER"
                );
            };

            case FLIGHT -> switch (type) {

                case CSV -> new FlightCsvExportFormat();

                case JSON -> new FlightJsonExportFormat();

                case XML -> new FlightXmlExportFormat();

                case DOC -> new FlightDocExportFormat();

                default -> throw new IllegalArgumentException(
                        "Unsupported export type for FLIGHT"
                );
            };

            case TICKET -> switch (type) {

                case CSV -> new TicketCsvExportFormat();

                case JSON -> new TicketJsonExportFormat();

                case XML -> new TicketXmlExportFormat();

                case DOC -> new TicketDocExportFormat();

                default -> throw new IllegalArgumentException(
                        "Unsupported export type for TICKET"
                );
            };
        };
    }
}