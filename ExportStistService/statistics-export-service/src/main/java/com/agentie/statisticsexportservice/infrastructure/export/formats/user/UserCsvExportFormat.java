package com.agentie.statisticsexportservice.infrastructure.export.formats.user;

import com.agentie.statisticsexportservice.domain.export.ExportData;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.UserExport;

import com.agentie.statisticsexportservice.domain.export.dto.UserDTO;

public class UserCsvExportFormat
        implements ExportFormat {

    @Override
    public ExportType getType() {

        return ExportType.CSV;
    }

    @Override
    public String export(
            ExportData data
    ) {

        UserExport export =
                (UserExport) data;

        StringBuilder csv =
                new StringBuilder();

        csv.append(
                "UserID,Username,Email,Role\n"
        );

        for (
                UserDTO user :
                export.getUsers()
        ) {

            csv.append(
                            user.getId()
                    ).append(",")

                    .append(
                            user.getUsername()
                    ).append(",")

                    .append(
                            user.getEmail()
                    ).append(",")

                    .append(
                            user.getTipUtilizator()
                    ).append("\n");
        }

        return csv.toString();
    }
}