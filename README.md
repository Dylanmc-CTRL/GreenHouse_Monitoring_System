# Greenhouse Monitoring System

This system was created to give greenhouse operators an easier time checking on a greenhouse. Instead of going into the physical greenhouse and having to measure everything manually, this system allows them to check all operations inside the greenhouse before even having to go in.

## Features
- **Temperature** (GMS-1): Measures the temperature currently inside the greenhouse. It has a minimum and maximum threshold, so if the temperature rises too high or drops too low, the operator gets a visible warning.
- **Light levels** (GMS-5): Checks light sensor readings against a minimum light level for each zone. It shows LOW LIGHT if plants might be shaded, and NO DATA if a sensor isn't working.
- **Humidity** (GMS-2): Measures humidity against a safe range and shows TOO DRY, TOO HUMID or OPTIMAL. Readings are saved so trends can be reviewed, and impossible readings (below 0% or above 100%) are shown as SENSOR FAULT.
- **Water levels** (GMS-3): Shows the water level of each plant group alongside the current temperature. Any plant at or below its low threshold is marked LOW and flagged as needing water.
- **Bug fix** (GMS-8): Light readings were never being saved in the zone's history. The light check was moved into `GreenhouseZone.evaluateLight()`, which now saves each valid reading, and a regression test makes sure it stays fixed.

## How to run
Open the project in Eclipse and run `GreenHouseDashboard.java` as a Java Application.

## How to test
Right-click the `test` folder → Run As → JUnit Test. There are 9 JUnit 5 tests.

## Testing approach
I used Test-Driven Development for humidity, water levels and the light history bug. For each one of these I wrote the JUnit tests first and committed them failing (RED), then wrote the code to make them pass (GREEN). For humidity and the bug fix I then tidied the code up while keeping the tests passing (REFACTOR). Each step is a separate commit so you can follow it in the history. The tests cover normal readings, boundary values and invalid readings like a broken sensor, and the light test checks that the history bug doesn't come back.

## Known limitations
- The readings are made up; none of the sensors used are real.
- The data isn't saved when you close the application. The data is also static and doesn't change.
- Soil pH (GMS-4) and changing conditions (GMS-6) are not done yet.