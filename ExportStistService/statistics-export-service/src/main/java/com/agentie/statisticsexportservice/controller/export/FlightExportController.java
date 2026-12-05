package com.agentie.statisticsexportservice.controller.export;

import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.service.export.FlightExportService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/export/flights")
public class FlightExportController {

    private final FlightExportService
            flightExportService;

    public FlightExportController(
            FlightExportService flightExportService
    ) {

        this.flightExportService =
                flightExportService;
    }

    @GetMapping("/{type}")
    public ResponseEntity<byte[]> exportFlights(

            @PathVariable ExportType type
    ) {

        String result =
                flightExportService
                        .exportFlights(type);

        String extension =
                type.name().toLowerCase();

        MediaType mediaType =
                switch (type) {

                    case JSON ->
                            MediaType.APPLICATION_JSON;

                    case XML ->
                            MediaType.APPLICATION_XML;

                    default ->
                            MediaType.TEXT_PLAIN;
                };

        return ResponseEntity.ok()

                .header(
                        HttpHeaders.CONTENT_DISPOSITION,

                        "attachment; filename=zboruri."
                                + extension
                )

                .contentType(mediaType)

                .body(
                        result.getBytes()
                );
    }
}