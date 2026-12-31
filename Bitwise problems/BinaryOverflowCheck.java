import java.util.Scanner;
class BinaryOverflowCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter bit size: ");
        int n = sc.nextInt();
        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();
        if (n <= 0 || a.length() > n || b.length() > n) {
            System.out.println("Invalid bit size or binary number");
            sc.close();
            return;
        }
        if (!a.matches("[01]+") || !b.matches("[01]+")) {
            System.out.println("Invalid binary number");
            sc.close();
            return;
        }
        a = String.format("%" + n + "s", a).replace(' ', '0');
        b = String.format("%" + n + "s", b).replace(' ', '0');
        int carry = 0;
        String result = "";
        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0') + (b.charAt(i) - '0') + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
        }
        System.out.println("Binary Sum: " + result);
        if (carry == 1) {
            System.out.println("Overflow Occurred");
        } else {
            System.out.println("No Overflow");
        }
        sc.close();
    }
}
