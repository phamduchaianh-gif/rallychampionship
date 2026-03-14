package main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChampionshipStatistics {
    // private constructor - no need to create object, all methods are static
    private ChampionshipStatistics() {}

    // method - calculate average points per driver
    public static double calculateAveragePoints(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) return 0;

        int total = 0;
        for (Driver d : drivers) {
            total += d.getTotalPoints();
        }
        return (double) total / drivers.size();
    }

    // method - find country with most total points
    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) return "N/A";

        Map<String, Integer> country_points = new HashMap<>();
        for (Driver d : drivers) {
            String country = d.getCountry();
            country_points.put(country, country_points.getOrDefault(country, 0) + d.getTotalPoints());
        }

        String best = null;
        int max = -1;
        for (Map.Entry<String, Integer> entry : country_points.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                best = entry.getKey();
            }
        }
        return best;
    }

    // method - count total races
    public static int countTotalRaces(List<RaceResult> results) {
        return (results == null) ? 0 : results.size();
    }
}
