package com.greenhouse.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GreenhouseZoneTest {

    @Test
    void checkedReadingIsSavedInHistory() {
        GreenhouseZone zone = new GreenhouseZone("Tomato Zone", 5000.0);
        LightSensorData reading = new LightSensorData("SEN-01", "Tomato Zone", 4200.0, true);

        zone.evaluateLight(reading);

        assertEquals(1, zone.getLightHistory().size());
    }
}