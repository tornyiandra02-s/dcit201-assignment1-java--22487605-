//Sandra Tornyi  22487605  Question 2
public class IntercityBus extends Vehicle {
    private final String company;
    private final double baseFare;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
        this.baseFare = baseFare;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public double calculateFare(double distance) {
        return baseFare * distance;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}

