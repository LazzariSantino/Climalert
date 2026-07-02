package com.example.climalert.service;

import com.example.climalert.model.WeatherRecord;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService {

    private final JavaMailSender mailSender;

    public EmailNotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendAlertEmail(WeatherRecord record) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("admin@clima.com", "emergencias@clima.com", "meteorologia@clima.com");
        message.setSubject("Alerta Climática");
        message.setText(String.format(
                "¡Alerta Climática! Nuevo registro meteorológico:\n\n" +
                        "Ubicación: %s\n" +
                        "Temperatura: %.1f°C\n" +
                        "Humedad: %d%%\n" +
                        "Fecha y Hora: %s\n",
                record.getLocation(),
                record.getTemperature(),
                record.getHumidity(),
                record.getTimestamp().toString()
        ));
        mailSender.send(message);
    }
}
