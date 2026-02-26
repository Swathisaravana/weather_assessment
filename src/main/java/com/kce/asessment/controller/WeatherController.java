package com.kce.asessment.controller;

import com.kce.asessment.model.Weather;
import com.kce.asessment.service.WeatherService;
import com.kce.asessment.service.CsvLoaderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private CsvLoaderService csvLoaderService;

    @PostMapping("/add")
    public Weather addWeather(@RequestBody Weather weather) {
        return weatherService.saveWeather(weather);
    }

    @GetMapping("/all")
    public List<Weather> getAllWeather() {
        return weatherService.getAllWeather();
    }

    @GetMapping("/load-csv")
    public String loadCsv() {
        csvLoaderService.loadCsv();
        return "CSV Loaded Successfully!";
    }
}