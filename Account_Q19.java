/* 19. Account Login System
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.

Create an abstract class `Account` with a method `login()`. Subclasses `GoogleAccount`,
`FacebookAccount`, and `TwitterAccount` implement login differently. Use encapsulated fields, constructors,
and exception handling for null or invalid data. */
import java.util.Scanner;

// Abstract class representing a user account with login
abstract class Account {
    private String username;  // Username field
    private String password;  // Password field

    // Constructor validates username and password
    public Account(String username, String password) throws Exception {
        if (username == null || username.isEmpty())
            throw new Exception("Username cannot be empty.");
        if (password == null || password.isEmpty())
            throw new Exception("Password cannot be empty.");
        this.username = username;
        this.password = password;
    }

    // Getters for username and password
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // Abstract method for login process, to be implemented by subclasses
    public abstract void login();
}

// Google account subclass with its login method
class GoogleAccount extends Account {
    public GoogleAccount(String username, String password) throws Exception {
        super(username, password);
    }

    // Simulate Google login
    public void login() {
        System.out.println("Logging in to Google with username: " + getUsername());
    }
}

// Facebook account subclass
class FacebookAccount extends Account {
    public FacebookAccount(String username, String password) throws Exception {
        super(username, password);
    }

    // Simulate Facebook login
    public void login() {
        System.out.println("Logging in to Facebook with username: " + getUsername());
    }
}

// Twitter account subclass
class TwitterAccount extends Account {
    public TwitterAccount(String username, String password) throws Exception {
        super(username, password);
    }

    // Simulate Twitter login
    public void login() {
        System.out.println("Logging in to Twitter with username: " + getUsername());
    }
}

// Main class to test login on different accounts
public class Account_Q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter username: ");
            String user = sc.nextLine();
            System.out.print("Enter password: ");
            String pass = sc.nextLine();

            // Create accounts for each platform
            Account google = new GoogleAccount(user, pass);
            Account facebook = new FacebookAccount(user, pass);
            Account twitter = new TwitterAccount(user, pass);

            // Call login methods polymorphically
            google.login();
            facebook.login();
            twitter.login();

        } catch (Exception e) {
            // Handle empty or null username/password errors
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
