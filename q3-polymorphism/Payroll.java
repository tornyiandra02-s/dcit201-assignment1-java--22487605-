//Sandra Tornyi    22487605    Question 3
import java.util.Locale;

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format(Locale.US, "%s worked %.1f hours.", h.getName(), h.getHoursWorked());
        }
        try {
            java.lang.reflect.Method getSalesTotal = e.getClass().getMethod("getSalesTotal");
            Object salesTotal = getSalesTotal.invoke(e);
            if (salesTotal instanceof Number) {
                return String.format(Locale.US, "%s sold GHS %.2f.", e.getName(), ((Number) salesTotal).doubleValue());
            }
        } catch (ReflectiveOperationException | SecurityException ignored) {
            // Fall through to the fixed-amount description.
        }
        return String.format(Locale.US, "%s is on a fixed amount.", e.getName());
    }
}
