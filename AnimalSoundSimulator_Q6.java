/* 6. Animal Sound Simulator
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.
Create an abstract class `Animal` with an abstract method `makeSound()`. Create subclasses `Dog`, `Cat`,
and `Cow` that override `makeSound()`. Demonstrate polymorphism using a method that takes `Animal` type.
Use constructors, encapsulation, and exception handling for invalid data. */
import java.util.Scanner;

// Custom Exception for invalid animal data
class InvalidAnimalDataException extends Exception {
    public InvalidAnimalDataException(String msg) { super(msg); }
}

// Abstract Animal class with encapsulated fields and validation
abstract class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) throws InvalidAnimalDataException {
        if (name == null || name.trim().isEmpty())
            throw new InvalidAnimalDataException("Name can't be empty");
        if (age <= 0)
            throw new InvalidAnimalDataException("Age must be positive");
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    // Abstract method to be implemented by subclasses
    public abstract void makeSound();
}

// Dog class extends Animal and implements makeSound()
class Dog extends Animal {
    public Dog(String name, int age) throws InvalidAnimalDataException { super(name, age); }
    public void makeSound() {
        System.out.println(getName() + " (age " + getAge() + ") says: Woof! Woof!");
    }
}

// Cat class extends Animal and implements makeSound()
class Cat extends Animal {
    public Cat(String name, int age) throws InvalidAnimalDataException { super(name, age); }
    public void makeSound() {
        System.out.println(getName() + " (age " + getAge() + ") says: Meow! Meow!");
    }
}

// Cow class extends Animal and implements makeSound()
class Cow extends Animal {
    public Cow(String name, int age) throws InvalidAnimalDataException { super(name, age); }
    public void makeSound() {
        System.out.println(getName() + " (age " + getAge() + ") says: Moo! Moo!");
    }
}

public class AnimalSoundSimulator_Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            // Get animal type from user
            System.out.print("Enter animal type (dog/cat/cow): ");
            String type = sc.nextLine().trim().toLowerCase();

            // Get animal name
            System.out.print("Enter name: ");
            String name = sc.nextLine().trim();

            // Get animal age
            System.out.print("Enter age: ");
            int age = Integer.parseInt(sc.nextLine());

            Animal animal;
            // Instantiate correct subclass
            switch (type) {
                case "dog": animal = new Dog(name, age); break;
                case "cat": animal = new Cat(name, age); break;
                case "cow": animal = new Cow(name, age); break;
                default:
                    System.out.println("Invalid animal type");
                    sc.close();
                    return;
            }

            // Make the animal sound
            animal.makeSound();

        } catch (InvalidAnimalDataException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input");
        } finally {
            sc.close();
        }
    }
}
