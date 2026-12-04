import java.util.Scanner;
class SpiralMatrix
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int m, n;

        System.out.println("Enter rows and columns:");
        m = sc.nextInt();
        n = sc.nextInt();

        int a[][] = new int[m][n];

        System.out.println("Enter matrix elements:");
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        int top = 0, bottom = m - 1;
        int left = 0, right = n - 1;

        System.out.println("Spiral order:");
        while(top <= bottom && left <= right)
        {
            for(int i = left; i <= right; i++)
            {
                System.out.print(a[top][i] + " ");
            }
            top++;
            for(int i = top; i <= bottom; i++)
            {
                System.out.print(a[i][right] + " ");
            }
            right--;
            if(top <= bottom)
            {
                for(int i = right; i >= left; i--)
                {
                    System.out.print(a[bottom][i] + " ");
                }
                bottom--;
            }
            if(left <= right)
            {
                for(int i = bottom; i >= top; i--)
                {
                    System.out.print(a[i][left] + " ");
                }
                left++;
            }
        }
    }
}
