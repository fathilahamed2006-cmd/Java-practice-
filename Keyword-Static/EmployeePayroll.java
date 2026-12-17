class Employee {
    int employeeId;
    String name;
    double salary;

    static int nextId = 1001;
    static int count = 0;

    Employee(String n, double s) {
        employeeId = nextId++;
        name = n;
        salary = s;
        count++;
    }
    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }
    static void totalEmployees() {
        System.out.println("Total Employees: " + count);
    }
}
public class EmployeePayroll {
    public static void main(String[] args) {

        Employee e1 = new Employee("Gokul, 25000);
        Employee e2 = new Employee("Bala", 30000);
        Employee e3 = new Employee("Mani", 35000);
        Employee e4 = new Employee("Dhinesh", 40000);
        Employee e5 = new Employee("Akash", 45000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.totalEmployees();
    }
}
