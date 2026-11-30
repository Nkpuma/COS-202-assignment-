import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileTotals {
    public static void main(String[] args) {

        File file = new File("scores.txt");

        if (!file.exists()) {
            System.out.println("Sorry, scores.txt does not exist.");
            System.out.println("Please create the file and try again.");
            return;
        }

        try {
            Scanner input = new Scanner(file);

            int sum = 0;
            int largest = Integer.MIN_VALUE;
            int count = 0;

            while (input.hasNextInt()) {
                int score = input.nextInt();

                sum += score;
                count++;

                if (score > largest) {
                    largest = score;
                }
            }

            if (count > 0) {
                double average = (double) sum / count;

                System.out.println("Sum: " + sum);
                System.out.println("Largest Value: " + largest);
                System.out.printf("Average: %.2f%n", average);
            } else {
                System.out.println("No scores found in the file.");
            }

            input.close();

        } catch (FileNotFoundException e) {
            System.out.println("Unable to open scores.txt.");
        }
    }
}