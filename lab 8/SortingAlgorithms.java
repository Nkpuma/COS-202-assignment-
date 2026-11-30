import java.util.Arrays;

public class SortingAlgorithms {

    // Bubble Sort
    static void bubbleSort(int[] array) {

        for (int i = 0; i < array.length - 1; i++) {

            for (int j = 0; j < array.length - 1 - i; j++) {

                if (array[j] > array[j + 1]) {

                    int temp = array[j];

                    array[j] = array[j + 1];

                    array[j + 1] = temp;
                }
            }
        }
    }

    // Selection Sort
    static void selectionSort(int[] array) {

        for (int i = 0; i < array.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < array.length; j++) {

                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = array[i];

            array[i] = array[minIndex];

            array[minIndex] = temp;
        }
    }

    public static void main(String[] args) {

        int[] original = {64, 25, 12, 22, 11};

        int[] bubble = original.clone();
        int[] selection = original.clone();
        int[] builtIn = original.clone();

        System.out.println("Original Array: " + Arrays.toString(original));

        bubbleSort(bubble);
        System.out.println("Bubble Sort: " + Arrays.toString(bubble));

        selectionSort(selection);
        System.out.println("Selection Sort: " + Arrays.toString(selection));

        Arrays.sort(builtIn);
        System.out.println("Arrays.sort(): " + Arrays.toString(builtIn));
    }
}
