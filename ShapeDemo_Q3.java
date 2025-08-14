/* 3. Abstract Shape Class
Topics: Abstract Class, Inheritance, Constructor, Exception Handling
Create an abstract class `Shape` with an abstract method `calculateArea()`. Implement it in `Circle` and
`Rectangle` with encapsulated fields. Use constructors and handle invalid input (like negative radius or
length). */



// Abstract class Shape with abstract method calculateArea()
abstract class Shape {
    // Abstract method to calculate area (must be implemented by subclasses)
    public abstract double calculateArea();

    // Helper method to validate non-negative values
    protected void validateNonNegative(double value, String propertyName) {
        if (value < 0) {
            throw new IllegalArgumentException(propertyName + " cannot be negative");
        }
    }
}

// Circle class extending Shape
class Circle extends Shape {
    private double radius;

    // Constructor with validation
    public Circle(double radius) {
        validateNonNegative(radius, "Radius");
        this.radius = radius;
    }

    // Getter for radius
    public double getRadius() {
        return radius;
    }

    // Setter for radius with validation
    public void setRadius(double radius) {
        validateNonNegative(radius, "Radius");
        this.radius = radius;
    }

    // Implementation of calculateArea for Circle
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// Rectangle class extending Shape
class Rectangle extends Shape {
    private double length;
    private double width;

    // Constructor with validation
    public Rectangle(double length, double width) {
        validateNonNegative(length, "Length");
        validateNonNegative(width, "Width");
        this.length = length;
        this.width = width;
    }

    // Getters and setters with validation
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        validateNonNegative(length, "Length");
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        validateNonNegative(width, "Width");
        this.width = width;
    }

    // Implementation of calculateArea for Rectangle
    @Override
    public double calculateArea() {
        return length * width;
    }
}

// Main class to demonstrate the implementation
public class ShapeDemo_Q3 {
    public static void main(String[] args) {
        try {
            // Create a Circle and calculate its area
            Circle circle = new Circle(5.0);
            System.out.println("Circle area: " + circle.calculateArea());

            // Create a Rectangle and calculate its area
            Rectangle rectangle = new Rectangle(4.0, 6.0);
            System.out.println("Rectangle area: " + rectangle.calculateArea());

            // Test invalid inputs
            // This will throw an exception
            // Rectangle invalidRect = new Rectangle(-3.0, 4.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
