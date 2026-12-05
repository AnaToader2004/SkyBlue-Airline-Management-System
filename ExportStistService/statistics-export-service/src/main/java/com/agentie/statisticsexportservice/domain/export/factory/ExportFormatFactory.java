package com.agentie.statisticsexportservice.domain.export.factory;

import com.agentie.statisticsexportservice.domain.export.ExportEntity;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

public abstract class ExportFormatFactory {

    //implementare abstracta
    //orice factory trebuie sa stie sa creeze  un export fomat
    public abstract ExportFormat createFormat(ExportEntity entity, ExportType type);
}