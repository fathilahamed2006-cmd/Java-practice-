import java.util.Scanner;
class LeftRotation
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n, d, temp;

        System.out.println("Enter array size:");
        n = sc.nextInt();
        int a[] = new int[n];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }
        System.out.println("Enter number of rotations:");
        d = sc.nextInt();
        d = d % n;
        for(int j = 1; j <= d; j++)
        {
            temp = a[0];

            for(int i = 0; i < n - 1; i++)
            {
                a[i] = a[i + 1];
            }

            a[n - 1] = temp;
        }
        System.out.println("Array after left rotation:");
        for(int i = 0; i < n; i++)
        {
            System.out.print(a[i] + " ");
        }
    }
}
