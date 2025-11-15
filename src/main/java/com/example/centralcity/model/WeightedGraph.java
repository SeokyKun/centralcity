package com.example.centralcity.model;

import java.util.HashMap;
import java.util.Map;

public class WeightedGraph {
    private int n;
    private City[] cities;
    private Map<String, Integer> nameToIdx;
    private double[][] weight;

    public WeightedGraph(City[] cities) {
        this.n = cities.length;
        this.cities = cities;
        this.nameToIdx = new HashMap<>();
        this.weight = new double[n][n];

        // 이름 -> 인덱스
        for (int i = 0; i < n; i++) {
            nameToIdx.put(cities[i].getName(), i);
        }

        // 모든 쌍 거리 계산
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    weight[i][j] = 0.0;
                } else {
                    weight[i][j] = distance(cities[i], cities[j]);
                }
            }
        }
    }

    private double distance(City a, City b) {
        double dx = a.getLat() - b.getLat();
        double dy = a.getLon() - b.getLon();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public int getSize() {
        return n;
    }

    public City getCity(int index) {
        return cities[index];
    }

    public City[] getAllCities() {
        return cities;
    }

    public Integer getIndexByName(String name) {
        return nameToIdx.get(name);
    }
}
