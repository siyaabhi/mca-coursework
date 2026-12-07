//WAP to display three numbers received as command line arguments and print their sum.
import java.util.*;
class a6
{
    public static void main(String args[])
    {
        System.out.println("args 1 " + args[0]);
        System.out.println("args 2 " + args[1]);
        System.out.println("args 3 " + args[2]);
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);
        int sum = a+b+c;
        System.out.println("the sum is :" +sum);
    }
}