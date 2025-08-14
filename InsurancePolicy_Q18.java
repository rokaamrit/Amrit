/* 18. Insurance Policy System
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.

Design an abstract class `InsurancePolicy` with subclasses `HealthInsurance`, `LifeInsurance`, and
`TravelInsurance`. Implement `calculatePremium()`. Use polymorphism, constructors, encapsulation, and
exceptions for invalid age or coverage. */
import java.util.Scanner;

// Abstract class representing a general insurance policy
abstract class InsurancePolicy {
    private int age;          // Customer age
    private double coverage;  // Coverage amount in currency

    // Constructor validates age and coverage
    public InsurancePolicy(int age, double coverage) throws Exception {
        if (age <= 0) 
            throw new Exception("Age must be positive.");
        if (coverage <= 0) 
            throw new Exception("Coverage must be positive.");
        this.age = age;
        this.coverage = coverage;
    }

    // Getters to access private fields
    public int getAge() {
        return age;
    }

    public double getCoverage() {
        return coverage;
    }

    // Abstract method to calculate premium to be implemented by subclasses
    public abstract double calculatePremium();
}

// Health insurance subclass with specific premium formula
class HealthInsurance extends InsurancePolicy {
    public HealthInsurance(int age, double coverage) throws Exception {
        super(age, coverage);
    }

    // Calculate premium based on coverage and age
    public double calculatePremium() {
        return getCoverage() * 0.02 + getAge() * 5;
    }
}

// Life insurance subclass with its own premium calculation
class LifeInsurance extends InsurancePolicy {
    public LifeInsurance(int age, double coverage) throws Exception {
        super(age, coverage);
    }

    // Premium increases slightly with age multiplier
    public double calculatePremium() {
        return getCoverage() * (0.05 + getAge() * 0.001);
    }
}

// Travel insurance subclass with flat fee plus factors
class TravelInsurance extends InsurancePolicy {
    public TravelInsurance(int age, double coverage) throws Exception {
        super(age, coverage);
    }

    // Premium includes fixed base plus age and coverage factors
    public double calculatePremium() {
        return 100 + getAge() * 2 + getCoverage() * 0.01;
    }
}

// Main class to test premium calculations
public class InsurancePolicy_Q18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter age: ");
            int age = sc.nextInt();
            System.out.print("Enter coverage amount: ");
            double coverage = sc.nextDouble();

            // Create instances of different insurance policies
            InsurancePolicy health = new HealthInsurance(age, coverage);
            InsurancePolicy life = new LifeInsurance(age, coverage);
            InsurancePolicy travel = new TravelInsurance(age, coverage);

            // Print premiums for each insurance type
            System.out.printf("Health Insurance Premium: %.2f\n", health.calculatePremium());
            System.out.printf("Life Insurance Premium: %.2f\n", life.calculatePremium());
            System.out.printf("Travel Insurance Premium: %.2f\n", travel.calculatePremium());

        } catch (Exception e) {
            // Handle invalid input errors
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
