package com.agentie.notificationservice.service;

import com.agentie.notificationservice.domain.abstraction.Notification;
import com.agentie.notificationservice.domain.abstraction.UserUpdatedNotification;

import com.agentie.notificationservice.domain.dto.NotificationRequestDTO;
import com.agentie.notificationservice.domain.dto.NotificationResponseDTO;

import com.agentie.notificationservice.domain.enums.NotificationChannel;

import com.agentie.notificationservice.domain.implementor.NotificationSender;

import com.agentie.notificationservice.infrastructure.email.EmailSender;
import com.agentie.notificationservice.infrastructure.whatsapp.WhatsappSender;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final EmailSender emailSender;

    private final WhatsappSender whatsappSender;

    public NotificationService(
            EmailSender emailSender,
            WhatsappSender whatsappSender
    ) {
        this.emailSender = emailSender;
        this.whatsappSender = whatsappSender;
    }

    public NotificationResponseDTO sendNotification(
            NotificationRequestDTO request
    ) {

        try {

            NotificationSender sender;

            String receiver;


            if (request.getChannel()
                    == NotificationChannel.EMAIL) {

                sender = emailSender;

                receiver = request.getEmail();

            } else {

                sender = whatsappSender;

                receiver = request.getPhoneNumber();
            }


            Notification notification =
                    new UserUpdatedNotification(
                            sender,
                            receiver,
                            request.getMessage()
                    );


            notification.send();

            return new NotificationResponseDTO(
                    true,
                    "Notificare trimisă!"
            );

        } catch (Exception e) {

            return new NotificationResponseDTO(
                    false,
                    e.getMessage()
            );
        }
    }
}