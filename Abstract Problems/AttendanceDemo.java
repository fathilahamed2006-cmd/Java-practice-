abstract class AttendanceRecord {
    int employeeId;
    final String policyCode;
    int absentDays;
    AttendanceRecord(int employeeId, String policyCode, int absentDays) {
        this.employeeId = employeeId;
        this.policyCode = policyCode;
        this.absentDays = absentDays;
    }
    void recordAttendance() {
        System.out.println("Attendance Recorded");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Absent Days: " + absentDays);
    }
    abstract double calculateDeduction();
    void generateReport() {
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Salary Deduction: " + calculateDeduction());
    }
}
class PermanentEmployee extends AttendanceRecord {
    double monthlySalary;
    PermanentEmployee(int id, String code, int absentDays, double salary) {
        super(id, code, absentDays);
        this.monthlySalary = salary;
    }
    @Override
    double calculateDeduction() {
        return (monthlySalary / 30) * absentDays;
    }
}
class ContractEmployee extends AttendanceRecord {
    double dailyWage;
    ContractEmployee(int id, String code, int absentDays, double dailyWage) {
        super(id, code, absentDays);
        this.dailyWage = dailyWage;
    }
    @Override
    double calculateDeduction() {
        return dailyWage * absentDays;
    }
}
public class AttendanceDemo {
    public static void main(String[] args) {
        PermanentEmployee p = new PermanentEmployee(
            101, "POL101", 2, 30000
        );
        System.out.println("PERMANENT EMPLOYEE");
        p.recordAttendance();
        p.generateReport();
        System.out.println();
        ContractEmployee c = new ContractEmployee(
            102, "POL102", 3, 800
        );
        System.out.println("CONTRACT EMPLOYEE");
        c.recordAttendance();
        c.generateReport();
    }
}
