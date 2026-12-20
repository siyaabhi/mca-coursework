WAP to read two matrices and display their sum.

import java.util.*;
class b11 {
    public static void main(String args[]) {
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter rows and columns:");
        int r = Sc.nextInt();
        int c = Sc.nextInt();

        int a[][] = new int[r][c];
        int b[][] = new int[r][c];
        int sum[][] = new int[r][c];

        System.out.println("Enter first matrix:");

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                a[i][j] = Sc.nextInt();
            }
        }

        System.out.println("Enter second matrix:");

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                b[i][j] = Sc.nextInt();
            }
        }

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("Sum of two matrices:");

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
    }
}