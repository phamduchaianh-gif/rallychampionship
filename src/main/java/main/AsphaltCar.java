package main;

public class AsphaltCar extends RallyCar {
    // attribute
    private double downforce;

    // constructor
    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower);
        this.downforce = downforce;
    }

    // getter
    public double getDownforce() {
        return downforce;
    }

    // method - asphalt performance: power + aerodynamics
    @Override
    public double calculatePerformance() {
        return (horsepower * 1.5) + (downforce * 0.8);
    }

    @Override
    public String toString() {
        return "AsphaltCar: " + super.toString() + ", downforce=" + downforce + "kg";
    }
}
