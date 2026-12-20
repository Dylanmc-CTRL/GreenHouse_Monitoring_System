package com.greenhouse.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class HumidityZoneTest {

    @Test
    void humidityAboveMaxIsTooHumid() {
        // Arrange: a zone where 60–80% is safe
        HumidityZone zone = new HumidityZone("Tomato Zone", 60.0, 80.0);

        // Act: check a reading that's too high
        String result = zone.evaluateHumidity(85.0);

        // Assert: we expect TOO HUMID
        assertEquals("TOO HUMID", result);
    }
    
    @Test
    void humidityBelowMinIsTooDry() {
        // Arrange: a zone where 60–80% is safe
        HumidityZone zone = new HumidityZone("Tomato Zone", 60.0, 80.0);

        // Act: check a reading that's too low
        String result = zone.evaluateHumidity(50.0);

        // Assert: we expect TOO DRY
        assertEquals("TOO DRY", result);
    }
    
    @Test
    void humidityInRangeIsOptimal() {
        // Arrange: a zone where 60–80% is safe
        HumidityZone zone = new HumidityZone("Tomato Zone", 60.0, 80.0);

        // Act: check a reading is inside the range
        String result = zone.evaluateHumidity(70.0);

        // Assert: we expect OPTIMAL
        assertEquals("OPTIMAL", result);
    }
    
    @Test
    void readingsAreStoredInHistory() {
        HumidityZone zone = new HumidityZone("Tomato Zone", 60.0, 80.0);

        zone.recordReading(65.0);
        zone.recordReading(70.0);

        assertEquals(2, zone.getHumidityHistory().size());
    }

    @Test
    void impossibleReadingIsSensorFault() {
        HumidityZone zone = new HumidityZone("Tomato Zone", 60.0, 80.0);

        // A humidity sensor can only read 0–100%, so this means it's broken
        String result = zone.evaluateHumidity(120.0);

        assertEquals("SENSOR FAULT", result);
    }
    
}