public class ReverseAndCopy {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original Array:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        // Print array in reverse order
        System.out.println("\n\nArray in Reverse Order:");

        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

        // Create a reversed copy
        int[] reversed = new int[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
            reversed[i] = numbers[numbers.length - 1 - i];
        }

        System.out.println("\n\nReversed Copy:");

        for (int i = 0; i < reversed.length; i++) {
            System.out.print(reversed[i] + " ");
        }

        // Confirm original remains unchanged
        System.out.println("\n\nOriginal Array After Reversal:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
    }
}
