import java.util.Scanner;

class RankCount
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n, count = 0;

        System.out.println("Enter number of ranks:");
        n = sc.nextInt();
        int a[] = new int[n];

        System.out.println("Enter ranks:");

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }
        int min = a[0];
        for(int i = 1; i < n; i++)
        {
            if(a[i] < min)
            {
                count++;
                min = a[i];
            }
        }
        System.out.println("Number of ranks cut = " + count);
    }
}
