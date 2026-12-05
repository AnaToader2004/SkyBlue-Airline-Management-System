package com.agentie.notificationservice.domain.dto;

import com.agentie.notificationservice.domain.enums.NotificationChannel;

public class NotificationRequestDTO {

    private String email;

    private String phoneNumber;

    private String message;

    private NotificationChannel channel;

    public NotificationRequestDTO() {
    }

    public NotificationRequestDTO(
            String email,
            String phoneNumber,
            String message,
            NotificationChannel channel
    ) {
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.message = message;
        this.channel = channel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(
            String email
    ) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(
            String phoneNumber
    ) {
        this.phoneNumber = phoneNumber;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(
            String message
    ) {
        this.message = message;
    }

    public NotificationChannel getChannel() {
        return channel;
    }

    public void setChannel(
            NotificationChannel channel
    ) {
        this.channel = channel;
    }
}