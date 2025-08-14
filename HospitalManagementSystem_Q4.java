/* 4. Hospital Management System
Topics: Abstract Class, Inheritance, Constructor, Exception Handling
Create an abstract class `Person` with subclasses `Doctor` and `Patient`. Use encapsulated data, constructor
initialization, and handle null or invalid data with exceptions. */

import java.util.Scanner;

// Abstract Person class with validation and encapsulation
abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");
        if (age <= 0)
            throw new IllegalArgumentException("Age must be positive");
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    // Abstract method to get role (Doctor or Patient)
    public abstract String getRole();
}

// Doctor subclass with specialization and experience
class Doctor extends Person {
    private String specialization;
    private int yearsOfExperience;

    public Doctor(String name, int age, String specialization, int yearsOfExperience) {
        super(name, age);
        if (specialization == null || specialization.trim().isEmpty())
            throw new IllegalArgumentException("Specialization cannot be empty");
        if (yearsOfExperience < 0)
            throw new IllegalArgumentException("Experience cannot be negative");
        this.specialization = specialization;
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override
    public String getRole() { return "Doctor"; }
    public String getSpecialization() { return specialization; }
    public int getYearsOfExperience() { return yearsOfExperience; }
}

// Patient subclass with medical condition and blood group
class Patient extends Person {
    private String medicalCondition;
    private String bloodGroup;

    public Patient(String name, int age, String medicalCondition, String bloodGroup) {
        super(name, age);
        if (medicalCondition == null || medicalCondition.trim().isEmpty())
            throw new IllegalArgumentException("Medical condition cannot be empty");
        if (bloodGroup == null || bloodGroup.trim().isEmpty())
            throw new IllegalArgumentException("Blood group cannot be empty");
        this.medicalCondition = medicalCondition;
        this.bloodGroup = bloodGroup;
    }

    @Override
    public String getRole() { return "Patient"; }
    public String getMedicalCondition() { return medicalCondition; }
    public String getBloodGroup() { return bloodGroup; }
}

// Main class with user input and output
public class HospitalManagementSystem_Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            // Input doctor details
            System.out.println("Enter Doctor details:");
            System.out.print("Name: ");
            String dName = sc.nextLine();
            System.out.print("Age: ");
            int dAge = Integer.parseInt(sc.nextLine());
            System.out.print("Specialization: ");
            String specialization = sc.nextLine();
            System.out.print("Years of Experience: ");
            int exp = Integer.parseInt(sc.nextLine());

            Doctor doctor = new Doctor(dName, dAge, specialization, exp);

            // Input patient details
            System.out.println("\nEnter Patient details:");
            System.out.print("Name: ");
            String pName = sc.nextLine();
            System.out.print("Age: ");
            int pAge = Integer.parseInt(sc.nextLine());
            System.out.print("Medical Condition: ");
            String condition = sc.nextLine();
            System.out.print("Blood Group: ");
            String bloodGroup = sc.nextLine();

            Patient patient = new Patient(pName, pAge, condition, bloodGroup);

            // Display information
            System.out.println("\nDoctor Info: " + doctor.getName() + " (" + doctor.getRole() + "), " +
                    doctor.getSpecialization() + ", " + doctor.getYearsOfExperience() + " years experience");

            System.out.println("Patient Info: " + patient.getName() + " (" + patient.getRole() + "), " +
                    patient.getMedicalCondition() + ", Blood Group: " + patient.getBloodGroup());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input");
        } finally {
            sc.close();
        }
    }
} 



