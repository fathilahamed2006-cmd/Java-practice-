import java.util.Scanner;
class DecimalBinaryCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();
        int temp = num;
        String binary = "";
        if (temp == 0) {
            binary = "0";
        }
        while (temp > 0) {
            int remainder = temp % 2;
            binary = remainder + binary;
            temp = temp / 2;
        }
        int count = 0;
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                count++;
            }
        }
        System.out.println("Binary Number: " + binary);
        System.out.println("Number of 1s: " + count);
        if (count % 2 == 0) {
            System.out.println("Number of 1s is Even");
        } else {
            System.out.println("Number of 1s is Odd");
        }
        sc.close();
    }
}
