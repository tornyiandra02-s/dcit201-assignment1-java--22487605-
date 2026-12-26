//Sandra Tornyi   22487605    Question 3
public class CommissionEmployee {
    private final String name;
    private final String staffId;
    private final double baseSalary;
    private final double salesTotal;
    private final double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
        this.name = name;
        this.staffId = staffId;
        this.baseSalary = baseSalary;
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    public double calculatePay() {
        return baseSalary + (salesTotal * commissionRate);
    }

    public String getRole() {
        return "Commission";
    }
}

