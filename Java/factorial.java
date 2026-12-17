//4. WAP to calculate the factorial of a number (method with argument and return type).

class c4
{
static int fact(int n)
{
int f;
if( n==0 || n==1)
f=1;
else
f = n*fact(n-1);
return (f);
}
public static void main(String args[]) {
System.out.println(fact(5));
}
}