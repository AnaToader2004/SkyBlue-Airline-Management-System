package com.agentie.notificationservice.domain.implementor;

public interface NotificationSender {

    //defineste operatia de implementare
    void sendMessage(
            String receiver,
            String message
    );
}