package com.danielhong.weatherapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Service
public class WeatherService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${weather.api.key}")
    private String apiKey;

    public WeatherService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Object getWeather(String city) {
        // Normalize the city name to lowercase
        String cacheKey = city.toLowerCase();

        // Check Redis for cached data
        Object cached = redisTemplate.opsForValue().get(cacheKey);
        if (cached != null) {
            System.out.println("Cache HIT for " + city);
            return cached;
        }

        // Cache miss: Call Visual Crossing API
        String url = String.format(
                "https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/%s?key=%s",
                city, apiKey
        );

        Object response = restTemplate.getForObject(url, Object.class);

        // Save result to Redis with TTL (12 hours)
        redisTemplate.opsForValue().set(cacheKey, response, Duration.ofHours(12));

        System.out.println("Cache SET for " + city + " (expires in 12 hours)");
        return response;
    }
}

