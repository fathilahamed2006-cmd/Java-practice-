
class Student {
    private int id = 101;
    String name = "Fathil";
    public int age = 20;

    private void displayId() {
        System.out.println("ID: " + id);
    }

    void displayName() {
        System.out.println("Name: " + name);
    }

    public void displayAge() {
        System.out.println("Age: " + age);
    }

    public void showId() {
        displayId();
    }
}

public class Public {
    public static void main(String[] args) {

        Student s = new Student();

        System.out.println("Name: " + s.name);
        System.out.println("Age: " + s.age);

        s.displayName();  
        s.displayAge();
        s.showId();
    }
}
