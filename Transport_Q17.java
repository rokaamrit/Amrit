/* 17. Transport Fare Calculator
Topics: Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.

Create a base class `Transport` with method `calculateFare()`. Subclasses `Bus`, `Train`, and `Taxi` should
override the method. Use constructors, encapsulation, and exception handling for invalid distances or fares. */

import java.util.Scanner;

// Abstract base class representing any transport mode
abstract class Transport {
    private double distance; // distance traveled in kilometers

    // Constructor with validation for distance
    public Transport(double distance) throws Exception {
        if (distance <= 0) 
            throw new Exception("Distance must be positive.");
        this.distance = distance;
    }

    // Getter to access distance
    public double getDistance() {
        return distance;
    }

    // Abstract method to calculate fare, to be implemented by subclasses
    public abstract double calculateFare();
}

// Bus class extends Transport and defines fare calculation
class Bus extends Transport {
    public Bus(double distance) throws Exception {
        super(distance);
    }

    // Fare for bus is distance times fixed rate (1.5 per km)
    public double calculateFare() {
        return getDistance() * 1.5;
    }
}

// Train class extends Transport and defines fare calculation
class Train extends Transport {
    public Train(double distance) throws Exception {
        super(distance);
    }

    // Fare for train is distance times fixed rate (2.0 per km)
    public double calculateFare() {
        return getDistance() * 2.0;
    }
}

// Taxi class extends Transport and defines fare calculation
class Taxi extends Transport {
    public Taxi(double distance) throws Exception {
        super(distance);
    }

    // Taxi fare includes base fare plus per km rate
    public double calculateFare() {
        return 50 + (getDistance() * 3);
    }
}

// Main class to test fare calculation for different transports
public class Transport_Q17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter distance traveled (km): ");
            double dist = sc.nextDouble();

            // Create transport objects for the distance
            Transport bus = new Bus(dist);
            Transport train = new Train(dist);
            Transport taxi = new Taxi(dist);

            // Display calculated fares
            System.out.printf("Bus Fare: %.2f\n", bus.calculateFare());
            System.out.printf("Train Fare: %.2f\n", train.calculateFare());
            System.out.printf("Taxi Fare: %.2f\n", taxi.calculateFare());

        } catch (Exception e) {
            // Handle invalid distance or other exceptions
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
