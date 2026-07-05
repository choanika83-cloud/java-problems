package java_good_design;

abstract class Employee {
    private final String name;
    private final int rating; // 1..5

    protected Employee(String name, int rating) {
        if (rating < 1 || rating > 5)
            throw new IllegalArgumentException("Rating must be 1-5");
        this.name = name;
        this.rating = rating;
    }

    public String getName() { return name; }
    public int getRating() { return rating; }
    public abstract String getType();

    public abstract double calculateMonthlySalary();
    public abstract double calculateTax();
    protected abstract double calculateBaseBonus();

    // Rating applied once, here, for every type
    public double calculateBonus() {
        return calculateBaseBonus() * (rating / 3.0);
    }

    public double calculateNetPay() {
        return calculateMonthlySalary() - calculateTax() + calculateBonus();
    }
}


class FullTimeEmployee extends Employee {
    private static final int    MONTHS_PER_YEAR    = 12;
    private static final double HIGH_TAX_THRESHOLD = 4000.0;
    private static final double HIGH_TAX_RATE      = 0.20;
    private static final double LOW_TAX_RATE       = 0.10;
    private static final double BONUS_RATE         = 0.10;

    private final double annualSalary;

    public FullTimeEmployee(String name, double annualSalary, int rating) {
        super(name, rating);
        this.annualSalary = annualSalary;
    }

    @Override public String getType() { return "FULLTIME"; }

    @Override public double calculateMonthlySalary() {
        return annualSalary / MONTHS_PER_YEAR;
    }

    @Override public double calculateTax() {
        double salary = calculateMonthlySalary();
        return salary > HIGH_TAX_THRESHOLD ? salary * HIGH_TAX_RATE
                                           : salary * LOW_TAX_RATE;
    }

    @Override protected double calculateBaseBonus() {
        return calculateMonthlySalary() * BONUS_RATE;
    }
}


class PartTimeEmployee extends Employee {
    private static final double TAX_RATE   = 0.05;
    private static final double BONUS_RATE = 0.05;

    private final double hourlyRate;
    private final int hoursWorked;

    public PartTimeEmployee(String name, double hourlyRate, int hoursWorked, int rating) {
        super(name, rating);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override public String getType() { return "PARTTIME"; }

    @Override public double calculateMonthlySalary() {
        return hourlyRate * hoursWorked;
    }
    @Override public double calculateTax() {
        return calculateMonthlySalary() * TAX_RATE;
    }
    @Override protected double calculateBaseBonus() {
        return calculateMonthlySalary() * BONUS_RATE;
    }
}

class ContractorEmployee extends Employee {
    private static final double TAX_RATE = 0.08;

    private final double dailyRate;
    private final int daysWorked;

    public ContractorEmployee(String name, double dailyRate, int daysWorked, int rating) {
        super(name, rating);
        this.dailyRate = dailyRate;
        this.daysWorked = daysWorked;
    }

    @Override public String getType() { return "CONTRACTOR"; }

    @Override public double calculateMonthlySalary() {
        return dailyRate * daysWorked;
    }
    @Override public double calculateTax() {
        return calculateMonthlySalary() * TAX_RATE;
    }
    @Override protected double calculateBaseBonus() {
        return 0.0; 
    }
}

class PayrollProcessor {
    private final Employee[] employees;

    public PayrollProcessor(Employee[] employees) {
        this.employees = employees.clone(); // defensive copy
    }

    public void printReport() {
        System.out.println("========================================");
        System.out.println("          MONTHLY PAYROLL REPORT        ");
        System.out.println("========================================");

        double totalCost = 0;
        for (int i = 0; i < employees.length; i++) {
            Employee e = employees[i];
            System.out.println("Name   : " + e.getName());
            System.out.println("Type   : " + e.getType());
            System.out.printf( "Salary : %.2f%n", e.calculateMonthlySalary());
            System.out.printf( "Tax    : %.2f%n", e.calculateTax());
            System.out.printf( "Bonus  : %.2f%n", e.calculateBonus());
            System.out.printf( "Net Pay: %.2f%n", e.calculateNetPay());
            System.out.println("----------------------------------------");
            totalCost += e.calculateNetPay();
        }
        System.out.printf("Total Monthly Payroll Cost: %.2f%n", totalCost);
        System.out.println("========================================");
    }
}


public class GoodDesign {
    public static void main(String[] args) {
        Employee[] staff = new Employee[5];

        staff[0] = new FullTimeEmployee("Alice Johnson", 72000, 3);
        staff[1] = new FullTimeEmployee("Carol White",   54000, 3);
        staff[2] = new PartTimeEmployee("Bob Smith",     25.0, 80, 3);
        staff[3] = new PartTimeEmployee("David Lee",     18.0, 60, 3);
        staff[4] = new ContractorEmployee("Eve Torres",  350.0, 20, 3);

        new PayrollProcessor(staff).printReport();
    }
}