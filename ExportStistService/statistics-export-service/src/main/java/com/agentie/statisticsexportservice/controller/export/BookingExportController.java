package com.agentie.statisticsexportservice.controller.export;

import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.service.export.BookingExportService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/export/tickets")
public class BookingExportController {

    private final BookingExportService
            bookingExportService;

    public BookingExportController(
            BookingExportService bookingExportService
    ) {

        this.bookingExportService =
                bookingExportService;
    }

    @GetMapping("/{type}")
    public String exportTickets(

            @PathVariable ExportType type
    ) {

        return bookingExportService
                .exportTickets(type);
    }
}