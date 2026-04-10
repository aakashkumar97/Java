package javaprograms;

public class Arithmetic_ops {
    int a, b, c;

    public void add() {
        a = 5;
        b = 10;
        c = a + b;
        System.out.println("Addition is " + c);
    }

    public void subtract() {
        a = 15;
        b = 10;
        c = a - b;
        System.out.println("Subtraction is " + c);
    }

    public void multiply() {
        a = 5;
        b = 6;
        c = a * b;
        System.out.println("Multiplication is " + c);
    }

    public void divide() {
        float a = 50;
        float b = 3;
        float c = a / b;
        System.out.println("Division is " + c);
    }

    public static void main(String[] args) {
        Arithmetic_ops obj = new Arithmetic_ops();
        obj.add();
        obj.subtract();
        obj.multiply();
        obj.divide();
    }
}
