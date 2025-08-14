/* 11. Employee Bonus System
Topics: Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling

Create a base class `Employee` and subclasses `PermanentEmployee` and `ContractEmployee`. Use
polymorphism to calculate bonuses. Include constructors, encapsulation, and handle exceptions for invalid
salary inputs. */

import java.util.Scanner;

// Custom exception for invalid salary
class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String msg) { super(msg); }
}

// Base class Employee with name and salary
class Employee {
    private String name;
    private double salary;

    // Constructor checks if salary is negative
    public Employee(String name, double salary) throws InvalidSalaryException {
        if (salary < 0) throw new InvalidSalaryException("Salary cannot be negative");
        this.name = name;
        this.salary = salary;
    }

    // Getters
    public double getSalary() { return salary; }
    public String getName() { return name; }

    // Method to calculate bonus (to be overridden)
    public double calculateBonus() { return 0; }
}

// Subclass for permanent employees
class PermanentEmployee extends Employee {
    public PermanentEmployee(String n, double s) throws InvalidSalaryException { super(n, s); }
    
    // Permanent employees get 10% bonus
    public double calculateBonus() { return getSalary() * 0.10; }
}

// Subclass for contract employees
class ContractEmployee extends Employee {
    public ContractEmployee(String n, double s) throws InvalidSalaryException { super(n, s); }
    
    // Contract employees get 5% bonus
    public double calculateBonus() { return getSalary() * 0.05; }
}

// Main class for testing Employee bonus calculation
public class EmployeeBonusManager_Q11 {  // <-- Changed class name here
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            // Taking user inputs
            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Salary: ");
            double salary = sc.nextDouble();

            System.out.print("Permanent? (true/false): ");
            boolean isPermanent = sc.nextBoolean();

            // Create object based on employee type
            Employee e = isPermanent ? 
                new PermanentEmployee(name, salary) : 
                new ContractEmployee(name, salary);

            // Display calculated bonus
            System.out.println(e.getName() + "'s bonus: " + e.calculateBonus());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
