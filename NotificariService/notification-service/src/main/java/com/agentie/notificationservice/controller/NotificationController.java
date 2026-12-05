package com.agentie.notificationservice.controller;

import com.agentie.notificationservice.domain.dto.NotificationRequestDTO;
import com.agentie.notificationservice.domain.dto.NotificationResponseDTO;

import com.agentie.notificationservice.service.NotificationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService
    ) {
        this.notificationService =
                notificationService;
    }

    @PostMapping
    public ResponseEntity<?> sendNotification(
            @RequestBody
            NotificationRequestDTO request
    ) {

        NotificationResponseDTO response =
                notificationService
                        .sendNotification(request);

        if (response.isSuccess()) {

            return ResponseEntity.ok(
                    response
            );
        }

        return ResponseEntity
                .badRequest()
                .body(response);
    }
}