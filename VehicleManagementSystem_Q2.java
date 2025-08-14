/* for invalid salary.

2. Vehicle Inheritance Example
Topics: Abstract Class, Inheritance, Constructor, Exception Handling
Create a `Vehicle` superclass with a constructor and private fields. Extend it to `Car` and `Bike`. Use
inheritance and exception handling for invalid vehicle data (like negative speed). */


import java.util.Scanner;

// Abstract class Vehicle with encapsulated model and speed
abstract class Vehicle {
    private String model;
    private double speed;

    public Vehicle(String model, double speed) {
        if (model == null || model.trim().isEmpty())
            throw new IllegalArgumentException("Model cannot be empty");
        setSpeed(speed);
        this.model = model;
    }

    public String getModel() { return model; }
    public double getSpeed() { return speed; }

    public void setSpeed(double speed) {
        if (speed < 0) throw new IllegalArgumentException("Speed cannot be negative");
        this.speed = speed;
    }

    // Abstract method to display vehicle info
    public abstract void displayInfo();
}

// Car class with number of doors
class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String model, double speed, int numberOfDoors) {
        super(model, speed);
        if (numberOfDoors <= 0)
            throw new IllegalArgumentException("Number of doors must be positive");
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void displayInfo() {
        System.out.println("Car Model: " + getModel() + ", Speed: " + getSpeed() + " km/h, Doors: " + numberOfDoors);
    }
}

// Bike class with carrier info
class Bike extends Vehicle {
    private boolean hasCarrier;

    public Bike(String model, double speed, boolean hasCarrier) {
        super(model, speed);
        this.hasCarrier = hasCarrier;
    }

    @Override
    public void displayInfo() {
        System.out.println("Bike Model: " + getModel() + ", Speed: " + getSpeed() + " km/h, Has Carrier: " + (hasCarrier ? "Yes" : "No"));
    }
}

// Main class to handle user input and create vehicles
public class VehicleManagementSystem_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input for Car
            System.out.println("Enter Car details:");
            System.out.print("Model: ");
            String carModel = sc.nextLine();
            System.out.print("Speed (km/h): ");
            double carSpeed = Double.parseDouble(sc.nextLine());
            System.out.print("Number of doors: ");
            int doors = Integer.parseInt(sc.nextLine());

            Car car = new Car(carModel, carSpeed, doors);

            // Input for Bike
            System.out.println("\nEnter Bike details:");
            System.out.print("Model: ");
            String bikeModel = sc.nextLine();
            System.out.print("Speed (km/h): ");
            double bikeSpeed = Double.parseDouble(sc.nextLine());
            System.out.print("Has carrier (true/false): ");
            boolean carrier = Boolean.parseBoolean(sc.nextLine());

            Bike bike = new Bike(bikeModel, bikeSpeed, carrier);

            // Display info
            System.out.println("\nVehicle Information:");
            car.displayInfo();
            bike.displayInfo();

        } catch (IllegalArgumentException e) {
            System.out.println("Input Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter data correctly.");
        } finally {
            sc.close();
        }
    }
}
