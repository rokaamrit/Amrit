/*  1. Employee Management System
Topics: Polymorphism, Abstract Class, Inheritance, Constructor, Encapsulation, Exception Handling
Create an abstract class `Employee` with common attributes. Extend it into `Manager` and `Developer`
classes. Use polymorphism to calculate salary. Include constructors, encapsulation, and exception handling
for invalid salary. */


import java.util.Scanner;

// Abstract Employee class with encapsulation and validation
abstract class Employee {
    private String name;
    private double baseSalary;

    public Employee(String name, double baseSalary) {
        if (baseSalary < 0) throw new IllegalArgumentException("Salary cannot be negative.");
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }
    public abstract double calculateSalary();
}

// Manager class adds bonus to base salary
class Manager extends Employee {
    private double bonus;
    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }
    public double calculateSalary() { return getBaseSalary() + bonus; }
}

// Developer class adds overtime pay to base salary
class Developer extends Employee {
    private double overtimeHours, overtimeRate;
    public Developer(String name, double baseSalary, double overtimeHours, double overtimeRate) {
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
        this.overtimeRate = overtimeRate;
    }
    public double calculateSalary() { return getBaseSalary() + (overtimeHours * overtimeRate); }
}

public class EmployeeManagementSystem_Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            // Input for Manager
            System.out.print("Enter Manager name: ");
            String mName = sc.nextLine();
            System.out.print("Enter Manager base salary: ");
            double mSalary = Double.parseDouble(sc.nextLine());
            System.out.print("Enter Manager bonus: ");
            double mBonus = Double.parseDouble(sc.nextLine());

            // Input for Developer
            System.out.print("Enter Developer name: ");
            String dName = sc.nextLine();
            System.out.print("Enter Developer base salary: ");
            double dSalary = Double.parseDouble(sc.nextLine());
            System.out.print("Enter Developer overtime hours: ");
            double dOvertimeHrs = Double.parseDouble(sc.nextLine());
            System.out.print("Enter Developer overtime rate: ");
            double dOvertimeRate = Double.parseDouble(sc.nextLine());

            Employee manager = new Manager(mName, mSalary, mBonus);
            Employee developer = new Developer(dName, dSalary, dOvertimeHrs, dOvertimeRate);

            // Display salaries
            System.out.println("Manager: " + manager.getName() + ", Salary: " + manager.calculateSalary());
            System.out.println("Developer: " + developer.getName() + ", Salary: " + developer.calculateSalary());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input");
        } finally {
            sc.close();
        }
    }
}
