//WAP to print the Fibonacci series up to n terms using recursion.

class d3
{
static int fib(int n) {
if(n<=1) {
return n;
}
return fib(n - 1) + fib(n - 2) ;
}
public static void main(String args[]) {
int n=5;
System.out.println("Fibonacci series up to " + n + " terms:");
for (int i = 0; i < n; i++) {
System.out.print(fib(i) + " ");
}
System.out.println();
}
}