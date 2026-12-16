class Employee {
    int id;
    String name;
    double basicSalary;

    Employee() {
        id = 0;
        name = "Not Assigned";
        basicSalary = 0;
    }
    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }
}
class Manager extends Employee {
    double bonusPercentage;
    int teamSize;
    Manager() {
        super();
        bonusPercentage = 0;
        teamSize = 0;
    }
    Manager(int id, String name, double basicSalary,
            double bonusPercentage, int teamSize) {

        super(id, name, basicSalary);
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }
    double calculateSalary() {
        double bonus = basicSalary * bonusPercentage / 100;
        return basicSalary + bonus;
    }
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus Percentage: " + bonusPercentage);
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + calculateSalary());
    }
}
public class EmployeePayroll {
    public static void main(String[] args) {
        Manager m1 = new Manager(101, "Gokul Vanan", 100000, 20, 10);

        System.out.println("Manager with Full Details");
        m1.display();

        System.out.println();
        Manager m2 = new Manager();
        System.out.println("Manager without Details");
        m2.display();
    }
}
