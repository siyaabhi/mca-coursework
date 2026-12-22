// 3. Using constructors, implement the operations of a stack (push, pop, display).

import java.util.*;
class Stack {
    int top;
    int number;
    int stack[];
	
    Stack(int n) {
        number = n;
        stack = new int[n];
        top = -1;
    }

    void push(int e) {
        if (top == number - 1) {
            System.out.println("stack is full");
        } else {
            top = top + 1;
            stack[top] = e;
            System.out.println("pushed item: " + e);
        }
    }

    void pop() {
        if (top == -1) {
            System.out.println("stack is empty");
        } else {
            System.out.println("popped item: " + stack[top]);
            top = top - 1;
        }
    }

    void disp() {
        if (top == -1) {
            System.out.println("stack is empty");
        } else {
            System.out.println("stack is:");
            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }
}

class e3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number of elements in the stack: ");
        int n = sc.nextInt();

        Stack s = new Stack(n);
        int choice;

        do {
            System.out.println("\n1. push");
            System.out.println("2. pop");
            System.out.println("3. display");
            System.out.println("4. exit");
            System.out.print("enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("enter the value to push: ");
                    int e = sc.nextInt();
                    s.push(e);
                    break;

                case 2:
                    s.pop();
                    break;

                case 3:
                    s.disp();
                    break;

                case 4:
                    System.out.println("exiting...");
                    break;

                default:
                    System.out.println("invalid choice");
            }
        } while (choice != 4);
    }
}