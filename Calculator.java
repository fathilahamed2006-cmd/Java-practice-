class Calculator {
    static int add(int a, int b) {
        System.out.println("Two int overload");
        return a + b;
    }
    static double add(double a, double b) {
        System.out.println("Two double overload");
        return a + b;
    }
    static double add(int a, double b) {
        System.out.println("Int and double overload");
        return a + b;
    }
    static int add(int a, int b, int c) {
        System.out.println("Three int overload");
        return a + b + c;
    }
    static int add(int... numbers) {

        System.out.println("Varargs overload");

        int sum = 0;

        for (int n : numbers) {
            sum += n;
        }

        return sum;
    }
    static double area(double radius) {
        return 3.14 * radius * radius;
    }
    static double area(double length, double width) {
        return length * width;
    }
    static double area(double base, double height, boolean triangle) {

        return 0.5 * base * height;
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println(Calculator.add(10, 20));

        System.out.println(Calculator.add(10.5, 20.5));

        System.out.println(Calculator.add(10, 20.5));

        System.out.println(Calculator.add(1, 2, 3));

        System.out.println(Calculator.add());

        System.out.println(Calculator.add(5, 10L));

        System.out.println(Calculator.add('a', 1));

        System.out.println("Circle: " + Calculator.area(5));

        System.out.println("Rectangle: " + Calculator.area(5, 10));

        System.out.println("Triangle: " + Calculator.area(5, 10, true));
    }
}
