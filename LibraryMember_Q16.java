/* 16. Library Member System
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.

Create an abstract class `LibraryMember` with method `borrowBook()`. Subclasses `Student`, `Teacher`, and
`Guest` must implement this. Use encapsulated fields, constructors, and throw exceptions for borrowing limit violation.*/


import java.util.Scanner;

// Abstract library member class with borrow method
abstract class LibraryMember {
    private String name;
    private int borrowedBooks;

    // Constructor sets name and how many books already borrowed
    public LibraryMember(String n, int b) {
        name = n; borrowedBooks = b;
    }

    // Getters for name and borrowed books
    public String getName() { return name; }
    public int getBorrowedBooks() { return borrowedBooks; }

    // Abstract method to borrow a book (with limit check)
    public abstract void borrowBook() throws Exception;
}

// Student member with borrowing limit 5
class Student extends LibraryMember {
    public Student(String n, int b) { super(n, b); }
    public void borrowBook() throws Exception {
        if (getBorrowedBooks() >= 5) throw new Exception("Student limit reached");
        System.out.println(getName() + " borrowed a book.");
    }
}

// Teacher member with borrowing limit 10
class Teacher extends LibraryMember {
    public Teacher(String n, int b) { super(n, b); }
    public void borrowBook() throws Exception {
        if (getBorrowedBooks() >= 10) throw new Exception("Teacher limit reached");
        System.out.println(getName() + " borrowed a book.");
    }
}

// Guest member with borrowing limit 2
class Guest extends LibraryMember {
    public Guest(String n, int b) { super(n, b); }
    public void borrowBook() throws Exception {
        if (getBorrowedBooks() >= 2) throw new Exception("Guest limit reached");
        System.out.println(getName() + " borrowed a book.");
    }
}

// Main class to test library borrowing system
public class LibraryMember_Q16 {
    public static void main(String[] args) {
        // try-with-resources to ensure scanner is closed automatically
        try (Scanner sc = new Scanner(System.in)) {
            // Input member type, name, and current borrowed books
            System.out.print("Member type (student/teacher/guest): ");
            String type = sc.nextLine().toLowerCase();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Already borrowed books: ");
            int borrowed = sc.nextInt();

            LibraryMember m;

            // Create member object by type
            switch(type) {
                case "student": m = new Student(name, borrowed); break;
                case "teacher": m = new Teacher(name, borrowed); break;
                case "guest": m = new Guest(name, borrowed); break;
                default: throw new Exception("Invalid member type");
            }

            // Try borrowing a book
            m.borrowBook();

        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
