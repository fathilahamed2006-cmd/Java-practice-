class Student {
    int id;
    static String college = "ABC College";
    Student(int id) {
        this.id = id;
    }
    void display() {
        System.out.println(id + " " + college);
    }
    public static void main(String[] args) {
        Student s1 = new Student(101);
        Student s2 = new Student(102);

        s1.display();
        s2.display();
    }
}