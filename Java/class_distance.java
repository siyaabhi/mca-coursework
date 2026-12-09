//Create a class "Distance" having a metre and a centimetre part. Provide methods to read, display, and add two distances. Use a parameterised constructor to initialise the objects.

import java.util.*;
class Distance {
int m;
int cm;

Distance() {
m=0;
cm=0;
}

Distance(int m,int cm){
this.m=m;
this.cm=cm;
}

void getdata() {
Scanner sc = new Scanner(System.in);
System.out.println("enter metres:");
m = sc.nextInt();
System.out.println("enter centimetres:");
cm = sc.nextInt();
}

void putdata() {
System.out.println("distances are :");
System.out.println(m + "m" + cm +"cm");
}

Distance add(Distance d) {
Distance result = new Distance();
result.cm = cm + d.cm;
result.m = m+d.m + (result.cm/100);
result.cm = result.cm % 100;
return result;
}
}

class d6 {
public static void main(String args[]) 
{
Scanner sc = new Scanner(System.in);
System.out.println("enter distance 1:");
int m1 = sc.nextInt();
int cm1 = sc.nextInt();

Distance d1 = new Distance(m1, cm1); 
System.out.println("enter distance 2:");
int m2 = sc.nextInt();
int cm2 = sc.nextInt();
Distance d2 = new Distance(m2, cm2);
Distance d3 = d1.add(d2);
d3.putdata();
}
}



