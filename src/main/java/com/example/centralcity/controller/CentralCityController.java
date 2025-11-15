package com.example.centralcity.controller;

import com.example.centralcity.model.City;
import com.example.centralcity.service.CityGraphService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CentralCityController {

    private final CityGraphService cityGraphService;

    public CentralCityController(CityGraphService cityGraphService) {
        this.cityGraphService = cityGraphService;
    }

    @GetMapping("/")
    public String chooseCities(Model model) {
        City[] cities = cityGraphService.getAllCities();
        model.addAttribute("cities", cities);
        // 에러 메시지가 없는 경우를 위해 null 추가
        if (!model.containsAttribute("errorMessage")) {
            model.addAttribute("errorMessage", null);
        }
        return "chooseCities";
    }

    @PostMapping("/calculate")
    public String calculate(
            @RequestParam(value = "selectedCities", required = false) List<String> selectedCities,
            Model model
    ) {
        // 1) 아무 것도 안 골랐거나 1개만 선택한 경우
        if (selectedCities == null || selectedCities.size() < 2) {
            City[] cities = cityGraphService.getAllCities();
            model.addAttribute("cities", cities);
            model.addAttribute("errorMessage", "도시는 최소 2개 이상 선택해주세요.");
            return "chooseCities";
        }

        // 2) 중앙 도시 계산
        City result = cityGraphService.findCentralCity(selectedCities);

        model.addAttribute("selectedCities", selectedCities);
        model.addAttribute("result", result);

        return "result";
    }
}