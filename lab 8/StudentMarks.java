import java.util.Scanner;

public class StudentMarks {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] marks = new int[5][4];

        // Accept student marks
        for (int i = 0; i < 5; i++) {

            System.out.println("\nEnter marks for Student " + (i + 1));

            for (int j = 0; j < 4; j++) {

                System.out.print("Course " + (j + 1) + ": ");

                marks[i][j] = input.nextInt();
            }
        }

        // Calculate total and average for each student
        System.out.println("\nSTUDENT RESULTS");

        for (int i = 0; i < 5; i++) {

            int total = 0;

            for (int j = 0; j < 4; j++) {

                total += marks[i][j];
            }

            double average = total / 4.0;

            System.out.println(
                "Student " + (i + 1) +
                " Total = " + total +
                ", Average = " + average
            );
        }

        // Calculate average for each course
        System.out.println("\nCOURSE AVERAGES");

        for (int j = 0; j < 4; j++) {

            int total = 0;

            for (int i = 0; i < 5; i++) {

                total += marks[i][j];
            }

            double average = total / 5.0;

            System.out.println(
                "Course " + (j + 1) +
                " Average = " + average
            );
        }

        input.close();
    }
}