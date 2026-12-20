package com.greenhouse.model;

import java.util.ArrayList;
import java.util.List;

public class GreenhouseZone {
    private String areaName;
    private double minimumLightThreshold;
    private List<Double> lightHistory;

    public GreenhouseZone(String areaName, double minimumLightThreshold) {
        this.areaName = areaName;
        this.minimumLightThreshold = minimumLightThreshold;
        this.lightHistory = new ArrayList<>();
    }

    public void addReading(double lux) { lightHistory.add(lux); }
    public String getAreaName() { return areaName; }
    public double getMinimumLightThreshold() { return minimumLightThreshold; }
    public String evaluateLight(LightSensorData reading) {
        if (!reading.isAvailable()) {
            return "NO DATA";                 // broken sensor: don't save a fake 0
        }
        addReading(reading.getLightLevelLux());   // ← the actual bug fix: save it
        if (reading.getLightLevelLux() < minimumLightThreshold) {
            return "LOW LIGHT";
        }
        return "OK";
    }
    public List<Double> getLightHistory() { return lightHistory; }
    
}