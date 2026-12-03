import java.util.Scanner;
class LeftShift
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        int n = 5, r, temp;

        System.out.println("Enter 5 numbers:");
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter the number of shifts:");
        r = sc.nextInt();

        r = r % n;
        for(int j = 1; j <= r; j++)
        {
            temp = a[0];

            for(int i = 0; i < n - 1; i++)
            {
                a[i] = a[i + 1];
            }

            a[n - 1] = temp;
        }
        System.out.println("Array after left shift:");

        for(int i = 0; i < n; i++)
        {
            System.out.print(a[i] + " ");
        }
    }
}