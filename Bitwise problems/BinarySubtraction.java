import java.util.Scanner;
class BinarySubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();
        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();
        int n = Math.max(a.length(), b.length());
        a = String.format("%" + n + "s", a).replace(' ', '0');
        b = String.format("%" + n + "s", b).replace(' ', '0');
        String ones = "";
        for (int i = 0; i < n; i++) {
            if (b.charAt(i) == '0') {
                ones += "1";
            } else {
                ones += "0";
            }
        }
        String twos = "";
        int carry = 1;
        for (int i = n - 1; i >= 0; i--) {
            int sum = (ones.charAt(i) - '0') + carry;
            twos = (sum % 2) + twos;
            carry = sum / 2;
        }
        String result = "";
        carry = 0;
        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0') + (twos.charAt(i) - '0') + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
        }
        System.out.println("2's Complement: " + twos);
        if (carry == 1) {
            System.out.println("Difference: " + result);
        } else {
            System.out.println("Difference is negative.");
            System.out.println("Magnitude: " + result);
        }
        sc.close();
    }
}
