//WAP to reverse a number and check whether it is a palindrome using recursion.

class d4 {
static int reverse(int n,int rev) {
if(n==0) {
return rev;
}
return reverse(n/10,(rev*10)+(n%10));
}
public static void main(String args[]) {
int n=121;
int reversed = reverse(n,0);
System.out.println("reversed number:" + reversed);
if (reversed==n)
{ System.out.println("palindrome"); }
else
{ System.out.println("not palindrome"); }
}
}