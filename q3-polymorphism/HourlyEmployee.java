//Sandra Tornyi   22487605    Question 3
class Employee {
    private final String name;
    private final String staffId;
    private final double basePay;

    public Employee(String name, String staffId, double basePay) {
        this.name = name;
        this.staffId = staffId;
        this.basePay = basePay;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double getBasePay() {
        return basePay;
    }

    public double calculatePay() {
        return basePay;
    }

    public String getRole() {
        return "Employee";
    }
}

public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double regularHours = Math.min(160.0, hoursWorked);
        double overtimeHours = Math.max(0.0, hoursWorked - 160.0);
        return (regularHours * hourlyRate) + (overtimeHours * hourlyRate * 1.5);
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}

