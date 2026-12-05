package com.agentie.statisticsexportservice.controller.export;

import com.agentie.statisticsexportservice.domain.export.ExportType;

import com.agentie.statisticsexportservice.service.export.UserExportService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/export/users")
public class UserExportController {

    private final UserExportService
            userExportService;

    public UserExportController(
            UserExportService userExportService
    ) {

        this.userExportService =
                userExportService;
    }

    @GetMapping("/{type}")
    public String exportUsers(

            @PathVariable ExportType type
    ) {

        return userExportService
                .exportUsers(type);
    }
}