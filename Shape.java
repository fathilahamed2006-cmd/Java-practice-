class Shape {
    void draw() {
        System.out.println("Drawing Shape");
    }
}

class Circle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing Circle");
    }
}

class Square extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing Square");
    }
}

class Renderer {
    void draw(Shape s) {
        System.out.println("Renderer: Shape");
    }

    void draw(Circle c) {
        System.out.println("Renderer: Circle");
    }

    void draw(Square s) {
        System.out.println("Renderer: Square");
    }
    void render(Shape s) {
        s.draw();
    }
}

public class Main {

    public static void main(String[] args) {

        Renderer r = new Renderer();

        Shape s1 = new Circle();
        Shape s2 = new Square();

        System.out.println("Overloading:");

        r.draw(s1);
        r.draw(s2);

        System.out.println("\nOverriding:");

        r.render(s1);
        r.render(s2);
    }
}
