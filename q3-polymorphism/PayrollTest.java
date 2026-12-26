//Sandra Tornyi    22487605    Question 3
import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kofi Mensah", "ST-001", 4500.0),
            new HourlyEmployee("Akua Owusu", "ST-002", 35.0, 175.0),
            new Employee("Yaw Darko", "ST-003", 2000.0 + 25000.0 * 0.08),
            new Employee("Esi Appiah", "ST-004", 0.0)
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  -> " + Payroll.describe(e));
        }

        System.out.printf(Locale.US, "Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[1];
        System.out.printf(Locale.US, "Bonus (10%%) for %s: GHS %.2f%n",
            sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf(Locale.US, "Bonus (15%%) for %s: GHS %.2f%n",
            sample.getName(), Payroll.calculateBonus(sample, 15.0));
    }

    public static class Payroll {
        public static double calculateBonus(Employee employee) {
            return calculateBonus(employee, 10.0);
        }

        public static double calculateBonus(Employee employee, double percentage) {
            return getSalary(employee) * percentage / 100.0;
        }

        public static double totalPayroll(Employee[] staff) {
            double total = 0.0;
            for (Employee employee : staff) {
                total += getSalary(employee);
            }
            return total;
        }

        public static String describe(Employee employee) {
            return String.format(Locale.US, "GHS %.2f", getSalary(employee));
        }

        private static double getSalary(Employee employee) {
            String[] methodNames = { "calculateSalary", "calculatePay", "getSalary", "getBaseSalary" };
            for (String methodName : methodNames) {
                try {
                    java.lang.reflect.Method method = employee.getClass().getMethod(methodName);
                    Object value = method.invoke(employee);
                    if (value instanceof Number) {
                        return ((Number) value).doubleValue();
                    }
                } catch (ReflectiveOperationException ignored) {
                    // Try the next supported salary method.
                }
            }
            return 0.0;
        }
    }
}

