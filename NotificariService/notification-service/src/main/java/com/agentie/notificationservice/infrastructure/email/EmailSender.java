package com.agentie.notificationservice.infrastructure.email;

import com.agentie.notificationservice.domain.implementor.NotificationSender;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailSender implements NotificationSender {


    private final JavaMailSender mailSender;

    public EmailSender(
            JavaMailSender mailSender
    ) {
        this.mailSender = mailSender;
    }

    //aici sunt implementata concrete metoda
    @Override
    public void sendMessage(
            String receiver,
            String message
    ) {

        SimpleMailMessage mail =
                new SimpleMailMessage();

        mail.setFrom("anatoader826@gmail.com");

        mail.setTo(receiver);

        mail.setSubject(
                "Actualizare cont"
        );

        mail.setText(message);

        mailSender.send(mail);
    }
}