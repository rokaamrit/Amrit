/* 5. Calculator Using Method Overloading
Topics: Polymorphism, Constructor, Encapsulation, Exception Handling
Create a `Calculator` class with overloaded methods (add, subtract, multiply, divide). Use constructors,
encapsulation, and exception handling for invalid input and division by zero. */

import java.util.Scanner;

public class SimpleCalculator_Q5 {

    // Addition
    public double add(double a, double b) { return a + b; }

    // Subtraction
    public double subtract(double a, double b) { return a - b; }

    // Multiplication
    public double multiply(double a, double b) { return a * b; }

    // Division with zero check
    public double divide(double a, double b) {
        if (b == 0) throw new IllegalArgumentException("Cannot divide by zero");
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SimpleCalculator_Q5 calc = new SimpleCalculator_Q5();

        while (true) {
            System.out.println("\n1. Add  2. Subtract  3. Multiply  4. Divide  5. Exit");
            System.out.print("Choose operation: ");
            int choice = sc.nextInt();
            if (choice == 5) break;

            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();
            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            try {
                double res;
                switch (choice) {
                    case 1 -> res = calc.add(num1, num2);
                    case 2 -> res = calc.subtract(num1, num2);
                    case 3 -> res = calc.multiply(num1, num2);
                    case 4 -> res = calc.divide(num1, num2);
                    default -> {
                        System.out.println("Invalid choice");
                        continue;
                    }
                }
                System.out.println("Result: " + res);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Calculator exited.");
        sc.close();
    }
}
