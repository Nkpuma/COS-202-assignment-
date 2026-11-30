import java.util.Scanner;

public class MatrixOperations {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] matrix = new int[3][3];

        // Accept matrix elements
        System.out.println("Enter 9 elements for the 3x3 matrix:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                matrix[i][j] = input.nextInt();
            }
        }

        // Print matrix
        System.out.println("\nMatrix:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(matrix[i][j] + "\t");
            }

            System.out.println();
        }

        // Calculate row sums
        System.out.println("\nSum of Each Row:");

        for (int i = 0; i < 3; i++) {

            int rowSum = 0;

            for (int j = 0; j < 3; j++) {

                rowSum += matrix[i][j];
            }

            System.out.println("Row " + (i + 1) + " = " + rowSum);
        }

        // Calculate column sums
        System.out.println("\nSum of Each Column:");

        for (int j = 0; j < 3; j++) {

            int columnSum = 0;

            for (int i = 0; i < 3; i++) {

                columnSum += matrix[i][j];
            }

            System.out.println("Column " + (j + 1) + " = " + columnSum);
        }

        // Calculate main diagonal sum
        int diagonalSum = 0;

        for (int i = 0; i < 3; i++) {

            diagonalSum += matrix[i][i];
        }

        System.out.println("\nMain Diagonal Sum = " + diagonalSum);

        input.close();
    }
}