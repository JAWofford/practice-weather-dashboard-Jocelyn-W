package com.launchcode.practice_weather_dashboard.services;

import com.launchcode.practice_weather_dashboard.models.WeatherResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherService {

    private final RestClient restClient;
    private final String apiKey;

    public WeatherService(
            @Value("${weather.api.key}") String apiKey,
            @Value("${weather.api.baseurl}") String baseUrl
    ) {
        this.apiKey = apiKey;
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public WeatherResponseDTO getWeather(String city) {

        //restClient.get makes and HTTP GET request
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/weather")
                        .queryParam("q", city)
                        .queryParam("units", "imperial")
                        .queryParam("appid", apiKey)
                        .build())
                .retrieve()
                .body(WeatherResponseDTO.class);
    }

}
