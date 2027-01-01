package com.weather.model;

public record Weather(
        String city,
        String state,
        int temperatureC,
        String condition,
        int humidity,
        int windSpeedKmh
) {
}
