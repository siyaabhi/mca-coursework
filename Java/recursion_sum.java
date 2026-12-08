//WAP to find the sum of the first n natural numbers using recursion.

class d2
{
static int sum(int n)
{ if(n<=1) {
return (n);
}
return n+sum(n-1);
}
public static void main(String args[]) {
System.out.println(sum(5));
}
}