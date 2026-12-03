public class Main {

    public static void main(String[] args) {
        byte a = 10;
        byte b = 20;

        var result1 = a + b;

        System.out.println("Byte + Byte = " + result1);
        System.out.println("Type: " + ((Object) result1).getClass().getSimpleName());
        char ch = 'A';
        int num = 10;

        var result2 = ch + num;

        System.out.println("\nChar + Int = " + result2);
        System.out.println("Type: " + ((Object) result2).getClass().getSimpleName());

        int x = 10;
        x *= 2.5;

        System.out.println("\nCompound assignment: " + x);

        int p = 10;
        int q = 3;

        System.out.println("\nInteger division: " + (p / q));
        double result3 = (double) p / q;

        System.out.println("Floating division: " + result3);
        int large = 123456789;

        float f = large;

        System.out.println("\nOriginal int: " + large);
        System.out.println("Converted float: " + f);
    }
}
