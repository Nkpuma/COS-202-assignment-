public class MathUtil {

    // Check if a number is prime
    static boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {

            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    // Calculate factorial
    static long factorial(int n) {

        if (n < 0) {
            throw new IllegalArgumentException(
                "Factorial is not defined for negative numbers."
            );
        }

        long result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    // Find Greatest Common Divisor
    static int gcd(int a, int b) {

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {

            int temp = b;

            b = a % b;

            a = temp;
        }

        return a;
    }

    // Calculate power
    static double power(double base, int exponent) {

        return Math.pow(base, exponent);
    }

    public static void main(String[] args) {

        // Testing isPrime
        System.out.println("PRIME NUMBERS");

        System.out.println(isPrime(2));
        System.out.println(isPrime(7));
        System.out.println(isPrime(10));
        System.out.println(isPrime(13));

        // Testing factorial
        System.out.println("\nFACTORIAL");

        System.out.println(factorial(3));
        System.out.println(factorial(4));
        System.out.println(factorial(5));
        System.out.println(factorial(6));

        // Testing GCD
        System.out.println("\nGCD");

        System.out.println(gcd(12, 8));
        System.out.println(gcd(20, 10));
        System.out.println(gcd(15, 5));
        System.out.println(gcd(18, 12));

        // Testing power
        System.out.println("\nPOWER");

        System.out.println(power(2, 3));
        System.out.println(power(3, 2));
        System.out.println(power(4, 2));
        System.out.println(power(5, 3));
    }
}