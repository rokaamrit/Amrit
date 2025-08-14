/* 15. Tax Calculation System
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.

Design an abstract class `TaxPayer` with a method `calculateTax()`. Implement it in classes like `Individual`,
`Business`, and `Freelancer`. Use constructors, encapsulation, and handle exceptions for negative income. */

import java.util.Scanner;

// Abstract taxpayer class with income and tax calculation
abstract class TaxPayer {
    private double income;

    // Constructor checks for negative income
    public TaxPayer(double i) throws Exception {
        if (i < 0) throw new Exception("Income cannot be negative");
        income = i;
    }

    public double getIncome() { return income; }

    // Abstract method to calculate tax
    public abstract double calculateTax();
}

// Individual taxpayer class
class Individual extends TaxPayer {
    public Individual(double i) throws Exception { super(i); }
    public double calculateTax() { return getIncome() * 0.10; }
}

// Business taxpayer class
class Business extends TaxPayer {
    public Business(double i) throws Exception { super(i); }
    public double calculateTax() { return getIncome() * 0.20; }
}

// Freelancer taxpayer class
class Freelancer extends TaxPayer {
    public Freelancer(double i) throws Exception { super(i); }
    public double calculateTax() { return getIncome() * 0.15; }
}

// Main class to test tax calculations
public class TaxCalculator_Q15 {
    public static void main(String[] args) {
        // try-with-resources ensures Scanner is closed automatically
        try (Scanner sc = new Scanner(System.in)) {
            // Get taxpayer type and income from user
            System.out.print("Taxpayer type (individual/business/freelancer): ");
            String type = sc.nextLine().toLowerCase();

            System.out.print("Income: ");
            double income = sc.nextDouble();

            TaxPayer t;

            // Create appropriate taxpayer object
            switch(type) {
                case "individual": t = new Individual(income); break;
                case "business": t = new Business(income); break;
                case "freelancer": t = new Freelancer(income); break;
                default: throw new Exception("Invalid taxpayer type");
            }

            // Display calculated tax
            System.out.println("Tax: " + t.calculateTax());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
