public class FibonacciArmstrong {
    public static void main(String[] args) {

        // First 20 Fibonacci numbers
        System.out.println("First 20 Fibonacci numbers:");

        int first = 0;
        int second = 1;

        for (int i = 1; i <= 20; i++) {

            System.out.print(first + " ");

            int next = first + second;
            first = second;
            second = next;
        }

        // Armstrong numbers between 100 and 999
        System.out.println("\n\nArmstrong numbers between 100 and 999:");

        for (int number = 100; number <= 999; number++) {

            int original = number;

            int digit1 = number / 100;
            int digit2 = (number / 10) % 10;
            int digit3 = number % 10;

            int sum = (digit1 * digit1 * digit1)
                    + (digit2 * digit2 * digit2)
                    + (digit3 * digit3 * digit3);

            if (sum == original) {
                System.out.print(original + " ");
            }
        }
    }
}