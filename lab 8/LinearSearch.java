import java.util.Scanner;

public class LinearSearch {

    // Linear search method
    static int indexOf(int[] array, int target) {

        for (int i = 0; i < array.length; i++) {

            if (array[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = {10, 20, 30, 40, 50, 60, 70};

        System.out.print("Enter number to search: ");

        int target = input.nextInt();

        int position = indexOf(numbers, target);

        if (position != -1) {
            System.out.println("Number found at index: " + position);
            System.out.println("Position: " + (position + 1));
        } else {
            System.out.println("Number not found.");
        }

        input.close();
    }
}
