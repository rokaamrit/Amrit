/* 9. Appliance Control System
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.
Create an abstract class `Appliance` with method `turnOn()` and `turnOff()`. Subclasses like `Fan`, `Light`,
and `AC` should implement these methods. Demonstrate polymorphism using an array of `Appliance`. Use
constructors, encapsulated fields, and exception handling for invalid states. */

import java.util.Scanner;

// Custom exception class for invalid appliance state changes
// For example, trying to turn ON an already ON appliance or turn OFF an already OFF appliance
class InvalidStateException extends Exception {
    public InvalidStateException(String msg) {
        super(msg); // Pass the error message to Exception constructor
    }
}

// Abstract base class representing a generic appliance
abstract class Appliance {
    private String name;   // Name of the appliance (e.g., "Fan")
    private boolean isOn;  // Stores current state: ON(true) or OFF(false)

    // Constructor to initialize the appliance with a name
    public Appliance(String name) {
        this.name = name;
        this.isOn = false; // Appliances are OFF by default
    }

    // Getter method to retrieve the appliance's name
    public String getName() {
        return name;
    }

    // Getter method to check if appliance is ON or OFF
    public boolean isOn() {
        return isOn;
    }

    // Setter method to change the ON/OFF state internally (protected so only subclasses can access)
    protected void setOn(boolean on) {
        isOn = on;
    }

    // Method to turn ON the appliance
    public void turnOn() throws InvalidStateException {
        if (isOn) // If already ON, throw exception
            throw new InvalidStateException(name + " already ON");

        setOn(true); // Change state to ON
        System.out.println(name + " is now ON");
    }

    // Method to turn OFF the appliance
    public void turnOff() throws InvalidStateException {
        if (!isOn) // If already OFF, throw exception
            throw new InvalidStateException(name + " already OFF");

        setOn(false); // Change state to OFF
        System.out.println(name + " is now OFF");
    }
}

// Fan class extends Appliance
class Fan extends Appliance {
    public Fan(String name) {
        super(name); // Call superclass constructor to set name
    }
}

// Light class extends Appliance
class Light extends Appliance {
    public Light(String name) {
        super(name);
    }
}

// AC class extends Appliance
class AC extends Appliance {
    public AC(String name) {
        super(name);
    }
}

// Main class for appliance control system
public class ApplianceControlSystem_Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner object to read user input

        // Create an array of appliances: Fan, Light, AC
        Appliance[] apps = { new Fan("Fan"), new Light("Light"), new AC("AC") };

        while (true) { // Infinite loop until user chooses to exit
            System.out.println("\nAppliances:");

            // Display the list of appliances with their current ON/OFF status
            for (int i = 0; i < apps.length; i++) {
                System.out.printf("%d. %s (%s)\n", i + 1, apps[i].getName(), apps[i].isOn() ? "ON" : "OFF");
            }
            System.out.println("0. Exit"); // Option to exit the program

            System.out.print("Choose appliance: ");

            int choice;

            // Try to parse user's choice, if invalid input, show error and continue the loop
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue; // Restart loop for new input
            }

            if (choice == 0) // Exit option
                break;

            if (choice < 1 || choice > apps.length) {
                System.out.println("Invalid choice.");
                continue; // Restart loop for valid input
            }

            Appliance a = apps[choice - 1]; // Get the chosen appliance

            System.out.print("Command (on/off): ");
            String cmd = sc.nextLine().toLowerCase(); // Read command and convert to lowercase

            try {
                // Perform ON or OFF action based on user input
                if (cmd.equals("on"))
                    a.turnOn();
                else if (cmd.equals("off"))
                    a.turnOff();
                else
                    System.out.println("Invalid command."); // Command is neither "on" nor "off"
            } catch (InvalidStateException e) {
                // Catch custom exceptions if appliance state change is invalid
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close(); // Close the Scanner to free resources
        System.out.println("System exited."); // Confirm program exit
    }
}
