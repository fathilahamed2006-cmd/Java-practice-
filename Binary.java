import java.util.Scanner;
public class Binary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        String num1 = sc.nextLine();
        System.out.print("Enter second binary number: ");
        String num2 = sc.nextLine();
        int a = Integer.parseInt(num1, 2);
        int b = Integer.parseInt(num2, 2);
        int total = a + b;
        System.out.println("Total in Octal = " + Integer.toOctalString(total));
        sc.close();
    }
}