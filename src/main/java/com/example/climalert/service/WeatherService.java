package com.example.climalert.service;

import com.example.climalert.dto.WeatherApiResponse;
import com.example.climalert.model.WeatherRecord;
import com.example.climalert.repository.WeatherRecordRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDateTime;

@Service
public class WeatherService {

    private final WeatherRecordRepository weatherRecordRepository;
    private final RestTemplate restTemplate;

    @Value("${weatherapi.url}")
    private String weatherApiUrl;

    @Value("${weatherapi.key}")
    private String weatherApiKey;

    public WeatherService(WeatherRecordRepository weatherRecordRepository, RestTemplate restTemplate) {
        this.weatherRecordRepository = weatherRecordRepository;
        this.restTemplate = restTemplate;
    }

    public WeatherRecord fetchAndSaveCurrentWeather(String city) {
        String url = UriComponentsBuilder
                .fromUriString(weatherApiUrl)
                .path("/current.json")
                .queryParam("key", weatherApiKey)
                .queryParam("q", city)
                .toUriString();

        WeatherApiResponse response = restTemplate.getForObject(url, WeatherApiResponse.class);

        if (response != null && response.location() != null && response.current() != null) {
            WeatherRecord record = new WeatherRecord(
                    response.location().name(),
                    response.current().tempC(),
                    response.current().humidity(),
                    LocalDateTime.now()
            );
            return weatherRecordRepository.save(record);
        }
        return null;
    }
}
