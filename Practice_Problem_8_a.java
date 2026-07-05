class Employee {
    String name;
    int id;
    String department;

    void calculatePay() {

    };

    

    Employee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }
}
class FullTimeEmployee extends Employee {
    double fixedSallary;

    FullTimeEmployee(String name, int id, String department, double fixedSallary) {
        super(name, id, department);
        this.name = name;
        this.id = id;
        this.department = department;
        this.fixedSallary = fixedSallary;

    }

    void calculatePay() {
        System.out.println("Salary = " + fixedSallary);
    }
}

class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    PartTimeEmployee(String name, int id, String department, double hourlyRate, int hoursWorked) {
        super(name, id, department);
        this.name = name;
        this.id = id;
        this.department = department;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
        void calculatePay() {
            System.out.println("Salary = " + hourlyRate * hoursWorked);
        }
    
}

class ContractEmployee extends Employee {
    String projectName;
    double contractAmount;

    ContractEmployee(String name, int id, String department, String projectName, double contractAmount) {
        super(name, id, department);
        this.name = name;
        this.id = id;
        this.department = department;
        this.projectName = projectName;
        this.contractAmount = contractAmount;

    }

    void calculatePay() {
        System.out.println("Salary = " + contractAmount);
    }
}

public class Practice_Problem_8_a {
    public static void main(String[] args) {
    FullTimeEmployee e = new FullTimeEmployee("rahi", 3, "NAME", 3000.00);
    e.calculatePay();
}
}
