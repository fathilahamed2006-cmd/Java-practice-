class Student {
    int studentId;
    String name;

    static int count = 0;

    Student(int id, String n) {
        studentId = id;
        name = n;
        count++;
    }
    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println();
    }
    static void totalStudents() {
        System.out.println("Total Students: " + count);
    }
}
public class StudentRegistrationSystem {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Bala");
        Student s3 = new Student(103, "David");
        Student s4 = new Student(104, "Kumar");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        
        Student.totalStudents();
    }
}
