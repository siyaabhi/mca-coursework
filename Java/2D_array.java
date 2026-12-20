WAP to read a 2D array and display the sum of its diagonal elements

import java.util.*;
class b10
{
    public static void main(String args[])
    {
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter the order of matrix:");
        int n = Sc.nextInt();

        int a[][] = new int[n][n];

        System.out.println("Enter matrix elements:");

        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                a[i][j] = Sc.nextInt();
            }
        }

        int sum = 0;
        for(int i = 0; i < n; i++)
        {
            sum = sum + a[i][i];
        }
        System.out.println("Sum of diagonal elements: " + sum);
    }
}