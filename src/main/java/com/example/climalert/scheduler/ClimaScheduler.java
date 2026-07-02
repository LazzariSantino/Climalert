package com.example.climalert.scheduler;

import com.example.climalert.model.WeatherRecord;
import com.example.climalert.repository.WeatherRecordRepository;
import com.example.climalert.service.EmailNotificationService;
import com.example.climalert.service.WeatherService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ClimaScheduler {

    private final WeatherService weatherService;
    private final WeatherRecordRepository weatherRecordRepository;
    private final EmailNotificationService emailNotificationService;

    public ClimaScheduler(WeatherService weatherService, WeatherRecordRepository weatherRecordRepository, EmailNotificationService emailNotificationService) {
        this.weatherService = weatherService;
        this.weatherRecordRepository = weatherRecordRepository;
        this.emailNotificationService = emailNotificationService;
    }

    @Scheduled(fixedRateString = "300000") // 5 minutes
    public void fetchWeatherTask() {
        weatherService.fetchAndSaveCurrentWeather("Buenos Aires, Argentina");
    }

    @Scheduled(fixedRateString = "60000") // 1 minute
    public void analyzeWeatherTask() {
        Optional<WeatherRecord> lastRecordOpt = weatherRecordRepository.findTopByOrderByTimestampDesc();
        lastRecordOpt.ifPresent(record -> {
            if (record.getTemperature() > 35 || record.getHumidity() > 60) {
                emailNotificationService.sendAlertEmail(record);
            }
        });
    }
}
