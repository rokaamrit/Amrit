/* 8. Shape Drawer
Topics: Abstract Class, Inheritance, Polymorphism, Constructor, Encapsulation, Exception Handling
Create a base abstract class `Shape` with abstract method `draw()`. Implement it in `Circle`, `Square`, and
`Triangle`. Demonstrate polymorphism using an array of `Shape` references. Ensure constructors,
encapsulation, and exception handling for invalid dimensions. */

import javax.swing.*;       // For GUI components like JFrame, JPanel
import java.awt.*;          // For Graphics and Color classes used in drawing
import java.util.ArrayList; // For dynamic list of shapes
import java.util.Scanner;   // For reading input from console

// Abstract class Shape, the base class for different shapes
// It declares an abstract method draw() that all shapes must implement
abstract class Shape {
    public abstract void draw(Graphics g, int x, int y);
}

// Circle class extends Shape
// Stores radius and implements draw() to draw a circle on the panel
class Circle extends Shape {
    int r; // radius as int

    // Constructor converts double radius to int
    Circle(double radius) { 
        r = (int) radius; 
    }

    // Override draw method to draw circle and label it
    public void draw(Graphics g, int x, int y) {
        // Draw circle as an oval (x, y, width, height)
        g.drawOval(x, y, r * 2, r * 2);

        // Draw label above the circle
        g.drawString("Circle (r=" + r + ")", x, y - 5);
    }
}

// Square class extends Shape
// Stores side length and draws a square with label
class Square extends Shape {
    int side;

    Square(double s) {
        side = (int) s;
    }

    public void draw(Graphics g, int x, int y) {
        // Draw square rectangle at (x,y) with side length
        g.drawRect(x, y, side, side);

        // Draw label above the square
        g.drawString("Square (side=" + side + ")", x, y - 5);
    }
}

// Triangle class extends Shape
// Stores base and height, draws a right-angled triangle with label
class Triangle extends Shape {
    int base, height;

    Triangle(double b, double h) {
        base = (int) b;
        height = (int) h;
    }

    public void draw(Graphics g, int x, int y) {
        // Coordinates for triangle corners
        int[] xs = {x, x, x + base};      // x-coordinates of vertices
        int[] ys = {y, y - height, y};    // y-coordinates of vertices

        // Draw filled polygon (triangle)
        g.drawPolygon(xs, ys, 3);

        // Draw label below the triangle
        g.drawString("Triangle (b=" + base + ", h=" + height + ")", x, y + 15);
    }
}

// ShapePanel is a custom JPanel that draws all shapes in the list
class ShapePanel extends JPanel {
    ArrayList<Shape> shapes; // List of Shape objects to draw

    // Constructor takes the list of shapes and sets up the panel
    ShapePanel(ArrayList<Shape> s) {
        shapes = s;

        // Set preferred size of the panel (width x height)
        setPreferredSize(new Dimension(600, 400));

        // Set background color to white
        setBackground(Color.WHITE);
    }

    // paintComponent is called automatically when panel needs to be drawn/refreshed
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g); // Clears the panel first

        int y = 100; // Initial y-position to start drawing shapes

        // Loop through all shapes in the list
        for (Shape sh : shapes) {
            // Draw each shape at fixed x=20 and increasing y to space shapes vertically
            sh.draw(g, 20, y);

            // Increase y-position to avoid overlapping shapes
            y += 120;
        }
    }
}

// Main class
public class ShapeDrawer_Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);       // Create Scanner for user input
        ArrayList<Shape> shapes = new ArrayList<>(); // List to store created shapes

        // Ask user how many shapes they want to draw
        System.out.print("Number of shapes: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline leftover

        // Loop to get details for each shape
        for (int i = 0; i < n; i++) {
            System.out.print("Shape type (circle/square/triangle): ");
            String t = sc.nextLine().toLowerCase(); // Read and convert to lowercase

            try {
                // Check which shape user wants and read appropriate inputs
                switch (t) {
                    case "circle":
                        System.out.print("Radius: ");
                        shapes.add(new Circle(sc.nextDouble())); // Create circle with given radius
                        sc.nextLine(); // Consume newline
                        break;

                    case "square":
                        System.out.print("Side: ");
                        shapes.add(new Square(sc.nextDouble())); // Create square with given side
                        sc.nextLine();
                        break;

                    case "triangle":
                        System.out.print("Base: ");
                        double b = sc.nextDouble(); // Read base
                        System.out.print("Height: ");
                        double h = sc.nextDouble(); // Read height
                        shapes.add(new Triangle(b, h)); // Create triangle with base and height
                        sc.nextLine();
                        break;

                    default:
                        System.out.println("Invalid shape, skipped."); // Invalid shape input
                }
            } catch (Exception e) {
                System.out.println("Invalid input, skipped."); // Handle invalid inputs gracefully
                sc.nextLine(); // Clear input buffer
            }
        }

        sc.close(); // Close scanner as we no longer need console input

        // Run GUI code in the Event Dispatch Thread (safe way to update GUI)
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Shape Drawer"); // Create window with title
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close app on exit

            frame.add(new ShapePanel(shapes)); // Add our custom panel with shapes

            frame.pack(); // Size frame to fit preferred size of contents
            frame.setLocationRelativeTo(null); // Center window on screen
            frame.setVisible(true); // Show the window
        });
    }
}
