
class Bit {
    static void swap(int a, int b) {

        System.out.println("Before swap: a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swap: a = " + a + ", b = " + b);
    }
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
    static int countSetBits(int n) {

        int count = 0;

        while (n != 0) {
            count++;
            n = n & (n - 1);
        }

        return count;
    }
    static boolean isOdd(int n) {
        return (n & 1) == 1;
    }
    static int multiplyBy8(int n) {
        return n << 3;
    }
    static int divideBy4(int n) {
        return n >> 2;
    }
}

public class Main {

    public static void main(String[] args) {

        BitTricks.swap(10, 20);

        System.out.println("Power of 2: " + BitTricks.isPowerOfTwo(16));

        System.out.println("Set bits: " + BitTricks.countSetBits(15));

        System.out.println("Is odd: " + BitTricks.isOdd(7));

        System.out.println("Multiply by 8: " + BitTricks.multiplyBy8(5));

        System.out.println("Divide by 4: " + BitTricks.divideBy4(20));
        int n = -8;

        System.out.println("Right shift: " + (n >> 2));
        System.out.println("Unsigned shift: " + (n >>> 2));
    }
}
