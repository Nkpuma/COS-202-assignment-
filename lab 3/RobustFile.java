import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class RobustFile {
    public static void main(String[] args) {

        Scanner input = null;

        try {

            File file = new File("scores.txt");

            input = new Scanner(file);

            int sum = 0;
            int count = 0;

            while (input.hasNextInt()) {

                int number = input.nextInt();

                sum += number;
                count++;
            }

            if (count > 0) {

                double average = (double) sum / count;

                System.out.println("Total Scores: " + count);
                System.out.println("Sum: " + sum);

                System.out.printf("Average: %.2f%n", average);

            } else {

                System.out.println("No valid scores found in the file.");

            }

        } catch (FileNotFoundException e) {

            System.out.println("Sorry, the scores.txt file could not be found.");

            System.out.println("Please create the file and try again.");

        } finally {

            if (input != null) {
                input.close();
            }

            System.out.println("Program execution completed.");

        }
    }
}