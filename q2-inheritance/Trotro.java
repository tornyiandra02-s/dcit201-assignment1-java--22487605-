//Sanadra Tornyi    22487605   Question 2
abstract class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    protected final double baseFare;

    protected Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public abstract double calculateFare(double km);

    public String getDetails() {
        return "Registration: " + registrationNumber + " | Capacity: " + capacity
                + " | Base fare: " + baseFare;
    }
}

public class Trotro extends Vehicle {
    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}

