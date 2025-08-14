/* 10. Online Payment Gateway
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.
Create an abstract class `Payment` with subclasses `CreditCard`, `UPI`, and `NetBanking`. Each should
implement `processPayment()` method differently. Use constructors and encapsulation. Handle exceptions
for invalid credentials or amount. */


import java.util.Scanner;

// Custom Exception class for Payment-related errors
// We create our own exception so we can show specific error messages when payment details are invalid
class PaymentException extends Exception {
    public PaymentException(String msg) {
        super(msg); // Call the parent Exception constructor with our custom message
    }
}

// Abstract class Payment
// Abstract means you CANNOT directly create an object of this class
// It acts as a "blueprint" for different types of payment methods
abstract class Payment {
    private double amount; // Stores payment amount

    // Constructor to set amount (throws error if amount is invalid)
    public Payment(double amount) throws PaymentException {
        if (amount <= 0) // Check for invalid amount
            throw new PaymentException("Invalid payment amount");
        this.amount = amount;
    }

    // Getter method to access the amount (Encapsulation)
    public double getAmount() {
        return amount;
    }

    // Abstract method that subclasses must implement
    // This ensures all payment methods will have their own processPayment() logic
    public abstract void processPayment() throws PaymentException;
}

// Subclass for Credit Card payment
class CreditCard extends Payment {
    private String cardNumber; // Stores card number

    // Constructor to set amount and card number
    public CreditCard(double amount, String cardNumber) throws PaymentException {
        super(amount); // Call Payment constructor to check and set amount
        if (cardNumber.length() != 16) // Basic validation: must be 16 digits
            throw new PaymentException("Invalid Card Number");
        this.cardNumber = cardNumber;
    }

    // Implementation of abstract method for Credit Card payment
    public void processPayment() {
        System.out.println("Processing Credit Card payment of $" + getAmount() +
                           " with card number " + cardNumber);
    }
}

// Subclass for UPI payment
class UPI extends Payment {
    private String upiId; // Stores UPI ID

    public UPI(double amount, String upiId) throws PaymentException {
        super(amount);
        if (!upiId.contains("@")) // Very simple validation: must contain '@'
            throw new PaymentException("Invalid UPI ID");
        this.upiId = upiId;
    }

    public void processPayment() {
        System.out.println("Processing UPI payment of $" + getAmount() +
                           " via UPI ID " + upiId);
    }
}

// Subclass for Net Banking payment
class NetBanking extends Payment {
    private String accountNumber; // Stores account number

    public NetBanking(double amount, String accountNumber) throws PaymentException {
        super(amount);
        if (accountNumber.length() < 10) // Basic validation: minimum 10 digits
            throw new PaymentException("Invalid Account Number");
        this.accountNumber = accountNumber;
    }

    public void processPayment() {
        System.out.println("Processing Net Banking payment of $" + getAmount() +
                           " from account " + accountNumber);
    }
}

// Main class containing the program entry point
public class PaymentGateway_Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner for user input

        try {
            // Ask user for payment method
            System.out.print("Enter payment method (credit/upi/n): ");
            String method = sc.nextLine().trim().toLowerCase();

            // Ask for payment amount
            System.out.print("Enter amount: ");
            double amount = Double.parseDouble(sc.nextLine());

            Payment payment; // Reference to store the payment object

            // Depending on user's choice, create the appropriate payment object
            switch (method) {
                case "credit":
                    System.out.print("Enter 16-digit card number: ");
                    String card = sc.nextLine();
                    payment = new CreditCard(amount, card);
                    break;

                case "upi":
                    System.out.print("Enter UPI ID (e.g. user@bank): ");
                    String upi = sc.nextLine();
                    payment = new UPI(amount, upi);
                    break;

                case "n": // For Net Banking
                    System.out.print("Enter account number (min 10 digits): ");
                    String acc = sc.nextLine();
                    payment = new NetBanking(amount, acc);
                    break;

                default:
                    System.out.println("Invalid payment method.");
                    sc.close();
                    return; // Exit program
            }

            // Process the payment
            payment.processPayment();

        } catch (PaymentException e) {
            // Handles any custom PaymentException errors
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            // Handles all other exceptions (e.g., invalid number input)
            System.out.println("Invalid input.");

        } finally {
            // Close the scanner to free system resources
            sc.close();
        }
    }
}
