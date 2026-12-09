//.Create a class "Time" having hours and minutes parts. Provide methods to read, display, add, and subtract two times.

import java.util.*;
class Time {
int h;
int m;

void getdata() {
Scanner sc = new Scanner(System.in);
System.out.println("enter hours:");
h = sc.nextInt();
System.out.println("enter minutes:");
m = sc.nextInt();
}

void putdata() {
System.out.println("time is :");
System.out.println(h + "h" + m +"m");
}

Time add(Time t) {
Time result = new Time();
result.m = m + t.m;
result.h = h+t.h + (result.m/60) ;
result.m = result.m % 60;
return result;
}

Time sub(Time t) {
Time result = new Time();
int m1 = m;
int h1 = h;
if(m1 < t.m) {
m1 = m1 + 60;
h1 = h1 - 1;
}
result.m = m1 - t.m;
result.h = h1 - t.h ;
return result;
}
}
class d5 {
public static void main(String args[]) 
{
System.out.println("enter time 1:");
Time t1 = new Time();
t1.getdata();

System.out.println("enter time 2:");
Time t2 = new Time();
t2.getdata();

Time t3 = t1.add(t2);
System.out.print("added time is: ");
t3.putdata();

Time t4 = t1.sub(t2);
System.out.print("subtracted time is: ");
t4.putdata();
}
}



