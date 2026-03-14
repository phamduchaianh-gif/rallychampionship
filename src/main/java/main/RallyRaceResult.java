package main;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RallyRaceResult implements RaceResult {
    // attribute
    private String race_name;
    private String location;
    private Map<Driver, Integer> result_map = new LinkedHashMap<>();
    private Map<Driver, Integer> points_map = new LinkedHashMap<>();

    // constructor
    public RallyRaceResult(String race_name, String location) {
        this.race_name = race_name;
        this.location = location;
    }

    // method - record result and add points to driver
    @Override
    public void recordResult(Driver driver, int position, int points) {
        result_map.put(driver, position);
        points_map.put(driver, points);
        driver.addPoints(points);
    }

    // getter
    @Override
    public List<Driver> getResults() {
        return new ArrayList<>(result_map.keySet());
    }

    @Override
    public String getRaceName() {
        return race_name;
    }

    @Override
    public String getLocation() {
        return location;
    }

    // method - print race results
    public void printResults() {
        System.out.println("Race: " + race_name + " (" + location + ")");
        for (Map.Entry<Driver, Integer> entry : result_map.entrySet()) {
            Driver driver = entry.getKey();
            int position = entry.getValue();
            int points = points_map.get(driver);
            System.out.println(" Position " + position + ": " + driver.getName() + " - " + points + " points");
        }
    }
}
