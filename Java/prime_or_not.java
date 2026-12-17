// 3.WAP to check whether a number is prime (method with argument and no return type).

class c3 {
static void prime(int a)
{
if(a <=1) {
System.out.println("not prime");
return;
}
for(int i=2;i *i<=a;i++) {
if (a%i==0)
{
System.out.println("not prime");
return;
}
}
System.out.println(a+ " is prime");
}
public static void main(String args[]) {
prime(7);
}
}