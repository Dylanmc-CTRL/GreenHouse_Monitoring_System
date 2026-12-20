package com.greenhouse.model;

import java.util.ArrayList;
import java.util.List;

public class HumidityZone {
    private String zoneName;
    private double minThreshold;
    private double maxThreshold;
    private List<Double> humidityHistory;

    public HumidityZone(String zoneName, double minThreshold, double maxThreshold) {
        this.zoneName = zoneName;
        this.minThreshold = minThreshold;
        this.maxThreshold = maxThreshold;
        this.humidityHistory = new ArrayList<>();
    }

    public void recordReading(double humidity) { humidityHistory.add(humidity); }
    
    public String evaluateHumidity(double currentHumidity) {
        if (currentHumidity < 0 || currentHumidity > 100) return "SENSOR FAULT";
        if (currentHumidity > maxThreshold) return "TOO HUMID";
        if (currentHumidity < minThreshold) return "TOO DRY";
        return "OPTIMAL";
    }

    public String getZoneName() { return zoneName; }
    public double getMinThreshold() { return minThreshold; }
    public double getMaxThreshold() { return maxThreshold; }
    public List<Double> getHumidityHistory() { return humidityHistory; }
}
