import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {

    static int comparisons = 0;

    // Binary Search Method
    static int binarySearch(int[] array, int target) {

        int low = 0;
        int high = array.length - 1;

        comparisons = 0;

        while (low <= high) {

            int mid = (low + high) / 2;

            comparisons++;

            if (array[mid] == target) {
                return mid;
            }

            else if (array[mid] < target) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = {50, 10, 40, 20, 30, 70, 60};

        Arrays.sort(numbers);

        System.out.println("Sorted Array: " + Arrays.toString(numbers));

        System.out.print("Enter number to search: ");

        int target = input.nextInt();

        int result = binarySearch(numbers, target);

        if (result != -1) {
            System.out.println("Number found at index: " + result);
        } else {
            System.out.println("Number not found.");
        }

        System.out.println("Number of comparisons: " + comparisons);

        input.close();
    }
}