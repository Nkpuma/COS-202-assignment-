class Rectangle {

    private double length;
    private double width;

    // Constructor
    public Rectangle(double length, double width) {
        setLength(length);
        setWidth(width);
    }

    // Setters with validation
    public void setLength(double length) {
        if (length < 0) {
            System.out.println("Invalid length! Negative values are not allowed.");
        } else {
            this.length = length;
        }
    }

    public void setWidth(double width) {
        if (width < 0) {
            System.out.println("Invalid width! Negative values are not allowed.");
        } else {
            this.width = width;
        }
    }

    // Getters
    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    // Area
    public double area() {
        return length * width;
    }

    // Perimeter
    public double perimeter() {
        return 2 * (length + width);
    }
}

public class RectangleValidation {
    public static void main(String[] args) {

        Rectangle rectangle = new Rectangle(10, 5);

        System.out.println("Original Length: " + rectangle.getLength());
        System.out.println("Original Width: " + rectangle.getWidth());

        // Attempt to enter invalid values
        rectangle.setLength(-8);
        rectangle.setWidth(-4);

        // Display values after validation
        System.out.println("\nAfter Validation:");

        System.out.println("Length: " + rectangle.getLength());
        System.out.println("Width: " + rectangle.getWidth());

        System.out.println("Area: " + rectangle.area());
    }
}