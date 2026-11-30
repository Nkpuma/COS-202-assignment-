public class RecursionMethods {

    // Recursive method to find sum of first n integers
    static int sum(int n) {

        if (n == 0) {
            return 0;
        }

        return n + sum(n - 1);
    }

    // Recursive method to calculate power
    static int power(int base, int exponent) {

        if (exponent == 0) {
            return 1;
        }

        return base * power(base, exponent - 1);
    }

    // Recursive method to reverse a string
    static String reverse(String text) {

        if (text.length() <= 1) {
            return text;
        }

        return reverse(text.substring(1)) + text.charAt(0);
    }

    public static void main(String[] args) {

        System.out.println("Sum of first 5 integers = " + sum(5));

        System.out.println("2 raised to power 3 = " + power(2, 3));

        System.out.println("Reversed string = " + reverse("JAVA"));
    }
}

