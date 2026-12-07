//WAP to read a temperature in Celsius and display it in Fahrenheit
import java.util.*;
class a4
{
    public static void main(String args[])
    {
        Scanner Sc = new Scanner(System.in);
        System.out.println(" Enter the celsius :");
        float c = Sc.nextFloat();
        float f = (c * 9 / 5) + 32;
        System.out.println("celsius in faharenheit is : " +f);

    }
}