package com.example.centralcity.service;

import com.example.centralcity.model.CentralCityFinder;
import com.example.centralcity.model.City;
import com.example.centralcity.model.WeightedGraph;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class CityGraphService {

    private final WeightedGraph graph;

    public CityGraphService() {
        try {
            // Jackson ObjectMapper 사용 (Spring Web에 기본 포함됨)
            ObjectMapper mapper = new ObjectMapper();

            // src/main/resources/cities.json 읽기
            InputStream is = getClass().getResourceAsStream("/cities.json");
            if (is == null) {
                throw new IllegalStateException("cities.json 파일을 찾을 수 없습니다.");
            }

            City[] cities = mapper.readValue(is, City[].class);

            this.graph = new WeightedGraph(cities);
        } catch (Exception e) {
            throw new RuntimeException("cities.json 로드 중 오류 발생", e);
        }
    }

    public City[] getAllCities() {
        return graph.getAllCities();
    }

    public City findCentralCity(List<String> selectedNames) {
        List<Integer> indices = new ArrayList<>();

        for (String name : selectedNames) {
            Integer idx = graph.getIndexByName(name);
            if (idx != null) {
                indices.add(idx);
            }
        }

        if (indices.isEmpty()) {
            return null;
        }

        return CentralCityFinder.findCentralCityByCentroid(graph, indices);
    }

}
