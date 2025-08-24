// Problem-1.java

import java.util.Scanner;

class Calculator {
    private double a, b;

    public Calculator(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double calculate(String operation) {
        switch (operation.toLowerCase()) {
            case "add":
                return a + b;
            case "subtract":
                return a - b;
            case "multiply":
                return a * b;
            case "divide":
                if (b == 0) {
                    throw new ArithmeticException("Error: Division by zero");
                }
                return a / b;
            default:
                throw new IllegalArgumentException("Invalid operation");
        }
    }
}

public class Problem_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();
        System.out.print("Enter operation (add, subtract, multiply, divide): ");
        String op = sc.next();

        Calculator calc = new Calculator(a, b);
        System.out.println("Result: " + calc.calculate(op));
        sc.close();
    }
}
