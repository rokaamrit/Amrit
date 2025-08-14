/* 14. User Login System
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.

Create an abstract class `User` with subclasses `Admin`, `Editor`, and `Viewer`. Each class should override
`login()` method. Use constructors and encapsulation. Throw exceptions for incorrect credentials or null input. */

import java.util.Scanner;

// Abstract User class with login method
abstract class User {
    private String username, password;

    // Constructor to initialize username and password, throws Exception if null
    public User(String u, String p) throws Exception {
        if (u == null || p == null) throw new Exception("Null credentials");
        username = u; 
        password = p;
    }

    public String getUsername() { 
        return username; 
    }
    
    public String getPassword() {
        return password;
    }

    // Abstract method to be implemented by subclasses for login behavior
    public abstract void login(String u, String p) throws Exception;
}

// Admin user class
class Admin extends User {
    public Admin(String u, String p) throws Exception { 
        super(u, p); 
    }

    // Admin login checks if username and password match stored values
    public void login(String u, String p) throws Exception {
        if (!u.equals(getUsername()) || !p.equals(getPassword())) 
            throw new Exception("Admin login failed");
        System.out.println("Admin logged in");
    }
}

// Editor user class
class Editor extends User {
    public Editor(String u, String p) throws Exception { 
        super(u, p); 
    }

    // Editor login checks if username and password match stored values
    public void login(String u, String p) throws Exception {
        if (!u.equals(getUsername()) || !p.equals(getPassword())) 
            throw new Exception("Editor login failed");
        System.out.println("Editor logged in");
    }
}

// Viewer user class
class Viewer extends User {
    public Viewer(String u, String p) throws Exception { 
        super(u, p); 
    }

    // Viewer login checks if username and password match stored values
    public void login(String u, String p) throws Exception {
        if (!u.equals(getUsername()) || !p.equals(getPassword())) 
            throw new Exception("Viewer login failed");
        System.out.println("Viewer logged in");
    }
}

// Main class to test user login
public class UserLogin_Q14 {
    public static void main(String[] args) {
        // try-with-resources ensures Scanner is closed automatically
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("User type (admin/editor/viewer): ");
            String type = sc.nextLine().toLowerCase();

            System.out.print("Username: ");
            String user = sc.nextLine();

            System.out.print("Password: ");
            String pass = sc.nextLine();

            User u;

            // Create User object based on user type with preset password for each type
            switch(type) {
                case "admin": 
                    u = new Admin(user, "admin123"); 
                    break;
                case "editor": 
                    u = new Editor(user, "edit123"); 
                    break;
                case "viewer": 
                    u = new Viewer(user, "view123"); 
                    break;
                default: 
                    throw new Exception("Invalid user type");
            }

            // Attempt to login with provided credentials
            u.login(user, pass);

        } catch(Exception e) {
            // Print error message if exception occurs
            System.out.println("Error: " + e.getMessage());
        }
    }
}
