package com.agentie.notificationservice.domain.abstraction;

import com.agentie.notificationservice.domain.implementor.NotificationSender;

public class UserUpdatedNotification extends Notification {

    public UserUpdatedNotification(
            NotificationSender sender,
            String receiver,
            String message
    ) {
        super(
                sender,
                receiver,
                message
        );
    }

    //definim comportamentul
    @Override
    public void send() {

        sender.sendMessage(
                receiver,
                message
        );
    }
}