package com.greenhouse.model;

public class PlantGroup {
	
	private String name;
    private double waterLevel;
    private double lowThreshold;

    public PlantGroup(String name, double waterLevel, double lowThreshold) {
        this.name = name;
        this.waterLevel = waterLevel;
        this.lowThreshold = lowThreshold;
    }
    
    public String getWaterStatus() {
        if (waterLevel <= lowThreshold) return "LOW";
        return "OK";
    }
    
    public String getName() { return name; }
    public double getWaterLevel() { return waterLevel; }
    public boolean needsAttention() { return getWaterStatus().equals("LOW"); }
    
}