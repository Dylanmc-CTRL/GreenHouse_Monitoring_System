package com.greenhouse.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PlantGroupTest {

    @Test
    void healthyWaterLevelIsOk() {
        // Tomatoes have 75% water; below 30% counts as low
        PlantGroup tomatoes = new PlantGroup("Tomatoes", 75.0, 30.0);

        assertEquals("OK", tomatoes.getWaterStatus());
    }

    @Test
    void lowWaterLevelIsLow() {
        PlantGroup peppers = new PlantGroup("Peppers", 15.0, 30.0);

        assertEquals("LOW", peppers.getWaterStatus());
    }
    
    @Test
    void waterExactlyAtThresholdIsLow() {
        PlantGroup herbs = new PlantGroup("Herbs", 30.0, 30.0);
        assertEquals("LOW", herbs.getWaterStatus());
}
    
}