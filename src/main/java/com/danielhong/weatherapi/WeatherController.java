package com.danielhong.weatherapi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    // Constructor injection (recommended in Spring)
    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    /**
     * GET endpoint to fetch weather for a city.
     * Example: /api/weather?city=Boston
     */

    @GetMapping
    public ResponseEntity<?> getWeather(@RequestParam String city) {
        if (city == null || city.isBlank()) {
            return ResponseEntity.badRequest().body("City parameter is required");
        }

        try {
            Object weatherData = weatherService.getWeather(city);
            return ResponseEntity.ok(weatherData);
        } catch (Exception e) {
            // Handle errors gracefully
            return ResponseEntity.status(500)
                    .body("Error fetching weather: " + e.getMessage());
        }
    }
}
