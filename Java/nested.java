/* 1.WAP with nested methods to find the minimum of three numbers. (Method 1 takes two arguments and returns the minimum. Method 2 takes the third number and the result from Method 1 to find the overall minimum.) */

import java.util.*;
class d1
{
    int min(int a, int b)
    {
        if(a < b)
            return a;
        else
            return b;
    }

    int min3(int c, int d)
    {
        return min(c, d);
    }
    public static void main(String args[])
    {
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter three numbers:");
        int a = Sc.nextInt();
        int b = Sc.nextInt();
        int c = Sc.nextInt();

        a1 ob = new a1();

        int m = ob.min(a, b);
        int result = ob.min3(c, m);

        System.out.println("Minimum number is: " + result);
    }
}