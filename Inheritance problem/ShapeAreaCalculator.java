abstract class Shape {
    String name;
    Shape(String name) {
        this.name = name;
    }
    abstract double area();
}
class Circle extends Shape {
    double radius;
    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }
    double area() {
        return Math.PI * radius * radius;
    }
}
class Rectangle extends Shape {
    double length, width;
    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }
    double area() {
        return length * width;
    }
}
class Triangle extends Shape {
    double base, height;
    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }
    double area() {
        return 0.5 * base * height;
    }
}
public class ShapeAreaCalculator {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(5, 8)
        };
        double largestArea = 0;
        String largestShape = "";

        System.out.println("Shape Areas:");
        for (Shape s : shapes) {
            double result = s.area();

            System.out.printf("%s Area: %.2f%n",s.name, result);

            if (result > largestArea) {
                largestArea = result;
                largestShape = s.name;
            }
        }
        System.out.println("\nLargest Shape: " + largestShape);
        System.out.printf("Largest Area: %.2f%n", largestArea);
    }
}
