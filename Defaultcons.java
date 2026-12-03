
public class DefaultConstructor {

    byte a;
    short b;
    int c;
    long d;
    float e;
    double f;
    char g;
    boolean h;

    DefaultConstructor() {
        System.out.println("Default Constructor Called");
    }

    public static void main(String[] args) {

        DefaultConstructor obj = new DefaultConstructor();

        System.out.println("Byte: " + obj.a);
        System.out.println("Short: " + obj.b);
        System.out.println("Int: " + obj.c);
        System.out.println("Long: " + obj.d);
        System.out.println("Float: " + obj.e);
        System.out.println("Double: " + obj.f);
        System.out.println("Char: " + obj.g);
        System.out.println("Boolean: " + obj.h);
    }
}
