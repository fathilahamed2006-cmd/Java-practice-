import java.util.Scanner;
class TwosComplementVerify {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.nextLine();
        if (!binary.matches("[01]+")) {
            System.out.println("Invalid binary number");
            sc.close();
            return;
        }
        int n = binary.length();
        String ones = "";
        for (int i = 0; i < n; i++) {
            if (binary.charAt(i) == '0') {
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
            int sum = (binary.charAt(i) - '0') + (twos.charAt(i) - '0') + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
        }
        System.out.println("Original Number: " + binary);
        System.out.println("1's Complement: " + ones);
        System.out.println("2's Complement: " + twos);
        System.out.println("Verification Result: " + result);
        if (result.matches("0+")) {
            System.out.println("Verification Successful");
        } else {
            System.out.println("Verification Failed");
        }
        sc.close();
    }
}
