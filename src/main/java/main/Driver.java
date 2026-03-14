package main;

public class Driver {
    // attribute
    private String name;
    private String country;
    private int total_point;
    private RallyCar car;

    // constructor
    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.car = car;
        this.total_point = 0;
    }

    // getter
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getTotalPoints() {
        return total_point;
    }

    public RallyCar getCar() {
        return car;
    }

    // setter
    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setCountry(String country) {
        if (country != null && !country.isEmpty()) {
            this.country = country;
        }
    }

    public void setCar(RallyCar car) {
        if (car != null) {
            this.car = car;
        }
    }

    // method
    public void addPoints(int points) {
        if (points > 0) {
            total_point += points;
        }
    }

    @Override
    public String toString() {
        return name + " (" + country + "): " + total_point + " points";
    }
}
