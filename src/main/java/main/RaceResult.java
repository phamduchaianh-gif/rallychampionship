package main;

import java.util.List;

public interface RaceResult {
    // record a driver's result
    void recordResult(Driver driver, int position, int points);

    // get results
    List<Driver> getResults();

    String getRaceName();

    String getLocation();
}
