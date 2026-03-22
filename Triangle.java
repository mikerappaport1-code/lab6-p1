import java.util.Scanner;

/**
 * Triangle class for Lab 6 Part 1.
 * Stores triangle name, base, and height.
 * 
 * @author Mike
 * @version 1.0
 */
public class Triangle {
    private String name;
    private double base;
    private double height;

    /**
     * No-argument constructor.
     * Sets default values.
     */
    public Triangle() {
        name = "Unknown";
        base = 0.0;
        height = 0.0;
    }

    /**
     * Constructor with parameters.
     * 
     * @param inName the name of the triangle
     * @param inBase the base of the triangle
     * @param inHeight the height of the triangle
     */
    public Triangle(String inName, double inBase, double inHeight) {
        name = inName;
        base = inBase;
        height = inHeight;
    }

    /**
     * Sets the name.
     * 
     * @param newName the new name
     */
    public void setName(String newName) {
        name = newName;
    }

    /**
     * Sets the base.
     * 
     * @param newBase the new base
     */
    public void setBase(double newBase) {
        base = newBase;
    }

    /**
     * Sets the height.
     * 
     * @param newHeight the new height
     */
    public void setHeight(double newHeight) {
        height = newHeight;
    }

    /**
     * Returns the name.
     * 
     * @return the triangle name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the base.
     * 
     * @return the base
     */
    public double getBase() {
        return base;
    }

    /**
     * Returns the height.
     * 
     * @return the height
     */
    public double getHeight() {
        return height;
    }

    /**
     * Reads triangle data from the user.
     */
    public void readInput() {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("What is the triangle's name: ");
        name = keyboard.nextLine();

        System.out.print("What is the triangle's base: ");
        base = keyboard.nextDouble();

        System.out.print("What is the triangle's height: ");
        height = keyboard.nextDouble();
    }

    /**
     * Displays the triangle information.
     */
    public void writeOutput() {
        System.out.println("Triangle name is: " + name);
        System.out.printf("Triangle base is: %.1f%n", base);
        System.out.printf("Triangle height is: %.1f%n", height);
        System.out.printf("Triangle area is: %.1f%n", getArea());
    }

    /**
     * Calculates the area of the triangle.
     * 
     * @return the area
     */
    private double getArea() {
        return (base * height) / 2.0;
    }
}