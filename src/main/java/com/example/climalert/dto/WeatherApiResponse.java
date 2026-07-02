package com.example.climalert.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WeatherApiResponse(Location location, Current current) {
    public record Location(String name) {
    }

    public record Current(@JsonProperty("temp_c") Double tempC, Integer humidity) {
    }
}
