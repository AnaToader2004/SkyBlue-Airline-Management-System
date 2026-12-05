package com.agentie.notificationservice.domain.abstraction;

import com.agentie.notificationservice.domain.implementor.NotificationSender;

public abstract class Notification {

    protected NotificationSender sender;

    protected String receiver;

    protected String message;

    //ce trebuie sa contina fiecare notificare
    public Notification(
            NotificationSender sender,
            String receiver,
            String message
    ) {
        this.sender = sender;
        this.receiver = receiver;
        this.message = message;
    }

    public abstract void send();
}