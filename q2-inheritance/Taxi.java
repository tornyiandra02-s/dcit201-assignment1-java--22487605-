
// Sandra Tornyi   22487605   Question 2
public class Taxi extends Vehicle {
    private final boolean airConditioned;
    private final double baseFare;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.baseFare = baseFare;
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = this.baseFare * km;
        return airConditioned ? fare * 1.20 : fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}

