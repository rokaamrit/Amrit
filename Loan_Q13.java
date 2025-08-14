/* 13. Loan Processing System
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.

Create an abstract class `Loan` with subclasses `HomeLoan`, `CarLoan`, and `EducationLoan`. Implement a
method `calculateInterest()`. Demonstrate polymorphism, use constructors, encapsulated fields, and handle
invalid loan amounts using exceptions. */    

import java.util.Scanner;

// Abstract Loan class with amount and interest calculation
abstract class Loan {
    private double amount;

    // Constructor checks for valid loan amount
    public Loan(double a) throws Exception {
        if (a <= 0) throw new Exception("Invalid loan amount");
        amount = a;
    }

    // Getter for loan amount
    public double getAmount() { return amount; }

    // Abstract method to calculate interest
    public abstract double calculateInterest();
}

// Home loan subclass
class HomeLoan extends Loan {
    public HomeLoan(double a) throws Exception { super(a); }
    public double calculateInterest() { return getAmount() * 0.07; }
}

// Car loan subclass
class CarLoan extends Loan {
    public CarLoan(double a) throws Exception { super(a); }
    public double calculateInterest() { return getAmount() * 0.09; }
}

// Education loan subclass
class EducationLoan extends Loan {
    public EducationLoan(double a) throws Exception { super(a); }
    public double calculateInterest() { return getAmount() * 0.05; }
}

// Main class to test loan interest calculation
public class Loan_Q13 {
    public static void main(String[] args) {
        // Use try-with-resources to auto-close Scanner
        try (Scanner sc = new Scanner(System.in)) {
            // Get loan type and amount from user
            System.out.print("Loan type (home/car/edu): ");
            String type = sc.nextLine().toLowerCase();

            System.out.print("Amount: ");
            double amount = sc.nextDouble();

            Loan loan;

            // Create loan object based on type
            switch(type) {
                case "home": loan = new HomeLoan(amount); break;
                case "car": loan = new CarLoan(amount); break;
                case "edu": loan = new EducationLoan(amount); break;
                default: throw new Exception("Invalid loan type");
            }

            // Display interest calculated
            System.out.println("Interest: " + loan.calculateInterest());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
