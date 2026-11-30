public class AreaOverloading {

    // Calculate area of a square
    static int area(int side) {
        return side * side;
    }

    // Calculate area of a rectangle
    static int area(int length, int width) {
        return length * width;
    }

    // Calculate area of a circle
    static double area(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {

        System.out.println("Area of Square = " + area(5));

        System.out.println("Area of Rectangle = " + area(10, 5));

        System.out.println("Area of Circle = " + area(7.0));
    }
}
