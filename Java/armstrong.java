/* WAP with two methods to check whether an integer is an Armstrong number. (Method 1 should return the sum of the cubes of its digits. Method 2 should return 1 if it is an Armstrong number, otherwise 0.) */

class c1 {
static int sumofcubes(int n) {
int sum =0;
while(n>0) {
int d = n% 10;
sum = sum +(d*d*d);
n = n/10;
}
return sum;
}
static int check(int n) {
if(sumofcubes(n)==n)
return 1;
else
return 0;
}
public static void main(String args[]) {
int num = 153;
if(check(num)==1)
{ System.out.println(" armstrong"); }
else
{ System.out.println(" not armstrong"); }
}
}