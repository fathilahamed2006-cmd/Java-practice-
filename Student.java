
class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    Student(int rollNo, String name) {
        this(rollNo, name, "General");
    }

    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0);
    }
    Student(int rollNo, String name,
            String course, double fees) {

        this(rollNo, name, course, fees,
             name.toLowerCase().replace(" ", "")
             + rollNo + "@college.com");
    }

    Student(int rollNo, String name, String course,
            double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    Student(Student s) {

        this(s.rollNo, s.name, s.course,
             s.fees, s.email);
    }
    void display() {

        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);

        System.out.println();
    }
}

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");

        Student s2 = new Student(102, "Kumar", "IT");

        Student s3 = new Student(103, "Rahul", "CSE", 60000);

        Student s4 = new Student(104, "Ajay", "ECE", 55000, "ajay@gmail.com");

        Student s5 = new Student(s4);

        System.out.println("Student 1:");
        s1.display();

        System.out.println("Student 2:");
        s2.display();

        System.out.println("Student 3:");
        s3.display();

        System.out.println("Student 4:");
        s4.display();

        System.out.println("Copied Student:");
        s5.display();
        s4.name = "Changed Name";

        System.out.println("After changing original:");

        System.out.println("Original:");
        s4.display();

        System.out.println("Copy:");
        s5.display();
    }
}
