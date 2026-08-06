package com.launchcode.practice_weather_dashboard.models;

import java.util.List;

public class WeatherResponseDTO {

    //JSON response calls city field "name".
    private String name;
    private MainWeather main;
    private List<WeatherCondition> weather;

    public WeatherResponseDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MainWeather getMain() {
        return main;
    }

    public void setMain(MainWeather main) {
        this.main = main;
    }

    public List<WeatherCondition> getWeather() {
        return weather;
    }

    public void setWeather(List<WeatherCondition> weather) {
        this.weather = weather;
    }
}
