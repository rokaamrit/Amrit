/* 20. Game Character System
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling.

Create an abstract class `Character` with subclasses `Warrior`, `Mage`, and `Archer`. Override the method
`attack()`. Use constructors, encapsulated attributes, and exception handling for invalid health or weapon
type. */

import java.util.Scanner;

// Abstract character class with health and weapon properties
abstract class Character {
    private int health;      // Health points
    private String weapon;   // Weapon type

    // Constructor validates health and weapon
    public Character(int health, String weapon) throws Exception {
        if (health <= 0)
            throw new Exception("Health must be positive.");
        if (weapon == null || weapon.isEmpty())
            throw new Exception("Weapon cannot be empty.");
        this.health = health;
        this.weapon = weapon;
    }

    // Getters for health and weapon
    public int getHealth() {
        return health;
    }

    public String getWeapon() {
        return weapon;
    }

    // Abstract attack method to be overridden
    public abstract void attack();
}

// Warrior subclass defines attack behavior
class Warrior extends Character {
    public Warrior(int health, String weapon) throws Exception {
        super(health, weapon);
    }

    public void attack() {
        System.out.println("Warrior attacks with " + getWeapon() + " fiercely!");
    }
}

// Mage subclass defines attack behavior
class Mage extends Character {
    public Mage(int health, String weapon) throws Exception {
        super(health, weapon);
    }

    public void attack() {
        System.out.println("Mage casts a powerful spell with " + getWeapon() + "!");
    }
}

// Archer subclass defines attack behavior
class Archer extends Character {
    public Archer(int health, String weapon) throws Exception {
        super(health, weapon);
    }

    public void attack() {
        System.out.println("Archer shoots an arrow using " + getWeapon() + "!");
    }
}

// Main class to test character attacks
public class GameCharacterSystem_Q20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter health: ");
            int health = sc.nextInt();
            sc.nextLine(); // consume leftover newline
            System.out.print("Enter weapon: ");
            String weapon = sc.nextLine();

            // Create characters with given health and weapon
            Character warrior = new Warrior(health, weapon);
            Character mage = new Mage(health, weapon);
            Character archer = new Archer(health, weapon);

            // Perform attacks
            warrior.attack();
            mage.attack();
            archer.attack();

        } catch (Exception e) {
            // Handle invalid health or weapon errors
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
