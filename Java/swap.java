//WAP to accept two numbers from the keyboard and swap them without using a third variable.
import java.util.*;
class a3
{
    public static void main(String args[])
    {
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter A:");
        int a = Sc.nextInt();
        System.out.println("Enter B:");
        int b = Sc.nextInt();
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println(" swapped values are " +a+ " and " +b);
    }
}