import java.util.Scanner;

class ArrayExample
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.println("Enter 5 numbers:");

        for(int i = 0; i < 5; i++)
        {
            a[i] = sc.nextInt();
        }
        System.out.println("The 5 numbers are:");

        for(int i = 0; i < 5; i++)
        {
            System.out.println(a[i]);
        }
    }
}