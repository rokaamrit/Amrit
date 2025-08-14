/* 12. Notification System
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.

Design an abstract class `Notification` with a method `send()`. Subclasses `EmailNotification`,
`SMSNotification`, and `PushNotification` should override `send()`. Demonstrate polymorphism and use
constructors, encapsulated fields, and exceptions for missing details. */

import java.util.Scanner;

// Abstract class representing a notification
abstract class Notification {
    private String recipient;

    // Constructor checks if recipient is provided
    public Notification(String r) throws Exception {
        if (r == null || r.isEmpty()) throw new Exception("Recipient missing");
        recipient = r;
    }

    // Getter for recipient
    public String getRecipient() { return recipient; }

    // Abstract method to send notification
    public abstract void send();
}

// Email notification class
class EmailNotification extends Notification {
    public EmailNotification(String r) throws Exception { super(r); }

    public void send() { System.out.println("Email sent to " + getRecipient()); }
}

// SMS notification class
class SMSNotification extends Notification {
    public SMSNotification(String r) throws Exception { super(r); }

    public void send() { System.out.println("SMS sent to " + getRecipient()); }
}

// Push notification class
class PushNotification extends Notification {
    public PushNotification(String r) throws Exception { super(r); }

    public void send() { System.out.println("Push sent to " + getRecipient()); }
}

// Main class to test notifications
public class Notification_Q12 {
    public static void main(String[] args) {
        // Try-with-resources ensures scanner closes automatically
        try (Scanner sc = new Scanner(System.in)) {
            // Ask user for notification type and recipient
            System.out.print("Type (email/sms/push): ");
            String type = sc.nextLine().toLowerCase();

            System.out.print("Recipient: ");
            String recipient = sc.nextLine();

            Notification n;

            // Create notification object based on type
            switch(type) {
                case "email": n = new EmailNotification(recipient); break;
                case "sms": n = new SMSNotification(recipient); break;
                case "push": n = new PushNotification(recipient); break;
                default: throw new Exception("Invalid notification type");
            }

            // Send notification
            n.send();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

