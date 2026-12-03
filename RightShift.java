import java.util.Scanner;
class RightShift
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
            temp = a[n - 1];

            for(int i = n - 1; i > 0; i--)
            {
                a[i] = a[i - 1];
            }

            a[0] = temp;
        }
        System.out.println("Array after right shift:");

        for(int i = 0; i < n; i++)
        {
            System.out.print(a[i] + " ");
        }
    }
}