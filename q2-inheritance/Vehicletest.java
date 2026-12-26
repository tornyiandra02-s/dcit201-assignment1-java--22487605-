//Sandra Tornyi  22487605   Question 2
import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
            new Trotro("GE-9001-25", 32, 40.0, "VIP Jeoun")
        };

        double distanceKm = 20.0;
        IntercityBus intercityBus = new IntercityBus("GT-8820-25", 45, 30.0, "STC");
        System.out.printf(Locale.US, "%s | %.0fkm Fare: GHS %.2f%n",
            intercityBus.getDetails(), distanceKm, intercityBus.calculateFare(distanceKm));
        for (Vehicle v : fleet) {
            System.out.printf(Locale.US, "%s | %.0fkm Fare: GHS %.2f%n",
                v.getDetails(), distanceKm, v.calculateFare(distanceKm));
        }
    }
}

