import java.util.Scanner;
public class Hexadecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first hexadecimal value: ");
        String num1 = sc.nextLine();
        System.out.print("Enter second hexadecimal value: ");
        String num2 = sc.nextLine();
        int a = Integer.parseInt(num1, 16);
        int b = Integer.parseInt(num2, 16);
        int total = a - b;
        System.out.println("Subtraction in Decimal = " + total);
        sc.close();
    }
}
