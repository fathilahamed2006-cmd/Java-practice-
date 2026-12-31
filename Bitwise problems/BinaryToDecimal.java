import java.util.Scanner;
class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.nextLine();
        int decimal = 0;
        if (!binary.matches("[01]+")) {
            System.out.println("Invalid binary number");
            sc.close();
            return;
        }
        for (int i = 0; i < binary.length(); i++) {
            int digit = binary.charAt(i) - '0';
            decimal = decimal * 2 + digit;
        }
        System.out.println("Decimal Number: " + decimal);
        sc.close();
    }
}
