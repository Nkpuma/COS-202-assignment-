public class PassByValue {

    // Method that attempts to swap two numbers
    static void swap(int a, int b) {

        int temp = a;

        a = b;

        b = temp;

        System.out.println("Inside swap method:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }

    public static void main(String[] args) {

        int x = 10;
        int y = 20;

        System.out.println("Before calling swap:");
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        swap(x, y);

        System.out.println("\nAfter calling swap:");
        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}