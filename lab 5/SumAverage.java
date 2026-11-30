import java.util.Scanner;

public class SumAverage {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int mark;
        int count = 0;
        int sum = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        System.out.println("Enter marks (-1 to stop):");

        while (true) {
            mark = input.nextInt();

            if (mark == -1) {
                break;
            }

            count++;
            sum += mark;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }
        }

        if (count > 0) {
            double average = (double) sum / count;

            System.out.println("Number of marks: " + count);
            System.out.println("Sum: " + sum);
            System.out.println("Average: " + average);
            System.out.println("Highest mark: " + highest);
            System.out.println("Lowest mark: " + lowest);
        } else {
            System.out.println("No marks were entered.");
        }

        input.close();
    }
}