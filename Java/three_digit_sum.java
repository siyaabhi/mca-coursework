//WAP to read a three-digit number and display the sum of its digits.
import java.util.*;
class a5
{
    public static void main(String args[])
    {
        Scanner Sc = new Scanner (System.in);
        System.out.println("Enter a three-digit number :");
        int n = Sc.nextInt();
        int digit1 = n % 10;
        int digit2 = n % 10;
        int digit3 = n % 10;
        int sum = digit1 + digit2 + digit3;
        System.out.println("The sum is :"+sum);
    }
}