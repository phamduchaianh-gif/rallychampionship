package main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ChampionshipManager {
    // singleton instance
    private static ChampionshipManager instance;

    // static counters
    private static int total_drivers = 0;
    private static int total_races = 0;

    // attribute
    private List<Driver> drivers;
    private List<RaceResult> race_results;

    // constructor - private so nobody can call new ChampionshipManager()
    private ChampionshipManager() {
        drivers = new ArrayList<>();
        race_results = new ArrayList<>();
    }

    // get the single instance
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    // method - register a driver
    public void registerDriver(Driver driver) {
        drivers.add(driver);
        total_drivers++;
    }

    // method - add a race result
    public void addRaceResult(RaceResult result) {
        race_results.add(result);
        total_races++;
    }

    // static method - get standings sorted by points
    public static List<Driver> getChampionshipStandings() {
        List<Driver> sorted = new ArrayList<>(getInstance().drivers);
        sorted.sort(Comparator.comparingInt(Driver::getTotalPoints).reversed());
        return sorted;
    }

    // static method - get the leading driver
    public static Driver getLeadingDriver() {
        List<Driver> standings = getChampionshipStandings();
        return standings.isEmpty() ? null : standings.get(0);
    }

    // static method - calculate total points
    public static int calculateTotalPoints() {
        int total = 0;
        for (Driver d : getInstance().drivers) {
            total += d.getTotalPoints();
        }
        return total;
    }

    // getter
    public List<Driver> getDrivers() {
        return drivers;
    }

    public List<RaceResult> getRaceResults() {
        return race_results;
    }

    public static int getTotalDrivers() {
        return total_drivers;
    }

    public static int getTotalRaces() {
        return total_races;
    }
}
