package com.example.centralcity.controller;

import com.example.centralcity.model.City;
import com.example.centralcity.service.CityGraphService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DebugController {

    private final CityGraphService cityGraphService;

    public DebugController(CityGraphService cityGraphService) {
        this.cityGraphService = cityGraphService;
    }

    @GetMapping("/debug/cities-count")
    public String getCityCount() {
        City[] cities = cityGraphService.getAllCities();
        return "도시 개수: " + cities.length;
    }
}