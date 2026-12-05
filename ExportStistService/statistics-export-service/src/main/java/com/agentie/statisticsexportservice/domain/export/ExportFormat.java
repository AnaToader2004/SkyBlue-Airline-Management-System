package com.agentie.statisticsexportservice.domain.export;

public interface ExportFormat {

    ExportType getType();

    //orice format trebuie să știe să exporte date
    String export(ExportData exportData);
}