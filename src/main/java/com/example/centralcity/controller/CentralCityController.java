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

    // CityGraphService: 도시 데이터 관리 및 중앙 도시 계산 로직 담당
    private final CityGraphService cityGraphService;

    public CentralCityController(CityGraphService cityGraphService) {
        this.cityGraphService = cityGraphService;
    }

    /**
     * 초기 화면 (도시 선택 페이지) 로드 핸들러
     */
    @GetMapping("/")
    public String chooseCities(Model model) {
        City[] cities = cityGraphService.getAllCities();
        model.addAttribute("cities", cities);

        // 에러 메시지 초기화 (null)
        if (!model.containsAttribute("errorMessage")) {
            model.addAttribute("errorMessage", null);
        }
        return "chooseCities"; // chooseCities.html 템플릿 반환
    }

    /**
     * 중앙 도시 계산 요청 처리 핸들러
     */
    @PostMapping("/calculate")
    public String calculate(
            // 선택된 도시 이름 리스트를 요청 파라미터로 받음
            @RequestParam(value = "selectedCities", required = false) List<String> selectedCities,
            Model model
    ) {
        // 1) 예외 처리: 도시는 최소 2개 이상 선택해야 함
        if (selectedCities == null || selectedCities.size() < 2) {
            City[] cities = cityGraphService.getAllCities();
            model.addAttribute("cities", cities);
            model.addAttribute("errorMessage", "도시는 최소 2개 이상 선택해주세요.");
            return "chooseCities"; // 선택 화면으로 돌아가 에러 메시지 출력
        }

        // 2) 중앙 도시 계산 로직 호출 (평균 위경도에 가장 가까운 도시 찾기)
        City result = cityGraphService.findCentralCity(selectedCities);

        model.addAttribute("selectedCities", selectedCities);
        model.addAttribute("result", result);

        // 3) 지도를 위해 결과 도시의 위경도 정보를 모델에 추가
        if (result != null) {
            model.addAttribute("resultLat", result.getLat());
            model.addAttribute("resultLon", result.getLon());
        }

        return "result"; // result.html 템플릿 반환
    }
}