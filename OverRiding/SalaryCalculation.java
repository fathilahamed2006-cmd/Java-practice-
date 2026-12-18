class Employee {
    int id;
    String name;
    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    protected void calculateSalary() {
        System.out.println("Employee Salary");
    }
}
class PermanentEmployee extends Employee {
    double basicSalary;
    PermanentEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }
    @Override
    protected void calculateSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;
        double salary = basicSalary + hra + da;
        System.out.println("Permanent Employee: " + name);
        System.out.println("Salary: " + salary);
    }
}
class ContractEmployee extends Employee {
    int workingDays;
    double dailyWage;
    ContractEmployee(int id, String name, int workingDays,double dailyWage) {
        super(id, name);
        this.workingDays = workingDays;
        this.dailyWage = dailyWage;
    }
    @Override
    protected void calculateSalary() {
        double salary = workingDays * dailyWage;

        System.out.println("Contract Employee: " + name);
        System.out.println("Salary: " + salary);
    }
}
class Intern extends Employee {
    Intern(int id, String name) {
        super(id, name);
    }
    @Override
    protected void calculateSalary() {
        System.out.println("Intern: " + name);
        System.out.println("Salary: 12000");
    }
}
public class SalaryCalculation {
    public static void main(String[] args) {
        Employee e;

        e = new PermanentEmployee(101, "Arun", 30000);
        e.calculateSalary();

        e = new ContractEmployee(102, "Kumar", 20, 500);
        e.calculateSalary();

        e = new Intern(103, "Ravi");
        e.calculateSalary();
    }
}
