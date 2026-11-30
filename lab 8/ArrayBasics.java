import java.util.Scanner;

public class ArrayBasics {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10];

        int sum = 0;
        int maximum, minimum;
        double average;
        int aboveAverage = 0;

        // Accept ten integers
        System.out.println("Enter 10 integers:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
            sum += numbers[i];
        }

        // Calculate average
        average = (double) sum / numbers.length;

        // Initialize maximum and minimum
        maximum = numbers[0];
        minimum = numbers[0];

        // Find maximum and minimum
        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > maximum) {
                maximum = numbers[i];
            }

            if (numbers[i] < minimum) {
                minimum = numbers[i];
            }

            if (numbers[i] > average) {
                aboveAverage++;
            }
        }

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
        System.out.println("Maximum = " + maximum);
        System.out.println("Minimum = " + minimum);
        System.out.println("Values above average = " + aboveAverage);

        input.close();
    }
}