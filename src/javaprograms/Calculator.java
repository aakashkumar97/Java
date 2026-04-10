package javaprograms;

import java.util.Scanner;

public class Calculator {
    Scanner sc = new Scanner(System.in);
    int a, b, c;

    public void add() {
        System.out.println("Addition of two numbers");
        System.out.print("Please Enter first Number: ");
        a = sc.nextInt();
        System.out.print("Please Enter Second Number: ");
        b = sc.nextInt();
        c = a + b;
        System.out.println("Total: " + c);
    }

    public void subtract() {
        System.out.println("Subtraction of two numbers");
        System.out.print("Please Enter first Number: ");
        a = sc.nextInt();
        System.out.print("Please Enter Second Number: ");
        b = sc.nextInt();
        c = a - b;
        System.out.println("Total: " + c);
    }

    public void multiply() {
        System.out.println("Multiplication of two numbers");
        System.out.print("Please Enter first Number: ");
        a = sc.nextInt();
        System.out.print("Please Enter Second Number: ");
        b = sc.nextInt();
        c = a * b;
        System.out.println("Total: " + c);
    }

    public void divide() {
        System.out.println("Division of two numbers");
        System.out.print("Please Enter first Number: ");
        a = sc.nextInt();
        System.out.print("Please Enter Second Number: ");
        b = sc.nextInt();
        float c = (float) a / b;
        System.out.println("Total: " + c);
    }

    public static void main(String[] args) {
        Calculator ob = new Calculator();
        ob.add();
        System.out.println();
        ob.subtract();
        System.out.println();
        ob.multiply();
        System.out.println();
        ob.divide();
    }
}
