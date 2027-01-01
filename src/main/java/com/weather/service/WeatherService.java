package com.weather.service;

import com.weather.model.Weather;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class WeatherService {

    private final Map<String, Weather> weatherByCity;

    public WeatherService() {
        List<Weather> weatherData = List.of(
                new Weather("Mumbai", "Maharashtra", 29, "Humid", 78, 14),
                new Weather("Delhi", "Delhi", 24, "Hazy", 55, 10),
                new Weather("Bengaluru", "Karnataka", 22, "Partly cloudy", 68, 12),
                new Weather("Chennai", "Tamil Nadu", 31, "Sunny", 72, 16),
                new Weather("Kolkata", "West Bengal", 27, "Cloudy", 76, 9),
                new Weather("Hyderabad", "Telangana", 26, "Clear", 60, 11),
                new Weather("Ahmedabad", "Gujarat", 30, "Sunny", 42, 13),
                new Weather("Jaipur", "Rajasthan", 25, "Sunny", 38, 15),
                new Weather("Pune", "Maharashtra", 23, "Partly cloudy", 64, 10),
                new Weather("Lucknow", "Uttar Pradesh", 26, "Mist", 71, 8)
        );

        weatherByCity = weatherData.stream()
                .collect(Collectors.toUnmodifiableMap(
                        weather -> normalize(weather.city()),
                        Function.identity()
                ));
    }

    public List<Weather> findAll() {
        return List.copyOf(weatherByCity.values());
    }

    public Optional<Weather> findByCity(String city) {
        return Optional.ofNullable(weatherByCity.get(normalize(city)));
    }

    private String normalize(String city) {
        return city == null ? "" : city.trim().toLowerCase();
    }
}
