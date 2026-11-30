import java.util.Scanner;

public class StringComparison {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String word1 = input.next();

        System.out.print("Enter second word: ");
        String word2 = input.next();

        // Check exact equality
        System.out.println("Are they equal? " +
            word1.equals(word2));

        // Check equality ignoring uppercase and lowercase
        System.out.println("Equal ignoring case? " +
            word1.equalsIgnoreCase(word2));

        // Compare alphabetically
        int result = word1.compareToIgnoreCase(word2);

        if (result < 0) {
            System.out.println(word1 + " comes first alphabetically.");
        } else if (result > 0) {
            System.out.println(word2 + " comes first alphabetically.");
        } else {
            System.out.println("Both words are alphabetically equal.");
        }

        input.close();
    }
}
