package main;

public class GravelCar extends RallyCar {
    // attribute
    private double ground_clearance;

    // constructor
    public GravelCar(String make, String model, int horsepower, double ground_clearance) {
        super(make, model, horsepower);
        this.ground_clearance = ground_clearance;
    }

    // getter
    public double getGroundClearance() {
        return ground_clearance;
    }

    // method - gravel performance: power + suspension
    @Override
    public double calculatePerformance() {
        return (horsepower * 1.2) + (ground_clearance * 0.5);
    }

    @Override
    public String toString() {
        return "GravelCar: " + super.toString() + ", clearance=" + ground_clearance + "mm";
    }
}
