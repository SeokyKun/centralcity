package com.example.centralcity.model;

public class City {

    private String name;
    private double lat; // 위도
    private double lon; // 경도

    // ⚠ JSON에서 값을 채워넣으려면 기본 생성자가 꼭 필요함
    public City() {
    }

    public City(String name, double lat, double lon) {
        this.name = name;
        this.lat = lat;
        this.lon = lon;
    }

    public String getName() {
        return name;
    }

    public double getLat() {
        return lat;
    }

    public double getLon() {
        return lon;
    }

}
