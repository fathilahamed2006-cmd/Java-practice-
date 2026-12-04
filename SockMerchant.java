import java.util.Scanner;
class SockMerchant
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n, count = 0;

        System.out.println("Enter number of socks:");
        n = sc.nextInt();
        int a[] = new int[n];

        System.out.println("Enter sock colours:");
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++)
        {
            if(a[i] != -1)
            {
                for(int j = i + 1; j < n; j++)
                {
                    if(a[i] == a[j])
                    {
                        count++;
                        a[j] = -1;
                        break;
                    }
                }
                a[i] = -1;
            }
        }
        System.out.println("Total pairs = " + count);
    }
}
