package com.greenhouse.model;

import java.util.ArrayList;
import java.util.List;

public class HumidityZone {
	private static final double MIN_POSSIBLE_HUMIDITY = 0.0;
    private static final double MAX_POSSIBLE_HUMIDITY = 100.0;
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
        if (!isValidReading(currentHumidity)) return "SENSOR FAULT";
        if (currentHumidity > maxThreshold) return "TOO HUMID";
        if (currentHumidity < minThreshold) return "TOO DRY";
        return "OPTIMAL";
    }
    
    private boolean isValidReading(double humidity) {
        return humidity >= MIN_POSSIBLE_HUMIDITY && humidity <= MAX_POSSIBLE_HUMIDITY;
    }

    public String getZoneName() { return zoneName; }
    public double getMinThreshold() { return minThreshold; }
    public double getMaxThreshold() { return maxThreshold; }
    public List<Double> getHumidityHistory() { return humidityHistory; }
}
