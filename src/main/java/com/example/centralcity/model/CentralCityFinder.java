package com.example.centralcity.model;

import java.util.List;

public class CentralCityFinder {

    // 선택된 도시 인덱스들을 기반으로
    // 중심 좌표(평균 lat, lon)에 가장 가까운 도시를 찾는다.
    public static City findCentralCityByCentroid(
            WeightedGraph graph,
            List<Integer> selectedIndices
    ) {
        if (selectedIndices == null || selectedIndices.isEmpty()) {
            return null;
        }

        double sumLat = 0.0;
        double sumLon = 0.0;

        for (int idx : selectedIndices) {
            City c = graph.getCity(idx);
            sumLat += c.getLat();
            sumLon += c.getLon();
        }

        double avgLat = sumLat / selectedIndices.size();
        double avgLon = sumLon / selectedIndices.size();

        City bestCity = null;
        double bestDist = Double.MAX_VALUE;

        for (int i = 0; i < graph.getSize(); i++) {
            City c = graph.getCity(i);
            double dx = c.getLat() - avgLat;
            double dy = c.getLon() - avgLon;
            double dist = Math.sqrt(dx * dx + dy * dy);

            if (dist < bestDist) {
                bestDist = dist;
                bestCity = c;
            }
        }

        return bestCity;
    }

}
