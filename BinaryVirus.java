import java.util.Scanner;
public class BinaryVirus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int n = sc.nextInt();

        for (int i = 0; i < N; i++) {
            arr[i] = arr[i] >> n;
        }
        for (int i = 0; i < N; i++) {
            System.out.print(arr[i]);

            if (i < N - 1) {
                System.out.print(" ");
            }
        }
        sc.close();
    }
}
