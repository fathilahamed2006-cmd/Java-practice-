import java.util.Scanner;
public class powerseriesbyone {
    int x, n;
    powerseriesbyone(int a, int b) {
        x = a;
        n = b;
    }
    void display() {
        for (int i = 1; i <= n; i++) {
            System.out.print("1/" + x + "^" + i);
            if (i < n) {
                System.out.print(" + ");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x: ");
        int x = sc.nextInt();
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        powerseriesbyone obj = new powerseriesbyone(x, n);
        obj.display();
    }
}