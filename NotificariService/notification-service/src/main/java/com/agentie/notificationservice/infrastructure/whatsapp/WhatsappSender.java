package com.agentie.notificationservice.infrastructure.whatsapp;

import com.agentie.notificationservice.domain.implementor.NotificationSender;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class WhatsappSender implements NotificationSender {

    @Value("${twilio.whatsapp.number}")
    private String twilioNumber;

    @Override
    public void sendMessage(
            String receiver,
            String message
    ) {

        Message.creator(
                new PhoneNumber(
                        "whatsapp:" + receiver
                ),
                new PhoneNumber(
                        "whatsapp:" + twilioNumber
                ),
                message
        ).create();
    }
}