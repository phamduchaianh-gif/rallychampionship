package main;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // get singleton instance
        ChampionshipManager championship = ChampionshipManager.getInstance();

        // create gravel cars for race 1
        RallyCar gravel_ogier = new GravelCar("Toyota", "GR Yaris", 380, 220);
        RallyCar gravel_rovanpera = new GravelCar("Toyota", "GR Yaris", 380, 225);
        RallyCar gravel_tanak = new GravelCar("Hyundai", "i20 N", 370, 215);
        RallyCar gravel_neuville = new GravelCar("Hyundai", "i20 N", 370, 210);

        // create asphalt cars for race 2
        RallyCar asphalt_ogier = new AsphaltCar("Toyota", "GR Yaris", 390, 180);
        RallyCar asphalt_rovanpera = new AsphaltCar("Toyota", "GR Yaris", 390, 185);
        RallyCar asphalt_tanak = new AsphaltCar("Hyundai", "i20 N", 375, 175);
        RallyCar asphalt_neuville = new AsphaltCar("Hyundai", "i20 N", 375, 178);

        // create drivers with gravel cars (dependency injection)
        Driver ogier = new Driver("Sébastien Ogier", "France", gravel_ogier);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", gravel_rovanpera);
        Driver tanak = new Driver("Ott Tänak", "Estonia", gravel_tanak);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", gravel_neuville);

        // register drivers
        championship.registerDriver(ogier);
        championship.registerDriver(rovanpera);
        championship.registerDriver(tanak);
        championship.registerDriver(neuville);

        // race 1 - Rally Finland (gravel)
        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyväskylä");
        race1.recordResult(ogier, 1, 25);
        race1.recordResult(tanak, 2, 18);
        race1.recordResult(rovanpera, 3, 15);
        race1.recordResult(neuville, 4, 12);
        championship.addRaceResult(race1);

        // switch cars between races
        ogier.setCar(asphalt_ogier);
        rovanpera.setCar(asphalt_rovanpera);
        tanak.setCar(asphalt_tanak);
        neuville.setCar(asphalt_neuville);

        // race 2 - Monte Carlo (asphalt)
        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        race2.recordResult(rovanpera, 1, 25);
        race2.recordResult(neuville, 2, 18);
        race2.recordResult(ogier, 3, 15);
        race2.recordResult(tanak, 4, 12);
        championship.addRaceResult(race2);

        // print standings
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        List<Driver> standings = ChampionshipManager.getChampionshipStandings();
        for (int i = 0; i < standings.size(); i++) {
            Driver d = standings.get(i);
            System.out.println(
                    (i + 1) + ". " + d.getName() + " (" + d.getCountry() + "): " + d.getTotalPoints() + " points");
        }

        // print leader
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver();
        if (leader != null) {
            System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");
        }

        // print statistics
        List<Driver> all_drivers = championship.getDrivers();
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipManager.getTotalRaces());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePoints(all_drivers));
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findMostSuccessfulCountry(all_drivers));
        System.out.println("Total Championship Points: " + ChampionshipManager.calculateTotalPoints());

        // print race results
        System.out.println("\n===== RACE RESULTS =====");
        race1.printResults();
        System.out.println();
        race2.printResults();

        // print car performance
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        RallyCar sample_gravel = new GravelCar("Toyota", "GR Yaris", 380, 220);
        RallyCar sample_asphalt = new AsphaltCar("Toyota", "GR Yaris", 390, 180);
        System.out.println("Gravel Car Performance: " + sample_gravel.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + sample_asphalt.calculatePerformance());
    }
}
