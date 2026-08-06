package com.launchcode.practice_weather_dashboard.controllers;

import com.launchcode.practice_weather_dashboard.models.WeatherResponseDTO;
import com.launchcode.practice_weather_dashboard.services.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/")
    public String showForm() {

        return """
                <html>
                <head>
                    <title>Weather Dashboard</title>
                </head>
                <body>
                    <h1>Weather Dashboard</h1>

                    <form action="/weather" method="get">
                        <label for="city">Enter a city:</label>
                        <input type="text" id="city" name="city" required>

                        <button type="submit">Get Weather</button>
                    </form>
                </body>
                </html>
                """;
    }

    @GetMapping("/weather")
    public String getWeather(@RequestParam String city) {

      try {
          WeatherResponseDTO weather = weatherService.getWeather(city);

          return """
                  <html>
                  <head>
                      <title>Current Weather</title>
                  </head>
                  <body>
                  
                      <h1>Current Weather</h1>
                  
                      <h2>%s</h2>
                  
                      <img src="https://openweathermap.org/img/wn/%s@2x.png"
                           alt="Weather Icon">
                  
                      <p><strong>Conditions:</strong> %s</p>
                  
                      <p><strong>Temperature:</strong> %.1f °F</p>
                  
                      <p><strong>Humidity:</strong> %d%%</p>
                  
                      <br>
                  
                      <a href="/">Check another city</a>
                  
                  </body>
                  </html>
                  """.formatted(
                  weather.getName(),
                  weather.getWeather().get(0).getIcon(),
                  weather.getWeather().get(0).getDescription(),
                  weather.getMain().getTemp(),
                  weather.getMain().getHumidity()
          );
      }catch (Exception e) {
          return """
                  <html>
                  <head>
                      <title>Error</title>
                  </head>
                  <body>
                      <h1>Weather Not Found</h1>
                      <p>Could not retrieve weather data for the city: %s</p>
                      <p>Please check the spelling or try another city.</p>
                      <a href="/">Try again</a>
                  </body>
                  </html>
                  """.formatted(city);
      }
    }
}