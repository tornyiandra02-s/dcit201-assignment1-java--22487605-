//Sandra Tornyi  22487605  Question 2
class IntercityBus {
    private final String registrationNumber;
    private final int capacity;
    private final double baseFare;
    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
        this.company = company;
    }

    public double calculateFare(double km) {
        return baseFare * km;
    }

    public String getDetails() {
        return "Registration Number: " + registrationNumber
                + " | Capacity: " + capacity
                + " | Company: " + company;
    }
}

public class VipBus extends IntercityBus {
    private final boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return 1.5 * super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}


