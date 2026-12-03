class Printer {

    static void print(int n) {
        System.out.println("int: " + n);
    }

    static void print(long n) {
        System.out.println("long: " + n);
    }

    static void print(double n) {
        System.out.println("double: " + n);
    }

    static void print(char ch) {
        System.out.println("char: " + ch);
    }

    static void print(String s) {
        System.out.println("String: " + s);
    }

    static void print(int[] arr) {
        System.out.print("int array: ");

        for (int n : arr) {
            System.out.print(n + " ");
        }

        System.out.println();
    }

    static void print(Object obj) {
        System.out.println("Object: " + obj);
    }

    static void print(String... values) {
        System.out.print("String varargs: ");

        for (String s : values) {
            System.out.print(s + " ");
        }

        System.out.println();
    }
}

public class Main {

    public static void main(String[] args) {
        Printer.print(10);
        Printer.print(100L);
        Printer.print(10.5);
        Printer.print('A');
        Printer.print("Hello");
        Printer.print(new int[]{10, 20, 30});
        short s = 10;
        byte b = 20;
        float f = 5.5f;

        Printer.print(s);
        Printer.print(b);
        Printer.print(f);
        Integer i = 100;
        Character c = 'B';
        Printer.print(i);
        Printer.print(c);
        Printer.print((String) null);
        Printer.print("a", "b");
        Printer.print(new String[]{"a", "b"});
    }
}
