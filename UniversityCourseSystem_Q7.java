/* 7. University Course System
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.
Design an abstract class `Course` with fields like `courseCode` and `credits`. Subclasses like `TheoryCourse`
and `LabCourse` must override a method `calculateWorkload()`. Use encapsulated fields, constructors, and
handle invalid credit values using exceptions. */

import java.util.Scanner;

public class UniversityCourseSystem_Q7 {

    // Custom Exception
    static class InvalidCreditException extends Exception {
        public InvalidCreditException(String msg) {
            super(msg);
        }
    }

    // Abstract Class (Encapsulation + Constructor)
    static abstract class Course {
        private String courseCode;
        private int credits;

        public Course(String courseCode, int credits) throws InvalidCreditException {
            if (credits <= 0) {
                throw new InvalidCreditException("Credits must be positive.");
            }
            this.courseCode = courseCode;
            this.credits = credits;
        }

        public String getCourseCode() {
            return courseCode;
        }

        public int getCredits() {
            return credits;
        }

        public abstract int calculateWorkload(); // Abstract method
    }

    // Subclass 1
    static class TheoryCourse extends Course {
        public TheoryCourse(String code, int credits) throws InvalidCreditException {
            super(code, credits);
        }
        @Override
        public int calculateWorkload() {
            return getCredits() * 15; // Example: 15 hrs/credit
        }
    }

    // Subclass 2
    static class LabCourse extends Course {
        public LabCourse(String code, int credits) throws InvalidCreditException {
            super(code, credits);
        }
        @Override
        public int calculateWorkload() {
            return getCredits() * 25; // Example: 25 hrs/credit
        }
    }

    // Main method with Scanner input
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of courses: ");
            int n = sc.nextInt();
            sc.nextLine(); // consume newline

            Course[] courses = new Course[n];

            for (int i = 0; i < n; i++) {
                System.out.println("Course " + (i + 1) + ":");

                System.out.print("Enter course code: ");
                String code = sc.nextLine();

                System.out.print("Enter credits: ");
                int credits = sc.nextInt();
                sc.nextLine(); // consume newline

                System.out.print("Enter course type (1-Theory, 2-Lab): ");
                int type = sc.nextInt();
                sc.nextLine(); // consume newline

                if (type == 1) {
                    courses[i] = new TheoryCourse(code, credits);
                } else if (type == 2) {
                    courses[i] = new LabCourse(code, credits);
                } else {
                    System.out.println("Invalid course type. Defaulting to TheoryCourse.");
                    courses[i] = new TheoryCourse(code, credits);
                }
            }

            System.out.println("\nCourse Workloads:");
            for (Course c : courses) {
                System.out.println(c.getCourseCode() +
                                   " Workload: " +
                                   c.calculateWorkload() + " hrs");
            }

        } catch (InvalidCreditException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input! Please try again.");
        } finally {
            sc.close();
        }
    }
}
