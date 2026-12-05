package com.agentie.statisticsexportservice.domain.export;

//bridge

public abstract class ExportData {

    //reprezinta conceptul general de export
    //NU știe dacă exportul este CSV, DOC, JSON etc

    protected ExportFormat exportFormat;

    public ExportData(ExportFormat exportFormat) {

        this.exportFormat = exportFormat;
    }

    public ExportFormat getExportFormat() {
        return exportFormat;
    }

    public abstract String export();
}