import java.util.Scanner;
class ConsecutiveBinaryOnes {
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
        int maxCount = 0;
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                count++;
                if (count > maxCount) {
                    maxCount = count;
                }
            } else {
                count = 0;
            }
        }
        System.out.println("Binary Number: " + binary);
        System.out.println("Maximum Consecutive 1s: " + maxCount);
        sc.close();
    }
}
