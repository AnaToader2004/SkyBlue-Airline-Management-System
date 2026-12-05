package com.agentie.statisticsexportservice.service.export;

import com.agentie.statisticsexportservice.domain.export.ExportEntity;
import com.agentie.statisticsexportservice.domain.export.ExportFormat;
import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.domain.export.UserExport;

import com.agentie.statisticsexportservice.domain.export.dto.UserDTO;

import com.agentie.statisticsexportservice.domain.export.factory.ExportFormatFactory;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class UserExportService {

    private final RestTemplate restTemplate =
            new RestTemplate();

    private final ExportFormatFactory
            exportFormatFactory;

    public UserExportService(
            ExportFormatFactory exportFormatFactory
    ) {

        this.exportFormatFactory =
                exportFormatFactory;
    }

    // =========================
    // GET USERS
    // =========================
    public List<UserDTO> getUsers() {

        try {
            String url =
                    "http://localhost:8080/api/users";

            UserDTO[] users =
                    restTemplate.getForObject(
                            url,
                            UserDTO[].class
                    );

            if (users == null) {

                return List.of();
            }

            return Arrays.asList(users);

        } catch (Exception e) {

            return List.of();
        }
    }

    // =========================
    // EXPORT USERS
    // =========================
    public String exportUsers(
            ExportType type
    ) {

        ExportFormat format =
                exportFormatFactory.createFormat(

                        ExportEntity.USER,

                        type
                );

        UserExport export =
                new UserExport(
                        format,
                        getUsers()
                );

        return export.export();
    }
}