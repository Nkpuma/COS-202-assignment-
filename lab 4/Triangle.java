import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first side: ");
        double a = input.nextDouble();

        System.out.print("Enter second side: ");
        double b = input.nextDouble();

        System.out.print("Enter third side: ");
        double c = input.nextDouble();

        if (a <= 0 || b <= 0 || c <= 0 ||
            a >= b + c || b >= a + c || c >= a + b) {

            System.out.println("The sides do not form a triangle.");

        } else if (a == b && b == c) {
            System.out.println("The triangle is Equilateral.");

        } else if (a == b || a == c || b == c) {
            System.out.println("The triangle is Isosceles.");

        } else {
            System.out.println("The triangle is Scalene.");
        }

        input.close();
    }
}