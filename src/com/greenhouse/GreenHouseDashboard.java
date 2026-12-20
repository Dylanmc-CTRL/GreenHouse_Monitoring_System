package com.greenhouse;

import com.greenhouse.model.GreenhouseZone;
import com.greenhouse.model.HumidityZone;
import com.greenhouse.model.LightSensorData;
import com.greenhouse.model.TemperatureZone;
import com.greenhouse.model.PlantGroup;
import java.util.Arrays;
import java.util.List;

public class GreenHouseDashboard {

    public static void main(String[] args) {
        System.out.println("Greenhouse Monitoring System");
        System.out.println();
        checkTemperatures();
        System.out.println();
        checkLight();
        System.out.println();
        checkHumidity();
        System.out.println();
        checkWaterLevels();
    }

    private static void checkTemperatures() {
        TemperatureZone zone = new TemperatureZone("Propagation Zone", 15.0, 30.0);
        List<Double> readings = Arrays.asList(18.5, 32.5, 12.0);

        System.out.println("Temperature (" + "Propagation Zone" + ")");
        for (double t : readings) {
            zone.recordReading(t);
            System.out.println(t + "°C: " + zone.evaluateTemperature(t));
        }
    }
    
    private static void checkHumidity() {
        HumidityZone zone = new HumidityZone("Tomato Zone", 60.0, 80.0);
        List<Double> readings = Arrays.asList(68.0, 85.0, 55.0, 120.0);

        System.out.println("Humidity (" + zone.getZoneName() + ")");
        for (double h : readings) {
            zone.recordReading(h);
            System.out.println(h + "%: " + zone.evaluateHumidity(h));
        }
    }

    private static void checkLight() {
        GreenhouseZone tomatoZone = new GreenhouseZone("Tomato Zone", 5000.0);
        List<LightSensorData> readings = Arrays.asList(
                new LightSensorData("SEN-01", "Tomato Zone", 4200.0, true),
                new LightSensorData("SEN-03", "Orchid Corner", 0.0, false)
        );

        System.out.println("Light levels");
        for (LightSensorData r : readings) {
            String status = tomatoZone.evaluateLight(r);
            System.out.println(r.getSensorId() + " (" + r.getAreaName() + "): " + status);
        }
        System.out.println("Readings saved: " + tomatoZone.getLightHistory().size());
    }
    
    private static void checkWaterLevels() {
        TemperatureZone zone = new TemperatureZone("Propagation Zone", 15.0, 30.0);
        double currentTemp = 24.0;
        List<PlantGroup> plants = Arrays.asList(
                new PlantGroup("Tomatoes", 72.0, 30.0),
                new PlantGroup("Peppers", 20.0, 30.0)
        );

        System.out.println("Water levels (temperature " + currentTemp + "C: "
                + zone.evaluateTemperature(currentTemp) + ")");
        for (PlantGroup p : plants) {
            String flag = p.needsAttention() ? "  <-- NEEDS WATER" : "";
            System.out.println(p.getName() + ": " + p.getWaterLevel() + "% " + p.getWaterStatus() + flag);
        }
    }
    
}